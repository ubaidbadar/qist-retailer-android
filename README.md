# Qist Retailer Android

A standalone Jetpack Compose starter extracted from the Qist Customer design system, pinned to [customer main commit 44fea9e](https://github.com/ubaidbadar/qist-customer/tree/44fea9e0299af52863e6786ac98ad9cf454cb142).

## What's included

- Original Qist palette, Inter typography (400/500/600/700), shape and spacing tokens, responsive viewport and English/Urdu helper.
- Buttons, cards, detail rows, badges, phone/password/OTP fields, generic text field, dialog, bottom sheet, local overlay, navigation bar, skeleton, snackbar, empty state and pull-to-refresh.
- Original vector icons, brand/launcher assets and Inter font license.
- 86 native retailer screen previews. Launch into the owner dashboard, follow the linked flows, or open **More → Browse screen previews** for staff, onboarding, empty, offline and planned states. The original component gallery is available from that index.
- Preview data is local. External operations such as account sign-in, recording a payment, scanning a real device and issuing a phone command are simulated.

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

Keep all new visual components on the shared design system. Local presentation state belongs in the component, form state in the shared QistForm owner, and future API/business state outside this design layer. The gallery contains only local example data.

This is a selective source extraction into an existing empty repository, not a GitHub fork retaining the customer repository's history.

## Shared state infrastructure

- `core/QistForm.kt`: typed model/field accessors, validation, touched/dirty state, structured server errors, reset and submission through QistMutation.
- `core/QistMutation.kt`: one typed suspend action, automatic idle/running/done/failed states; no silent retries or replacement of a running write.
- `core/QistQuery.kt`: typed, session-owned query store, same-key request deduplication, freshness, retained data on refresh/failure, targeted update/invalidation and cancellation. One store per resource type and authorization scope; keep in a ViewModel or repository for production, clear it on logout, and release unused keys. Default cache capacity 32 keys, freshness 30 seconds. No persistent cache or transport implementation.
- `QistFormContent`: automatic field binding, text/phone/password/code/select/checkbox/date controls, submit/reset buttons and errors.
- `QistQueryContent`: initial loading, disabled/idle, empty, success, retry, retained content during refresh; `QistMutationButton` binds to the same mutation owner.

The Fields and Feedback gallery tabs exercise these features using local suspend functions. No backend URL, HTTP client, real credentials, Internet permission or network integration is included. A future repository adapter can map safe API errors to QistRequestException and update the appropriate query on confirmed writes.

Build/test: `./gradlew :app:assembleDebug :app:lintDebug :app:testDebugUnitTest`.
