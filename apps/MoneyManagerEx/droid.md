# Android-lite: MoneyManagerEx

android.jar: /usr/local/lib/android/sdk/platforms/android-37.2/android.jar
dex2jar: 1 dex files -> 5380 classes
ctorfix: 14 interface-method calls fixed in 10 classes
ctorfix: 804 pass-through constructors added where R8 builds an object with an ancestor's constructor (the class's own constructor stays unrun)
ctorfix: 0 methods with mixed-up value kinds repaired, 439 with too small a max stack
ctorfix: 805 constructors put back in 763 classes
app classes: 5516 (dropped 3 that the runtime provides)
native methods given Java bodies: 0; library loads routed: 1; native methods with no stand-in: 50
compat: 27 missing methods rewritten, 9 without helper, 21 classes absent from the rt
java resources: 110 files from the APK added to app.jar
coverage: 99.1% (70778 of 71456 framework uses), 53 missing classes, 227 missing members
## Not covered yet: Android classes in the app's code (uses; some may sit on paths it never takes)
- android.app.SearchableInfo (31)
- android.widget.ExpandableListView (17)
- android.widget.TableLayout (12)
- android.widget.NumberPicker (10)
- android.app.DatePickerDialog (9)
- android.widget.TabHost (9)
- android.widget.TableRow (9)
- android.widget.DatePicker (8)
- android.provider.DocumentsContract (7)
- android.view.inputmethod.InputConnectionWrapper (7)
- android.app.TimePickerDialog (6)
- android.view.KeyCharacterMap (6)
- android.widget.ExpandableListView$ExpandableListContextMenuInfo (6)
- android.view.ContentInfo$Builder (5)
- android.app.AppOpsManager (4)
- android.security.NetworkSecurityPolicy (4)
- android.text.PrecomputedText$Params (4)
- android.view.KeyCharacterMap$KeyData (4)
- android.view.ViewAnimationUtils (4)
- android.view.inputmethod.InputContentInfo (4)
- android.provider.ContactsContract$Contacts (3)
- android.telephony.SmsMessage (3)

## Android key store

The app keeps keys in Android's key store. On iPhone they are kept in the app's private files, not in the Secure Enclave, and fingerprint or lock-screen limits on a key are not enforced.
autostub: 80 classes generated (137 overrides inherited from the runtime), 227 members added

## Linux test run (headless Android-lite)
exit 0
SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.widget.LinearLayout.generateDefaultLayoutParams()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 14 views measured
- one-view relayout: 0.09 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.money.manager.ex density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.widget.LinearLayout.generateDefaultLayoutParams()
droid-crash: start com.money.manager.ex.tutorial.TutorialActivity: java.lang.NullPointerException: Cannot assign field "width" because "<local8>" is null
	at me.relex.circleindicator.BaseCircleIndicator.b(Unknown Source)
	at me.relex.circleindicator.CircleIndicator3.d(Unknown Source)
	at me.relex.circleindicator.CircleIndicator3.setViewPager(Unknown Source)
	at com.money.manager.ex.tutorial.TutorialActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at android.app.Activity.startActivityForResult(Activity.java:237)
	at androidx.activity.ComponentActivity.startActivityForResult(Unknown Source)
	at android.app.Activity.startActivity(Activity.java:235)
	at com.money.manager.ex.home.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for com.money.manager.ex
```

## Not covered yet: Android parts the app called while running (calls)
- android.widget.LinearLayout.generateDefaultLayoutParams() (2)

## Errors the runtime caught (the app kept going)
- start com.money.manager.ex.tutorial.TutorialActivity: java.lang.NullPointerException: Cannot assign field "width" because "<local8>" is null (2)
