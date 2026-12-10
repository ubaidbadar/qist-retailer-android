# Qist Retailer Android

Clean Jetpack Compose project scaffold. No app implementation or launcher activity is included.

- Application ID: `pk.qist.retailer`
- Original Gradle toolchain, version catalog and build configuration retained.
- Read [AGENTS.md](AGENTS.md) and the [Kotlin Android skill](.agent/skills/kotlin-android-excellence/SKILL.md) before implementing features.
- Existing source and test package folders are retained with placeholders. Rebuild shared components and state infrastructure according to the skill before adding screens.
- CI is retained; release and visual-check workflows are intentionally not restored.

Build checks (with a compatible Android SDK and Java toolchain):

```sh
./gradlew :app:assembleDebug :app:lintDebug :app:testDebugUnitTest
```
