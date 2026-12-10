#!/usr/bin/env bash
set -euo pipefail
adb shell settings put global hide_error_dialogs 1
adb shell settings put secure show_first_crash_dialog_dev_option 0
adb shell input keyevent KEYCODE_WAKEUP
adb shell wm dismiss-keyguard
adb shell wm size 1080x2340
adb shell wm density 440
adb shell am wait-for-broadcast-idle
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
adb shell am instrument -w pk.qist.retailer.test/pk.qist.retailer.ScreenCaptureRunner
mkdir -p screen-captures
adb exec-out run-as pk.qist.retailer tar -cf - -C files/screen-captures . | tar -xf - -C screen-captures
test "$(find screen-captures -name '*.png' | wc -l)" -eq 86
