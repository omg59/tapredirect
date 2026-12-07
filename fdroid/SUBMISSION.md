# F-Droid submission draft

Package: xyz.macq.tapredirect
Source: https://github.com/omg59/tapredirect
License: GPL-3.0-only
Description: Redirect compatible Bluetooth headset voice commands to a user-selected Android app.
No proprietary runtime libraries, analytics, ads, account or network permission. Native Java, Android SDK 35, JDK 17, AGP 8.7.3, Gradle 8.9.
AI disclosure: This is a personal project developed with substantial ChatGPT assistance (vibe coding), with manual device testing. Independent review is welcome.

Before submission:
- Confirm the final 1.2 build and test English/French/system language and headset routing.
- Confirm v1.2 references the complete source and metadata.
- Add a PNG icon and preferably real 1.2 screenshots to Fastlane metadata.
- Copy xyz.macq.tapredirect.yml to metadata/ in a fork of https://gitlab.com/fdroid/fdroiddata.
- Run fdroid readmeta/lint and fdroid build xyz.macq.tapredirect:5 in an appropriate F-Droid build environment; adapt the draft metadata if necessary.
- Submit a merge request to fdroiddata or a request for packaging at https://gitlab.com/fdroid/rfp/-/issues/new.
- F-Droid normally builds and signs from source. Switching from GitHub debug-signed APKs may require uninstalling (local settings lost). Do not claim reproducible builds or acceptance before verification.
