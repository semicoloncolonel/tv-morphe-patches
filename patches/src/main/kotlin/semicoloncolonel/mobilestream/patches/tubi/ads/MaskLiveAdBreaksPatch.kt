package semicoloncolonel.mobilestream.patches.tubi.ads

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.PatchException
import app.morphe.patcher.patch.booleanOption
import app.morphe.patcher.patch.bytecodePatch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import semicoloncolonel.mobilestream.patches.shared.misc.TRANSLATE_OPTION_DESCRIPTION
import semicoloncolonel.mobilestream.patches.shared.misc.TRANSLATE_OPTION_TITLE
import semicoloncolonel.mobilestream.patches.shared.misc.enableAdBreakTranslation
import semicoloncolonel.mobilestream.patches.tubi.shared.Constants

// ─────────────────────────────────────────────────────────────────────────────
// Tubi Android TV 10.48.5000 — Mask live ad breaks (EXPERIMENTAL, OPT-IN,
// default OFF).
//
// Skip ads removes on-demand ads. Live channels play through Fox's player SDK
// (TubiFoxPlayerTVWrapperFragment / TubiFoxPlayerTVFragment), whose ads are
// stitched into the stream server-side (Yospace, or IMA DAI), so they cannot
// be removed. This covers them with the "We'll be right back!" screen and
// mutes them, as Pluto TV's Mask live ad breaks does.
//
// The SDK funnels every ad event, from either source, through
// FoxPlayer.dispatchAdEvent(FoxAdEvent): AD_BREAK_STARTED, AD_STARTED,
// AD_PROGRESS (about once a second), AD_COMPLETED, and AD_BREAK_ENDED.
// The Fox SDK is kept un-obfuscated, so the hook is found by name.
// ─────────────────────────────────────────────────────────────────────────────

private const val LIVE_MASK = "Lsemicoloncolonel/mobilestream/extension/tubi/ads/TubiLiveMask;"

// FoxPlayer is abstract; dispatchAdEvent is its only implementation of
// EventPlayer.dispatchAdEvent, and no subclass overrides it.
internal object FoxPlayerDispatchAdEventFingerprint : Fingerprint(
    definingClass = "Lcom/fox/android/video/player/FoxPlayer;",
    name = "dispatchAdEvent",
    returnType = "V",
    parameters = listOf("Lcom/fox/android/video/player/event/FoxAdEvent;"),
)

// Tubi's only activity: it hosts the web UI and every player fragment.
private const val MAIN_ACTIVITY = "Lcom/tubitv/activities/MainActivity;"

@Suppress("unused")
val maskLiveAdBreaksPatch = bytecodePatch(
    name = "Mask live ad breaks",
    description = "Covers live ad breaks with a \"We'll be right back!\" screen and mutes them.",
    default = false,
) {
    category("Ads")
    compatibleWith(Constants.COMPATIBILITY)

    extendWith("extensions/extension.mpe")

    val translate by booleanOption(
        key = "translate",
        default = false,
        title = TRANSLATE_OPTION_TITLE,
        description = TRANSLATE_OPTION_DESCRIPTION,
    )

    execute {
        if (translate == true) enableAdBreakTranslation()

        // 1) Every Fox ad event, before the SDK handles it.
        FoxPlayerDispatchAdEventFingerprint.method.addInstructions(
            0,
            "invoke-static { p0, p1 }, $LIVE_MASK->onFoxAdEvent(Ljava/lang/Object;Ljava/lang/Object;)V",
        )

        // 2) The activity the cover goes over: register on resume, lift on
        //    pause (so the audio is never left muted in another app), forget
        //    on destroy.
        val methods = mutableClassDefBy(MAIN_ACTIVITY).methods
        fun lifecycle(name: String): MutableMethod =
            methods.firstOrNull { it.name == name && it.parameterTypes.isEmpty() && it.returnType == "V" }
                ?: throw PatchException("Tubi live mask: MainActivity.$name() not found")
        listOf(
            "onResume" to "registerActivity",
            "onPause" to "onPlayerPause",
            "onDestroy" to "unregisterActivity",
        ).forEach { (name, helper) ->
            lifecycle(name).addInstructions(
                0,
                "invoke-static { p0 }, $LIVE_MASK->$helper(Landroid/app/Activity;)V",
            )
        }
    }
}
