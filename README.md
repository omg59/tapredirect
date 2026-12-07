# TapRedirect

**Un double tap. Ton application préférée.**

TapRedirect est un petit utilitaire Android qui ouvre l'application de ton choix lorsque tes écouteurs déclenchent une commande vocale compatible.

[**Télécharger TapRedirect**](https://github.com/omg59/tapredirect/releases) · [English documentation](README.en.md) · [Changelog](CHANGELOG.md)

## Fonctionnalités

- Sélection d'une application avec recherche et icônes.
- Interface native, thèmes clair et sombre.
- Test de lancement et diagnostic de la dernière commande reçue.
- Aucun compte, publicité, service d'accessibilité ni accès réseau.

## Installation et configuration

1. Télécharge l'APK dans les Releases GitHub.
2. Installe-le (Android peut demander l'autorisation d'installer depuis cette source).
3. Ouvre TapRedirect et choisis ton application, par exemple Spotify.
4. Déclenche le geste de commande vocale de tes écouteurs.
5. Sélectionne TapRedirect puis « Toujours », si Android le propose.

Si un autre assistant s'ouvre directement, vérifie les paramètres des applications par défaut et efface les préférences de lancement de l'ancien assistant si nécessaire. Le bouton de test vérifie l'ouverture de l'application, indépendamment des écouteurs.

## Dépannage : Android ne propose pas « Toujours »

Sur Android 17, un ancien choix temporaire peut empêcher la sélection permanente de TapRedirect. Si le sélecteur privilégie Google ou Home Assistant, ouvre **Paramètres → Applications → Toutes les applications → menu ⋮ → Réinitialiser les préférences des applications**. Cette réinitialisation globale peut modifier les applications par défaut, restrictions et applications désactivées, mais ne supprime pas les données des applications. Refais le geste vocal et choisis TapRedirect puis « Toujours ». Cette procédure a résolu le problème sur le téléphone testé. Aucun root ni ADB nécessaire.

Le diagnostic intégré affiche les gestionnaires visibles et le résultat de la résolution Android ; cela ne garantit pas la réception d'un geste Bluetooth.

## Compatibilité

Android 8.0 (API 26) minimum. Le prototype 0.1 a été validé sur un Fairphone sous Android 17 avec des écouteurs Fresh 'n Rebel. La bêta 1.1 a également été validée sur ce matériel, avec sélection permanente après réinitialisation des préférences. La version finale et les autres modèles restent à tester.

TapRedirect traite les intents Android `VOICE_COMMAND` et `ASSIST`. Il ne capture pas tous les événements Bluetooth, ne modifie pas les gestes du firmware et ne contourne pas les restrictions de l'écran verrouillé. La compatibilité dépend du téléphone et des écouteurs.

## Langues et développement

L’application suit la langue du téléphone (français ou anglais par défaut). Le menu Langue permet de choisir explicitement français, anglais ou langue système. Projet personnel développé par omg59 avec une assistance importante de ChatGPT (vibe coding), puis testé manuellement sur un téléphone réel. Le code est fourni sans garantie ; les audits, corrections et contributions sont bienvenus. Licence GPL-3.0-only pour le code et les ressources originales, dans la mesure des droits détenus.

## Confidentialité

Aucune permission réseau, aucun compte, aucune télémétrie. Le choix de langue, le nom de package cible et la dernière commande reçue sont enregistrés localement. Pas de service permanent.

## Compilation

JDK 17, Android SDK 35, Gradle 8.9 :

```sh
gradle assembleDebug
```

APK : `app/build/outputs/apk/debug/app-debug.apk`. Le workflow GitHub Actions publie une release versionnée après compilation réussie, sans artefact Actions ni cache Gradle.

**Signature :** les APK CI actuels utilisent une clé de développement éphémère. Si Android refuse une mise à jour pour signature différente, désinstalle l'ancienne version avant installation (les paramètres seront perdus). Une clé de release persistante devra être configurée pour les futures mises à jour transparentes.

## Signaler un problème

Ouvre une [issue](https://github.com/omg59/tapredirect/issues) en précisant le modèle du téléphone, la version Android, les écouteurs et la dernière commande reçue. Ne joins aucune donnée personnelle.
