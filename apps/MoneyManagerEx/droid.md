# Android-lite: MoneyManagerEx

android.jar: /tmp/android-34.jar
assets: 33 files in the APK, 0 under names that start with a dot
own APK kept for native code: 7.2M
dex2jar: 1 dex files -> 5397 classes
ctorfix: 14 interface-method calls fixed in 10 classes
ctorfix: 805 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 1 added constructors call Object() (their superclass is Object, which takes no arguments)
ctorfix: 1012 shared return tails copied onto their paths in 500 methods
ctorfix: 2 methods with mixed-up value kinds repaired, 437 with too small a max stack, 308 new arrays given a slot of their own
ctorfix: 806 constructors put back in 764 classes
app classes: 5533 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 50
compat: 36 missing methods rewritten, 4 without helper, 7 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.8% (71618 of 71739 framework uses), 16 missing classes, 61 missing members
type limit: already in MobiVM's compiler
	at soot.jimple.toolkits.typing.fast.TypeResolver.inferTypes(TypeResolver.java:124)
	at soot.jimple.toolkits.typing.LabTypeGuard.lambda$older$0(LabTypeGuard.java:29)
	at java.base/java.lang.Thread.run(Thread.java:840)
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.telephony.SmsMessage (3)
- android.accessibilityservice.AccessibilityServiceInfo (2)
- android.app.ApplicationExitInfo (2)
- android.content.AbstractThreadedSyncAdapter (2)
- android.graphics.drawable.AnimatedStateListDrawable (2)
- android.graphics.text.PositionedGlyphs (2)
- android.view.RoundedCorner (2)
- android.app.AppComponentFactory (1)
- android.graphics.drawable.ColorStateListDrawable (1)
- android.graphics.text.TextRunShaper (1)
- android.hardware.biometrics.BiometricPrompt$CryptoObject (1)
- android.os.ParcelFormatException (1)
- android.text.method.ReplacementTransformationMethod (1)
- android.text.method.SingleLineTransformationMethod (1)
- android.util.EventLog (1)
- android.view.SoundEffectConstants (1)

## Missing methods and fields in classes the runtime has (uses)
- android.database.DatabaseUtils.cursorDoubleToCursorValues(Landroid/database/Cursor;Ljava/lang/String;Landroid/content/ContentValues;)V (12)
- android.database.DatabaseUtils.cursorDoubleToContentValuesIfPresent(Landroid/database/Cursor;Landroid/content/ContentValues;Ljava/lang/String;)V (8)
- android.view.View.dispatchGenericMotionEvent(Landroid/view/MotionEvent;)Z (3)
- android.view.View.dispatchProvideAutofillStructure(Landroid/view/ViewStructure;I)V (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
verify: stack sizes recomputed in 1 classes
stack sizes recomputed in 1 classes; verify: 0 of 35868 app methods have code the JVM cannot map
lx: translated and assembled on Linux (12M for both iPhone and Simulator)
autostub: 23 classes generated (35 overrides inherited from the runtime), 65 members added, 0 filled in
JDK classes used at run time that the iPhone runtime lacks: 0

## Linux test run (headless Android-lite)
exit 0
SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- ContentResolver.openInputStream null://null
- android.database.DatabaseUtils.cursorDoubleToCursorValues()

## Exploring (taps on the app's screens)
- tap 'Swipe left to continue…' -> nothing changed
- tap 'assets, and investments.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 25 views measured
- one-view relayout: 0.09 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 1.0 ms, worst 1.0 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(138,'Tanzanian shilling','','','.',' ','','',1,1,'TZS','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(138,'Tanzanian shilling','','','.',' ','','',1,1,'TZS','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(139,'Thai baht','฿','','.',' ','','',100,1,'THB','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(139,'Thai baht','฿','','.',' ','','',100,1,'THB','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(140,'Trinidad & Tobago dollar','TT$','','.',' ','','',100,1,'TTD','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(140,'Trinidad & Tobago dollar','TT$','','.',' ','','',100,1,'TTD','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(141,'Tunisian dinar','DT','','.',' ','','',100,1,'TND','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(141,'Tunisian dinar','DT','','.',' ','','',100,1,'TND','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(142,'Turkish lira','₺','','.',' ','','',100,1,'TRY','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(142,'Turkish lira','₺','','.',' ','','',100,1,'TRY','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(143,'Turkmenistani manat','m','','.',' ','','',100,1,'TMT','Fiat')
D/w31: 
INSERT INTO CURRENCYFORMATS_V1 VALUES(143,'Turkmenistani manat','m','','.',' ','','',100,1,'TMT','Fiat')

## Not covered yet: Android parts the app called while running (calls)
- android.database.DatabaseUtils.cursorDoubleToCursorValues() (1)
- ContentResolver.openInputStream null://null (1)
