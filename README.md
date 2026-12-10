# Qist Retailer Android

A standalone Jetpack Compose starter extracted from the Qist Customer design system, pinned to [customer main commit 44fea9e](https://github.com/ubaidbadar/qist-customer/tree/44fea9e0299af52863e6786ac98ad9cf454cb142).

## What's included

- Original Qist palette, Inter typography (400/500/600/700), shape and spacing tokens, responsive viewport and English/Urdu helper.
- Buttons, cards, detail rows, badges, phone/password/OTP fields, generic text field, dialog, bottom sheet, local overlay, navigation bar, skeleton, snackbar, empty state and pull-to-refresh.
- Original vector icons, brand/launcher assets and Inter font license.
- A local interactive component gallery; it is a showcase, not retailer business functionality.

## What's excluded

Customer screens, repositories, API URLs, login/session logic, payment/contract processing, Firebase, push notifications, document uploads, device administration, background jobs, signing secrets and publishing workflows. No Internet permission is declared.

## Build

Open in Android Studio or run `./gradlew :app:assembleDebug :app:lintDebug` with the compatible Android SDK/toolchain. The Gradle, AGP, Kotlin and Compose versions match the customer source. Application ID: `pk.qist.retailer`.

## Structure

```
app/src/main/kotlin/pk/qist/retailer/
  MainActivity.kt
  ui/
    DesignGallery.kt
    theme/
    layout/
    localization/
    components/
```

Keep all new visual components on the shared design system. Local presentation state belongs in the component, form state in a reusable form owner when a real form is introduced, and future API/business state outside this design layer. The gallery contains only local example data.

This is a selective source extraction into an existing empty repository, not a GitHub fork retaining the customer repository's history.
