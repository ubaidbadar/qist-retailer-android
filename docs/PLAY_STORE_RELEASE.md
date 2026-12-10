# Retailer app CI and Google Play releases

| Branch | Purpose | On push |
| --- | --- | --- |
| main | Development | Build APK, Android Lint, unit-test tasks |
| stage | Internal testing | CI, then signed AAB artifact for manual upload to the Play internal track |

Open pull requests from a feature branch to `main`. Pull requests run CI without release credentials. Each release builds the exact pushed commit and waits for CI. This app has **no production track** — internal testing only.

Play app: **Qist Retailer**, package `pk.qist.retailer`, App ID `4974627683999907808`, under Badar Digital. Status: Draft / Not published, free, English (US). Upload key alias `qist-retailer`, SHA-256 fingerprint `00:5A:5F:9B:05:64:93:5D:37:54:F4:8C:1A:74:1C:1D:6E:BE:35:F4:56:AB:3A:97:6E:3B:27:DB:99:F8:47:E9`, valid until 4 Dec 2051. AABs are Play upload files. Install debug APK artifacts directly on a test device.

## Required GitHub Actions secrets

Add these to **ubaidbadar/qist-retailer-android**. Repository secrets are not copied from another repository. Do **not** put a keystore, password, or service-account JSON in any file or PR — secrets live only in GitHub Actions secrets.

- ANDROID_KEYSTORE_BASE64 — base64 of the retailer app's new upload keystore (alias `qist-retailer`).
- ANDROID_KEYSTORE_PASSWORD — keystore password.
- ANDROID_KEY_ALIAS — upload key alias (`qist-retailer`).
- ANDROID_KEY_PASSWORD — key password.

There is **no `PLAY_SERVICE_ACCOUNT_JSON` secret yet**, and the workflow does **not** upload to Play automatically. The service account `qist-play-upload@qist-a.iam.gserviceaccount.com` already has access to Qist Retailer in Play Console with the same 7 app permissions as for Qist Customer, but no JSON key for it has been added to this repo, so automated Play upload is a future step, not part of this PR.

Use the new retailer key only — it must match the upload certificate for this Play app. Do not reuse the customer keystore.

## First internal release (manual upload)

1. Set the 4 keystore secrets above in the repo.
2. Merge this PR to `main`, then create the `stage` branch from `main` (do not create `stage` before the secrets are set).
3. Push `main` to `stage` (or merge `main` into `stage`). The Play workflow builds a signed AAB and uploads it as the artifact `qist-retailer-internal-<versionCode>` (retention 30 days).
4. Download that AAB from the workflow run artifacts.
5. In Play Console, open Qist Retailer → Testing → Internal testing → Create new release, upload the signed AAB, add internal testers, then preview and confirm the release. A draft app may require completing its initial draft release in Play Console before completed releases are accepted.

Before a closed test or production, the 11 "Finish setting up your app" items in Play Console (privacy policy, app access, ads, content rating, target audience, data safety, government apps, financial features, health, app category/contact details, store listing) must be completed. Internal testing can be used for initial quality checks before that setup is finished.

## Versioning

The user-visible versionName stays in `app/build.gradle.kts` (`0.1.0`). Update it deliberately for each product release.

CD sets versionCode through `qist.retailer.versionCode`, bumping by exactly 1 per release. The base is the value in `build-retailer.txt` at the repo root. The file starts at `0`, so the first release is code `1`. After a successful build, the workflow writes the new code back into `build-retailer.txt` on `stage` (`[skip ci] Bump versionCode to <code>`); that commit is best-effort (continue-on-error) and never fails the release. Local builds default to the `build-retailer.txt` value (fallback 1 if the file is missing).

## Store screenshots

The store screenshots supplied for this app are 6 PNGs, all 1080x1920, in `workspace/goals/qist-retailer-internal-testing-deployment/files/store-listing-screenshots/`:

- `01-shop-at-a-glance.png`
- `02-find-a-customer.png`
- `03-start-an-installment-sale.png`
- `04-track-each-installment.png`
- `05-record-a-collection.png`
- `06-browse-phone-inventory.png`

These are polished mockups showing intended retailer functionality with sample data (Al-Noor Mobiles, Rs 42,500 collected, customers, new sale, installment schedule, collection keypad, phone inventory). They are **not** actual screenshots of the current v0.1.0 gallery build, which has none of those screens yet. Use them for the Play store listing as supplied, but do not present them as screenshots of the current build.

## Checks and limitations

CI runs `:app:assembleDebug`, `:app:lintDebug`, `:app:testDebugUnitTest`. A unit-test task reporting NO-SOURCE means there are no tests for that variant, not that test assertions passed. CI does not run emulator tests. The release build does not enable minify/shrinkResources — this repo has no ProGuard files.

Missing signing secrets fail the publish job with a clear error after CI. Publishing is not verified until a real signed AAB is built and uploaded in Play Console.

The app currently is a design-system gallery only: no login, no API, no internet permission, no payments, no Firebase. Store-readiness, privacy declarations and real retailer functionality remain separate product work.

## References

- https://developers.google.com/android-publisher/getting_started
- https://developer.android.com/studio/publish/versioning
