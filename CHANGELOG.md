# Changelog

## [2.7.0]

### Added
- **Zylo Rebrand & Visual Identity**: Updated application name, launcher icons, adaptive/monochrome icons, and theme assets for Zylo.
- **Developer Profile (`CreditScreen`)**: Added developer details and clickable links for Om Jaybhaye (Portfolio, GitHub, Email).
- **GitHub In-App Update System (`UpdateManager`)**:
  - Automatic update check on app launch against the `jaybhayeom/zylo` GitHub Releases API.
  - Manual **Check for Updates** option in **Settings**.
  - Interactive **Update Available** dialog linking directly to the latest release page.
- **Universal APK Output Naming**: Configured AGP 9 `androidComponents.onVariants` so universal Debug and Release builds output cleanly as `Zylo.apk`.
- **Radio Builder & Replay Mix**: Build custom multi-artist/genre radio stations and enjoy daily Replay Mix queues.
- **Animated Lyrics Background & AMOLED Theme**: Artwork-derived animated lyrics backgrounds, pure black AMOLED mode, and Settings search.
- **Expanded AI Provider Support**: Support for OpenRouter, Groq, DeepSeek, Mistral AI, xAI, Together AI, Fireworks AI, Cerebras, and Anthropic.

### Improved
- Updated Release signing configuration and verified universal signed `Zylo.apk` (`arm64-v8a`, `armeabi-v7a`, `x86_64`).
- Hardened update dialog state handling and release build startup checks.
- Removed unused Cast integration code for leaner Android builds.
