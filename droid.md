# Android-lite: SigGen

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: patched NewTransformer.java into dex-ir-2.4.39.jar
dex2jar: 1 dex files -> 34 classes
ctorfix: 0 constructors put back in 0 classes
app classes: 34 (dropped 0 that the runtime provides)
compat: 0 missing methods rewritten, 0 without helper, 0 classes absent from the rt
java resources: 1 files from the APK added to app.jar
coverage: 97.4% (906 of 930 framework uses), 8 missing classes, 0 missing members
## Missing Android classes (uses)
- android.preference.PreferenceFragment (10)
- android.widget.PopupMenu (4)
- android.preference.DialogPreference (2)
- android.preference.Preference (2)
- android.preference.PreferenceScreen (2)
- android.telephony.TelephonyManager (2)
- android.content.Intent$ShortcutIconResource (1)
- android.telephony.PhoneStateListener (1)

## Missing methods and fields in classes the runtime has (uses)

## Missing uses by package
- android.preference: 16
- android.widget: 4
- android.telephony: 3
- android.content: 1
autostub: 11 classes generated (12 overrides inherited from the runtime), 0 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.telephony.PhoneStateListener.<init>
- system service phone
- BitmapShader

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.billthefarmer.siggen density 3.0 screen 1170x2289
audio: pcm stream 48000 Hz, 1 ch, buffer 1920 frames
droid-missing: android.telephony.PhoneStateListener.<init>
droid-missing: system service phone
droid-missing: BitmapShader
audio: pcm peak 1.0 after 3 writes
```
      2 droid-missing: system service phone
      2 droid-missing: android.telephony.PhoneStateListener.<init>
      2 droid-missing: BitmapShader
autostub: 11 classes generated (12 overrides inherited from the runtime), 0 members added
app: Signal Generator 1.37 (137), orientation landscape
Simulator build: exit 0 in 269 s
iPhone build: exit 0 in 277 s
total 36280
drwxr-xr-x   5 runner  staff       160 Dec 14 16:14 .
drwxr-xr-x  10 runner  staff       320 Dec 14 16:09 ..
drwxrwxrwx  12 runner  staff       384 Dec 14 16:14 SigGen.app
drwxrwxrwx   3 runner  staff        96 Dec 14 16:13 SigGen.app.dSYM
-rw-rw-rw-   1 runner  staff  17702466 Dec 14 16:14 SigGen.ipa
