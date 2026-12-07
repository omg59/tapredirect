# TapRedirect 1.1

La version finale 1.1 reprend la bêta validée sur Fairphone / Android 17 avec des écouteurs Fresh 'n Rebel.

- Configuration de la commande vocale et diagnostic copiable.
- Indicateur du gestionnaire vocal sélectionné par Android.
- Guide de dépannage si le bouton Toujours est absent : réinitialisation globale des préférences des applications, puis sélection de TapRedirect.
- Aucun root, ADB, service permanent ni permission supplémentaire.

Android 8.0 minimum. Compatible en principe avec les écouteurs qui déclenchent un intent Android VOICE_COMMAND ou ASSIST ; les autres modèles et la version finale restent à tester. La réinitialisation peut modifier d'autres préférences Android.

APK signé avec une clé de développement CI ; une désinstallation de la version précédente peut être nécessaire et efface les réglages de TapRedirect.

## English

Voice-command setup, diagnostics, current handler status and troubleshooting for the missing Always button. Resetting Android app preferences resolved the issue on the tested device. Other headset models remain unverified. No additional permissions. See the bilingual README for details.
