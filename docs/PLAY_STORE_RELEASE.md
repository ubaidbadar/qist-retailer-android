# Qist Retailer builds

Pushes to main queue signed builds for pk.qist.retailer on Google Play internal testing. Each run reads the highest bundle version from Play and adds one. The workflow verifies the APK and AAB signatures before uploading. Find APKs, checksums and reports in GitHub Actions for 14 days and release bundles for 30 days.

Pull requests targeting main, stage or dev and pushes to dev run Retailer CI. Run it manually for a signed validation APK without publishing.

## Repository Actions secrets

- PLAY_SERVICE_ACCOUNT_JSON contains the service account JSON for a publisher with access to Qist Retailer and its testing tracks.
- ANDROID_KEY_ALIAS and ANDROID_KEYSTORE_PASSWORD belong to the Retailer upload key.
- Supply ANDROID_KEYSTORE_BASE64 and ANDROID_KEY_PASSWORD for a single encoded keystore. The existing split configuration takes precedence and uses ANDROID_KEYSTORE_B64_1, ANDROID_KEYSTORE_B64_2, ANDROID_KEYSTORE_B64_3, ANDROID_KEYSTORE_B64_4A and ANDROID_KEYSTORE_B64_4B with the store password for the key.

If the Play secret is absent, a signed bundle is retained for manual upload and the run reports a publication failure. Manual bundles use build-retailer.txt plus one. Update that baseline after each manual upload. If Play rejects a request, review the app setup and permissions before retrying.
