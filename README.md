# Flames eTV

Free IPTV player for Android TV, based on the open-source [OwnTV](https://github.com/ahXN00/OwnTV) by ahXN00 and its contributors.

Flames eTV is free to use and share. It is not for sale.

## What is this

Flames eTV is a modified version of OwnTV v5.2.2 with its own name, logo and look. It supports Live TV with EPG, Movies and Series from your own IPTV playlist.

**Flames eTV does not provide any channels or content.** You need your own playlist from your own provider.

## Changes compared to OwnTV

- New name, logo, icons, splash screen and home background
- New application ID: `com.flames.etv`
- Online updater, Telegram link and icon picker removed
- About screen and texts adapted

All other parts come from OwnTV and its core libraries, unchanged.

## Movie and series posters (TMDB key)

Posters and descriptions come from TMDB. The app does not include a TMDB key, so each user adds their own free key once:

1. Create a free account at [themoviedb.org](https://www.themoviedb.org) and request an API key (Settings > API).
2. In the app open **Settings > Content & metadata > Metadata (TMDB) > Get advanced TMDB info**.
3. Enter the **API key (v3)** (or use "Get key from another device") and press **Save**.

This product uses the TMDB API but is not endorsed or certified by TMDB.

## Build from source

Requirements: Android Studio, JDK 17+.

1. Clone this repository.
2. Open it in Android Studio and let Gradle sync.
3. Build the `standard` flavor (ARM, for real TVs). The `x86_64` flavor is for the emulator only.

## License

Flames eTV is licensed under the **GNU General Public License v3.0**, the same as OwnTV. See [LICENSE](LICENSE).

- Copyright of the original code remains with OwnTV's authors and contributors.
- The complete source code of this version is in this repository.
- Fonts keep their own licences (see `extras/font-licenses`).
- The flame logo and background images are the property of the Flames eTV author.
