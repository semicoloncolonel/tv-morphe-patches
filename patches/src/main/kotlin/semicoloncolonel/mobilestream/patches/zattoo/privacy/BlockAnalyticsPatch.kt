package semicoloncolonel.mobilestream.patches.zattoo.privacy

import app.morphe.patcher.patch.bytecodePatch
import semicoloncolonel.mobilestream.patches.shared.privacy.analyticsKillSwitchesPatch
import semicoloncolonel.mobilestream.patches.shared.privacy.blockTrackers
import semicoloncolonel.mobilestream.patches.zattoo.shared.Constants

// Zattoo 6.2647.0 (Android TV) sends its analytics from two places. The
// React Native layer sends through React Native's networking, which is OkHttp
// with its public API intact, so the shared interceptor sees those requests:
// Optimizely's event log, Sentry, and Zattoo's ad event beacons
// (events.zahs.tv/ad_events). In native code, Braze sends through
// URL.openConnection and the playback SDK sends its telemetry
// (events.zahs.tv/playback) through OkHttp.
// All of these hosts are on the shared blocklist.
//
// The playback SDK's Nielsen tracker is a no-op in this build. Optimizely's
// flag configuration, the consent service, sign-in, video, and DRM are not
// touched.

@Suppress("unused")
val blockAnalyticsPatch = bytecodePatch(
    name = "Block analytics & tracking",
    description = "Stops the app's analytics, crash reporting, marketing, and ad event services. " +
        "Experimental, not yet tested on a device.",
    default = false,
) {
    category("Privacy")
    compatibleWith(Constants.COMPATIBILITY)

    dependsOn(analyticsKillSwitchesPatch)

    extendWith("extensions/extension.mpe")

    execute {
        blockTrackers()
    }
}
