package semicoloncolonel.mobilestream.patches.zattoo.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility
import app.morphe.patcher.patch.FormFactor

object Constants {
    // The Android TV build of Zattoo shares its package name with the phone
    // app but has its own version codes. It is a React Native app (Hermes
    // bytecode) with a native player, the Zattoo playback SDK, on media3 and
    // the Google IMA SDK. Zattoo streams only in Switzerland, Germany, and
    // Austria, so this has not been tested on a device.
    val COMPATIBILITY = Compatibility(
        name = "Zattoo",
        packageName = "com.zattoo.player",
        description = "The Android TV app. Patch the Android TV build: version code 179560413 for 6.2647.0.",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0xF96522,
        targets = listOf(AppTarget("6.2647.0", versionCode = 179560413, isExperimental = true)),
        formFactor = FormFactor.TV,
    )
}
