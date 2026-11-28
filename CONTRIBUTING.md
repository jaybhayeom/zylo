# Contributing to Zylo

Thank you for your interest in contributing to **Zylo**!

## How to Contribute

1. **Open or Pick an Issue:** For non-trivial changes or new features, open an issue first using the [Bug Report](https://github.com/jaybhayeom/zylo/issues/new?template=bug_report.yml) or [Feature Request](https://github.com/jaybhayeom/zylo/issues/new?template=feature_request.yml) template so the scope can be discussed beforehand.
2. **Fork & Branch from `main`:** Create a focused topic branch (e.g., `feat/my-feature` or `fix/playback-issue`).
3. **Follow Code Conventions:**
   - Match the existing Kotlin Multiplatform, Jetpack Compose, and MVVM/Clean Architecture structure.
   - Keep changes scoped, well-typed, and free of hardcoded secrets or local machine paths (`local.properties`, `*.jks`).
4. **Verify Before Submitting:**
   - Ensure the Android debug build passes:
     ```bash
     ./gradlew :androidApp:assembleDebug
     ```
   - Run relevant unit tests:
     ```bash
     ./gradlew :composeApp:jvmTest --tests "com.maxrave.simpmusic.utils.UpdateManagerTest"
     ```
5. **Open a Pull Request:** Fill out `.github/PULL_REQUEST_TEMPLATE.md` clearly describing what changed and how it was tested.

## Code of Conduct

All participants are expected to uphold our [Code of Conduct](CODE_OF_CONDUCT.md).
