package semicoloncolonel.mobilestream.patches.zattoo.ads

import app.morphe.patcher.Fingerprint

// The playback SDK (com.zattoo.playbacksdk) keeps its class and method names,
// since the React Native layer reaches it by name.

// AdsInfo.Vast holds the VAST URL of a pre-roll or mid-roll. The web layer
// passes it in the play options when it loads a stream. A fast-forward ad,
// which plays when the viewer skips ahead in a replay or recording, is turned
// into an AdsInfo.Vast in ExoplayerAdapter.loadVast. ExoplayerMediaItemFactory
// reads this getter to build the media3 ad tag, so every IMA ad goes through it.
internal object VastUrlFingerprint : Fingerprint(
    returnType = "Ljava/lang/String;",
    parameters = listOf(),
    custom = { method, classDef ->
        classDef.type == "Lcom/zattoo/playbacksdk/common/AdsInfo\$Vast;" &&
            method.name == "getVastUrl"
    },
)

// ExoplayerAdapter.loadPauseVast(String) fetches the VAST of the image ad that
// shows while the video is paused, and hands the parsed ad to the web layer.
internal object LoadPauseVastFingerprint : Fingerprint(
    returnType = "V",
    parameters = listOf("Ljava/lang/String;"),
    custom = { method, classDef ->
        classDef.type == "Lcom/zattoo/playbacksdk/media/ExoplayerAdapter;" &&
            method.name == "loadPauseVast"
    },
)
