# TapRedirect

Redirect compatible Bluetooth headset voice commands to an Android app of your choice.

[Download the APK](https://github.com/omg59/tapredirect/releases) · [Français](README.md)

## Setup
1. Download and install the APK from Releases. Android may ask permission to install from that source.
2. Open TapRedirect and select an installed app.
3. Trigger your headset's voice assistant gesture. Choose TapRedirect and Always if Android offers it.
4. Use the launch test and last-command diagnostic to troubleshoot.

Android 8.0 (API 26) or newer. The 0.1 prototype was tested by the maintainer on a Fairphone running Android 17 with Fresh 'n Rebel earbuds. The 1.1 beta was also validated on that device after resetting app preferences. The final build and other devices require testing. TapRedirect handles VOICE_COMMAND and ASSIST intents; it cannot remap arbitrary Bluetooth gestures or bypass lock-screen restrictions.

No internet permission, accessibility service, account, analytics or background service. The language choice, selected package and last intent are stored locally.

## Troubleshooting: missing Always button

If Android highlights another assistant and does not offer Always for TapRedirect, open Settings → Apps → All apps → three-dot menu → Reset app preferences. This global reset may change defaults, restrictions and disabled apps, but does not erase app data. Trigger the headset gesture again and select TapRedirect, then Always. This resolved the issue on the tested Android 17 device. No root or ADB required.

## Language and development

Follows the device language, with English as fallback and French available. Choose System, English or French in the app. A personal project by omg59 developed with substantial ChatGPT assistance (vibe coding), with manual device testing. No warranty; reviews, fixes and contributions welcome. Original code and assets are licensed GPL-3.0-only to the extent rights are held.

## Build
JDK 17, Android SDK 35, Gradle 8.9. Run `gradle assembleDebug`. CI publishes the APK in GitHub Releases. Without a configured persistent release signing key, the APK uses an ephemeral development key; uninstall older builds if signatures differ. This deletes settings.

Report problems in GitHub Issues with device, Android version, headset model and the last received command.
