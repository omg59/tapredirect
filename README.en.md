# TapRedirect

Redirect compatible Bluetooth headset voice commands to an Android app of your choice.

[Download the APK](https://github.com/omg59/tapredirect/releases) · [Français](README.md)

## Setup
1. Download and install the APK from Releases. Android may ask permission to install from that source.
2. Open TapRedirect and select an installed app.
3. Trigger your headset's voice assistant gesture. Choose TapRedirect and Always if Android offers it.
4. Use the launch test and last-command diagnostic to troubleshoot.

Android 8.0 (API 26) or newer. The 0.1 prototype was tested by the maintainer on a Fairphone running Android 17 with Fresh 'n Rebel earbuds. The 1.0 redesign and other devices require testing. TapRedirect handles VOICE_COMMAND and ASSIST intents; it cannot remap arbitrary Bluetooth gestures or bypass lock-screen restrictions.

No internet permission, accessibility service, account, analytics or background service. The selected package and last intent are stored locally.

## Build
JDK 17, Android SDK 35, Gradle 8.9. Run `gradle assembleDebug`. CI publishes the APK in GitHub Releases. Without a configured persistent release signing key, the APK uses an ephemeral development key; uninstall older builds if signatures differ. This deletes settings.

Report problems in GitHub Issues with device, Android version, headset model and the last received command.
