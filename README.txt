SMS Fake Success — LSPosed module (root)
=========================================

Features (sab on/off switches):
1. Intercept outgoing SMS — SmsManager + ISms binder dono pe hook.
   SMS radio pe nahi jaata, sender app ko fake Sent + Delivered milta hai.
2. Fake record in Sent box — Messages app me SMS sent dikhta hai
   (sirf local record; SMS network pe gaya nahi).
3. Hide incoming SMS — dusri apps ko SMS dikhai nahi deta (provider pe empty cursor).
4. Activity log — har intercepted SMS ka number, message, timestamp.

Nothing Phone 2a (Android 14) compatible — minSdk 23, targetSdk 33,
compileSdk 34. Nothing OS stock telephony stack pe chalega.

Setup:
1. Root + LSPosed installed hona chahiye.
2. APK install karo. LSPosed > Modules me enable karo.
3. Scope: "Android System (android)" + wo apps jahan se SMS bhejna hai.
4. Is app kholo, switches set karo.
5. Target apps force-stop karke reopen karo.
6. Test: kisi app se SMS bhejo — "Sent/Delivered" dikhega, kuch nahi jayega.
   Logcat tag: NovaSmsFake

Build (PC pe): Android Studio > Open > gradle assembleDebug
  ya command line: gradle assembleDebug
APK: app/build/outputs/apk/debug/app-debug.apk

Files:
  app/src/main/java/com/nova/smsfake/MainHook.java   — Xposed hooks
  app/src/main/java/com/nova/smsfake/MainActivity.java — UI switches + log
  app/src/main/assets/xposed_init                    — entry point


Xposed dependency note:
- settings.gradle me official Xposed Maven repo add hai:
    maven { url 'https://api.xposed.info/maven/' }
- Agar repo unreachable ho, toh xposed-stub/ folder ke .java files ko
  app/src/main/java/ me copy kar do (package de.robv.android.xposed.*).
  Ye sirf compile-time stubs hain; runtime pe LSPosed ka real API use hota hai.


--- v1.2: Telegram forwarding of intercepted SMS ---
Jab bhi SMS intercept ho (block + fake success), uska number + message
Telegram bot pe bhi bheja jaata hai. App me Telegram token + chat ID
enter karo, "Forward intercepted SMS to Telegram" switch ON rakho.
HTTP call background thread pe fire-and-forget hai — hook block nahi hota,
SMS instant block + fake success milta hai.
