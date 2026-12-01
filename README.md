# Pair an Android phone

Requires Android 12 or newer. Install Android Studio on Windows, open this folder as a Gradle project, and use JDK 17, Gradle 8.9 and Android SDK Platform 35. Install Android SDK Platform-Tools in SDK Manager. If Studio requests a Gradle installation, extract the Gradle 8.9 binary distribution and choose that folder in Gradle settings.

On the phone enable Developer options and Wireless debugging. Connect both devices to the same Wi-Fi. In Android Studio choose Pair Devices Using Wi-Fi and follow the QR pairing instructions. Build the APK with Build > Generate App Bundles or APKs > Generate APKs. In PowerShell from this folder run:

    $adb = "$env:LOCALAPPDATA/Android/Sdk/platform-tools/adb.exe"
    & $adb devices
    & $adb -s DEVICE_ID install -r app/build/outputs/apk/debug/app-debug.apk

Replace DEVICE_ID with the exact first column from adb devices. Open Settings > Apps > Special app access > Alarms & reminders on the phone and allow FRIDAY Reminders. Set alarm volume and enable an English TTS voice.

Restart desktop FRIDAY. In Plugin Settings > Android spoken reminders paste DEVICE_ID and save. Ask for a short reminder two minutes ahead. Wait for the confirmation that Android saved the alarm. After that you can disconnect the laptop. Reconnect before sending another reminder. Rebooting the phone clears pending alarms. This version allows about eight seconds for the chime and speech.
