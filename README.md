# SmartTube button redirect

A tiny Android TV app that makes the remote's YouTube button open [SmartTube](https://github.com/yuliskov/SmartTube).

Not affiliated with YouTube, Google or SmartTube. The YouTube name and logo belong to Google.

![The tile in the TV's apps list](docs/screenshots/tile.png)

*Its tile in the apps list (Android TV emulator).*

## Requirements

- SmartTube is installed (`org.smarttube.stable` or `org.smarttube.beta`).
- The official YouTube TV app is **not** installed. This app uses the same package name, so they cannot coexist.

## Why

On a Google TV box with only SmartTube installed, the remote's YouTube button has nothing to open, and it cannot be
reassigned in the settings.

## How it works

The YouTube key makes the Google TV home app start the package `com.google.android.youtube.tv` with an ordinary
`MAIN` + `LEANBACK_LAUNCHER` intent. This app has that package name. Its only activity opens SmartTube and closes.
It also accepts YouTube links and passes them to SmartTube's home screen, not to the linked video.

The app has to stay visible in the apps list. Removing its `LEANBACK_LAUNCHER` entry hides the tile, but the button
then stops working too.

## Download

The APK is on the [Releases page](https://github.com/TahmidSummy/SmartTube-Button-Redirect/releases). It is a
debug-signed personal build: an update must be signed with the same key, or the old copy uninstalled first.

## Build

Needs JDK 17 and the Android SDK (platform 36). Put the SDK path in `local.properties` as `sdk.dir=...`, or set
`ANDROID_HOME`.

```
gradlew assembleDebug
```

The APK is written to `app/build/outputs/apk/debug/app-debug.apk`.

## Install

```
adb devices
adb -s <serial> install -r SmartTube-youtube-button.apk
```

## Limitations

- It depends on the standard Google TV home app. With that disabled or replaced, the button may do nothing.
- If SmartTube is missing, the app closes without showing anything.
- The version code is very high so that the Play Store does not offer the official app as an update.

---

AI tools (Claude) were used in part to build this project.
