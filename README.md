# VORTEX TV

**An IPTV player for Android phones, tablets, Android TV and Fire TV.** Live TV with TV guide and rewind, movies, series, sports and favourites, from your own subscription or playlist.

**مشغّل IPTV لهواتف وأجهزة أندرويد وأندرويد TV وFire TV.** بث مباشر مع دليل البرامج، أفلام ومسلسلات ورياضة ومفضلة، من اشتراكك أو قائمة التشغيل الخاصة بك.

> VORTEX TV does not provide any content. It contains no channels, playlists, films or series. It is only a player for playlists that **you** add (Xtream login or M3U address/file). Only use sources you are legally allowed to use.

---

## Install / التثبيت

1. Open the [latest release](../../releases/latest) and download **VORTEX-TV.apk**.
2. Allow *Install unknown apps* for your browser or file manager when asked, then install.
3. Start the app, choose **Add playlist** and enter your Xtream login or M3U address.

**Requirements:** Android 7.0 (API 24) or newer.

## Updates / التحديثات

The app checks for new versions by itself. When one is available, a notice appears (bell icon); one tap downloads and installs it over the current version. Your playlists, favourites and settings stay. Every update is signed with the same key and checked before installing.

## Build from source

```
./gradlew assembleDebug      # debug APK (test key)
./gradlew testDebugUnitTest  # unit tests
```

Signed releases are built by the `Release` workflow (Actions tab) and need the signing secrets of the maintainer.

## License

VORTEX TV is free software under the **GNU General Public License v3.0** (see [LICENSE](LICENSE) and [THIRD_PARTY_NOTICES.md](THIRD_PARTY_NOTICES.md)).
It is a modified version of [IPVIO Stream](https://github.com/Emrodev/IPVIO-Stream) by Emrodev, also GPL-3.0. The original copyright notices are kept, as the license requires.
