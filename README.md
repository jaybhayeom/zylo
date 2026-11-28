<div align="center">
  <img src="composeApp/icon/rounded_app_icon.png" alt="Zylo App Icon" width="120" />
  <h1>Zylo</h1>
  <p><strong>A modern, ad-free music streaming and offline playback client built with Kotlin Multiplatform & Jetpack Compose.</strong></p>

  <p>
    <a href="https://github.com/jaybhayeom/zylo/releases/latest">
      <img src="https://img.shields.io/github/v/release/jaybhayeom/zylo?style=for-the-badge&color=6750A4" alt="Latest Release" />
    </a>
    <a href="https://github.com/jaybhayeom/zylo/releases">
      <img src="https://img.shields.io/github/downloads/jaybhayeom/zylo/total?style=for-the-badge&color=006A6A" alt="Total Downloads" />
    </a>
    <a href="LICENSE">
      <img src="https://img.shields.io/github/license/jaybhayeom/zylo?style=for-the-badge&color=4A6572" alt="License" />
    </a>
  </p>

  <p>
    <a href="https://github.com/jaybhayeom/zylo/releases/latest">Download APK</a> •
    <a href="#features">Features</a> •
    <a href="#architecture">Architecture</a> •
    <a href="#building-from-source">Build Guide</a> •
    <a href="#developer">Developer</a>
  </p>
</div>

---

## Overview

**Zylo** is a feature-rich music streaming and offline listening application designed around speed, clean Material 3 aesthetics, and uninterrupted playback. Powered by Kotlin Multiplatform and Jetpack Compose, Zylo combines ad-free audio streaming, synchronized lyrics, customizable player themes, audio tuning tools, and built-in GitHub release updates in a single native Android package.

---

## Download & Installation

1. Open the [**Latest Release**](https://github.com/jaybhayeom/zylo/releases/latest) page.
2. Download the signed universal **`Zylo.apk`** (`arm64-v8a`, `armeabi-v7a`, and `x86_64` supported — Android 8.0+ / API 26+).
3. Open `Zylo.apk` on your Android device and allow installation from your browser or file manager if prompted.

> [!TIP]
> Zylo includes a built-in **GitHub In-App Update System**. It checks for newer versions automatically on startup, and you can also check manually anytime from **Settings → Check for Updates**.

---

## Features

### Playback & Audio Engine
- **Ad-Free Streaming & Background Play** powered by AndroidX Media3 with queue persistence and seamless transitions
- **Offline Caching & Smart Downloads** for listening without an internet connection
- **10-Band Equalizer & AutoEq** presets with Delay, Reverb, Crossfade, and 8D Audio effects
- **SponsorBlock & Return YouTube Dislike** integration for cleaner playback and track insights
- **Sleep Timer** and **Android Auto** support

### Lyrics & Visual Experience
- **Synchronized Lyrics** sourced from LRCLIB and YouTube Transcript with timing offset and manual editing
- **Animated Lyrics Background** and dynamic color palettes extracted from album artwork
- **Multiple Now Playing Styles** including Classic, Material 3 Expressive, Apple Music-style, and SoundCloud-style layouts
- **Theme Customization** featuring System, Light, Dark, and pure black **AMOLED** modes, plus selectable app icons

### Library, Discovery & Analytics
- **Home, Charts, Moods & Genres, and Podcasts** browsing
- **Radio Builder & Replay Mix** for tailored queues based on artists, tracks, and listening history
- **On-Device Listening Analytics** with period history, charts, and shareable listening summaries
- **Playlist Management** with custom local playlists and external playlist import support
- **In-App Update Checker** powered directly by the GitHub Releases API (`jaybhayeom/zylo`)

---

## Architecture

Zylo follows **Clean Architecture** and **MVVM** across modular Kotlin Multiplatform and Android Gradle modules:

| Module | Responsibility |
|---|---|
| `androidApp` | Android entry point (`MainActivity`), Media3 service bindings, home screen widgets, Android Auto, and universal APK packaging (`Zylo.apk`) |
| `composeApp` | Shared Compose Multiplatform UI, navigation, player screens, ViewModels, `CreditScreen`, and `UpdateManager` |
| `core/common` | Shared utilities, configuration constants, and common helpers |
| `core/domain` | Domain models, repositories, and use-case contracts |
| `core/data` | Room database, DataStore preferences, caching, and repository implementations |
| `core/media` | Cross-platform media playback engines (Media3 on Android, JVM media on Desktop) |
| `core/service` | Network scrapers and integrations (YouTube Music, Lyrics, SponsorBlock, AutoEq, Spotify metadata, AI helpers) |
| `desktopApp` | Compose Desktop application target |

---

## Building from Source

### Prerequisites
- **JDK 21**
- **Android SDK** (`compileSdk` 37, `minSdk` 26, `targetSdk` 36)
- **Android Studio** (recommended) or Gradle CLI

### Clone & Build

```bash
git clone https://github.com/jaybhayeom/zylo.git
cd zylo
```

#### Build Universal Debug APK
```bash
./gradlew :androidApp:assembleDebug
```
Output: `androidApp/build/outputs/apk/debug/Zylo.apk`

#### Run Unit Tests
```bash
./gradlew :composeApp:jvmTest --tests "com.maxrave.simpmusic.utils.UpdateManagerTest"
```

#### Build Signed Release APK
Provide signing properties in `local.properties` (never commit this file) or as environment variables:

```properties
RELEASE_STORE_FILE=path/to/your-release-key.jks
RELEASE_STORE_PASSWORD=your_keystore_password
RELEASE_KEY_ALIAS=your_key_alias
RELEASE_KEY_PASSWORD=your_key_password
```

Then run:
```bash
./gradlew :androidApp:assembleRelease
```
Output: `androidApp/build/outputs/apk/release/Zylo.apk`

---

## Developer

**Om Jaybhaye**
*Independent Developer · AI & Technology · Product Creator* — Based in India

Building meaningful digital experiences through technology, creativity, and thoughtful engineering. Focused on turning ideas into intuitive, functional products.

- **Portfolio:** [omjaybhaye.figma.site](https://omjaybhaye.figma.site)
- **GitHub:** [github.com/jaybhayeom](https://github.com/jaybhayeom)
- **Email:** [om.jaybhaye.ai@gmail.com](mailto:om.jaybhaye.ai@gmail.com)

---

## Contributing

Contributions, bug reports, and feature suggestions are welcome! Please review [CONTRIBUTING.md](CONTRIBUTING.md) and the [Code of Conduct](CODE_OF_CONDUCT.md) before opening an issue or pull request.

---

## Legal Disclaimer & License

- Zylo is an independent, free, and non-commercial open-source client created for personal and educational use.
- Zylo does **not** host, store, or distribute any audio or video files. All streamed media remains on its respective third-party servers and belongs to its respective copyright holders.
- Users are responsible for complying with applicable local laws and third-party terms of service.

This project is licensed under the **GNU General Public License v3.0** — see the [LICENSE](LICENSE) file for full details.

<div align="center">
  <sub>Designed & developed with passion by <strong>Om Jaybhaye</strong>.</sub>
</div>
