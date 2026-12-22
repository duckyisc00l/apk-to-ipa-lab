SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 0 opened a screen, dialog or menu, 0 with an error

## Missing Android features hit
- ContentResolver.openInputStream null://null

## Exploring (taps on the app's screens)
- tap 'Swipe left to continue…' -> nothing changed
- tap 'assets, and investments.' -> nothing changed
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.3 ms, 25 views measured
- one-view relayout: 0.22 ms, 14 views measured

## Speed on the bench (taps)
- tap response: median 13.3 ms, worst 13.3 ms over 2 taps
- frame rate after taps: 60.0 fps (0 of 180 frames dropped)

## Notes (system actions)

## Log (last 200 lines)
```
droid: start com.money.manager.ex density 3.0 screen 1170x2289
D/WM-WrkMgrInitializer: Initializing WorkManager with default configuration.
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: ContentResolver.openInputStream null://null
droid: 4 widget provider(s) drawing their iPhone widgets
W/kq: keyset not found, will generate a new one
java.io.FileNotFoundException: can't read keyset; the pref value __androidx_security_crypto_encrypted_prefs_key_keyset__ does not exist
	at xz.t(Unknown Source)
	at m12.n(Unknown Source)
	at nu1.L(Unknown Source)
	at nu1.c(Unknown Source)
	at c70.a(Unknown Source)
	at ky1.<init>(Unknown Source)
	at ky1.x(Unknown Source)
	at com.money.manager.ex.MmexApplication.b(Unknown Source)
	at l31.<init>(Unknown Source)
	at com.money.manager.ex.MmexApplication.d(Unknown Source)
	at ux.get(Unknown Source)
	at sw.get(Unknown Source)
	at rw.<init>(Unknown Source)
	at com.money.manager.ex.widget.SummaryWidgetProvider.onUpdate(Unknown Source)
	at android.appwidget.AppWidgetProvider.onReceive(AppWidgetProvider.java:13)
	at lab.droid.Broadcasts.receive(Broadcasts.java:71)
	at lab.droid.Broadcasts.access$000(Broadcasts.java:14)
	at lab.droid.Broadcasts$1.run(Broadcasts.java:58)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:71)

W/kq: keyset not found, will generate a new one
java.io.FileNotFoundException: can't read keyset; the pref value __androidx_security_crypto_encrypted_prefs_value_keyset__ does not exist
	at xz.t(Unknown Source)
	at m12.n(Unknown Source)
	at nu1.L(Unknown Source)
	at nu1.c(Unknown Source)
	at c70.a(Unknown Source)
	at ky1.<init>(Unknown Source)
	at ky1.x(Unknown Source)
	at com.money.manager.ex.MmexApplication.b(Unknown Source)
	at l31.<init>(Unknown Source)
	at com.money.manager.ex.MmexApplication.d(Unknown Source)
	at ux.get(Unknown Source)
	at sw.get(Unknown Source)
	at rw.<init>(Unknown Source)
	at com.money.manager.ex.widget.SummaryWidgetProvider.onUpdate(Unknown Source)
	at android.appwidget.AppWidgetProvider.onReceive(AppWidgetProvider.java:13)
	at lab.droid.Broadcasts.receive(Broadcasts.java:71)
	at lab.droid.Broadcasts.access$000(Broadcasts.java:14)
	at lab.droid.Broadcasts$1.run(Broadcasts.java:58)
	at lab.droid.headless.HeadlessBackend.run(HeadlessBackend.java:133)
	at lab.droid.headless.Main.main(Main.java:71)

droid: widget drawing (no widget placed yet) com.money.manager.ex.widget.SummaryWidgetProvider: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
droid: widget drawing (no widget placed yet) com.money.manager.ex.widget.AccountBillsWidgetProvider: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
droid: widget drawing (no widget placed yet) com.money.manager.ex.widget.SingleAccountWidget: java.lang.UnsatisfiedLinkError: no sqlcipher in java.library.path: /usr/java/packages/lib:/usr/lib64:/lib64:/lib:/usr/lib
droid: widget com_money_manager_ex_widget_ButtonAddTransactionWidgetProvider-small drawn 510x510 px, 1 place(s) to tap, in 52 ms
droid: widget com_money_manager_ex_widget_ButtonAddTransactionWidgetProvider-medium drawn 1092x510 px, 1 place(s) to tap, in 30 ms
droid: widget com_money_manager_ex_widget_ButtonAddTransactionWidgetProvider-large drawn 1092x1146 px, 1 place(s) to tap, in 57 ms
D/ProfileInstaller: Installing profile for com.money.manager.ex
```
