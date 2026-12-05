package semicoloncolonel.mobilestream.patches.zattoo.ads

import app.morphe.patcher.patch.bytecodePatch
import semicoloncolonel.mobilestream.patches.shared.misc.returnEarly
import semicoloncolonel.mobilestream.patches.zattoo.shared.Constants

// Zattoo 6.2647.0 (Android TV) inserts its video ads on the client. The play
// options carry a VAST URL for the pre-roll or mid-roll, and media3's IMA ads
// loader plays it before the stream. Fast-forward ads go through the same
// loader. The patch gives IMA an empty VAST instead of the real one: media3
// passes a data: ad tag to IMA as the ad response, IMA reports that there is
// no ad, and the stream plays. That is the path the app takes when the ad
// server has no ad to fill.
//
// Pause ads are fetched separately, so the patch stops that fetch. The app
// then shows nothing on pause, as when the fetch fails.

// An empty VAST document, percent-encoded for a data: URI.
private const val EMPTY_VAST = "data:text/xml,%3CVAST%20version%3D%223.0%22%2F%3E"

@Suppress("unused")
val skipAdsPatch = bytecodePatch(
    name = "Skip ads",
    description = "Removes the pre-roll, mid-roll, fast-forward, and pause ads.",
) {
    compatibleWith(Constants.COMPATIBILITY)

    execute {
        VastUrlFingerprint.method.returnEarly(
            """
                const-string v0, "$EMPTY_VAST"
                return-object v0
            """,
        )

        LoadPauseVastFingerprint.method.returnEarly("return-void")
    }
}
