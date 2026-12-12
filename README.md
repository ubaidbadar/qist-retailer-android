# Qist Retailer for Android

Static Kotlin and Jetpack Compose preview for `pk.qist.retailer`. Uses the Qist theme, Inter fonts, adaptive viewport, form state and card components adapted from [Qist Customer main](https://github.com/ubaidbadar/qist-customer/tree/c69bba9ee73ec4e75a58328cd2c585cde00f94a4).

Tap **Sign in** with empty fields to explore, or enter a ten-digit number and the demo password `retailer`. Other entries show the incorrect-password state. The three setup steps can also be explored with blank fields.

Both support choices on **Forgot password** simulate verification and open **Reset password**. **More → Change password** opens the same form. Use sample data only. No real accounts, messages, calls, payments or device changes are made. The dashboard uses local examples. Actions outside the supplied screens show a preview dialog.

Build the debug APK with `./gradlew :app:assembleDebug`.
