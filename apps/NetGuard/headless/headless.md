SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 7 taps, 6 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.net.VpnService.<init>

## Exploring (taps on the app's screens)
- tap 'OK' -> opened a dialog
- tap 'Search for app' -> opened a dialog
- tap 'Filter apps' -> opened a dialog
- tap 'Sort apps' -> opened a dialog
- tap 'Collapse' -> opened a dialog
- tap 'NetGuard' -> opened a dialog
- tap 'I DISAGREE' -> the screen changed
- (couldn't get back to the first screen; stopped exploring)
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.4 ms, 63 views measured
- one-view relayout: 0.04 ms, 16 views measured

## Speed on the bench (taps)
- tap response: median 4.1 ms, worst 30.9 ms over 7 taps
- frame rate after taps: 59.6 fps (4 of 630 frames dropped)

## Notes (system actions)
- StoreKit observer added
- StoreKit restore

## Log (last 200 lines)
```
droid: start eu.faircode.netguard density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
I/NetGuard.App: Create version=2.337/2026080101
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/NetGuard.Main: Create version=2.337/2026080101
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/NetGuard.Receiver: Upgrading from version -1 to 2026080101
I/NetGuard.Receiver: Initializing sdk=34
droid-missing: android.net.VpnService.<init>
I/NetGuard.Service: Create version=2.337/2026080101
I/NetGuard.Service: Created context=281130647121792
I/NetGuard.Service: Starting listening to network changes
I/NetGuard.Service: Received Intent { act=null cmp=eu.faircode.netguard/.ServiceSinkhole (has extras) }
D/NetGuard.Util: Command=stop (ServiceSinkhole$Command)
Reason=UI (String)
Temporary=false (Boolean)

I/NetGuard.Service: Start intent=Intent { act=null cmp=eu.faircode.netguard/.ServiceSinkhole (has extras) } command=stop reason=UI vpn=false user=0
I/NetGuard.Service: Executing intent=Intent { act=null cmp=eu.faircode.netguard/.ServiceSinkhole (has extras) } command=stop reason=UI vpn=false user=0
I/NetGuard.Service: Starting listening for interactive state changes
I/NetGuard.Service: Messages=false wakelock=false
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/NetGuard.Main: Update search=null
I/NetGuard.IAB: Bind
droid-gms: Google Play Billing -> StoreKit: products come from App Store Connect (same product ids); purchases carry no Google signature, so check them on your server with Apple
headless: StoreKit observer added
droid-gms: client-side Play services check answered by the stand-in (GoogleApiAvailability reports SUCCESS)
I/NetGuard.Main: Resume
I/NetGuard.Service: Available network=100
I/NetGuard.Service: Changed capabilities=100 caps=android.net.NetworkCapabilities@7a67e3c6
I/NetGuard.Service: Connected=true/true unmetered=false/false generation=null/null
I/NetGuard.Service: Changed properties=100 props=android.net.LinkProperties@15713d56
I/NetGuard.Service: Changed link properties=android.net.LinkProperties@15713d56DNS cur=DNS prv=null
I/NetGuard.Monitor: Available network 100 android.net.NetworkInfo@63f259c3
I/NetGuard.Monitor: Capabilities=android.net.NetworkCapabilities@26ceffa8
I/NetGuard.Monitor: New capabilities network 100 android.net.NetworkInfo@7c8c9a05
I/NetGuard.Monitor: Capabilities=android.net.NetworkCapabilities@d41f816
I/NetGuard.Service: Received Intent { act=eu.faircode.netguard.HOUSE_HOLDING cmp=eu.faircode.netguard/.ServiceSinkhole }
I/NetGuard.Service: Start intent=Intent { act=eu.faircode.netguard.HOUSE_HOLDING cmp=eu.faircode.netguard/.ServiceSinkhole (has extras) } command=householding reason=null vpn=false user=0
I/NetGuard.Service: Executing intent=Intent { act=eu.faircode.netguard.HOUSE_HOLDING cmp=eu.faircode.netguard/.ServiceSinkhole (has extras) } command=householding reason=null vpn=false user=0
I/NetGuard.IAB: Connected
droid-gms: Purchases on a fresh install: asked the App Store to restore them once (subscriptions and non-consumables); they arrive as purchase updates
I/NetGuard.IAB: getPurchases
D/NetGuard.Util: RESPONSE_CODE=0 (Integer)
DEBUG_MESSAGE= (String)
INAPP_PURCHASE_ITEM_LIST=[] (ArrayList)
INAPP_PURCHASE_DATA_LIST=[] (ArrayList)
INAPP_DATA_SIGNATURE_LIST=[] (ArrayList)

I/NetGuard.IAB: Response=OK
I/NetGuard.IAB: getPurchases
D/NetGuard.Util: RESPONSE_CODE=0 (Integer)
DEBUG_MESSAGE= (String)
INAPP_PURCHASE_ITEM_LIST=[] (ArrayList)
INAPP_PURCHASE_DATA_LIST=[] (ArrayList)
INAPP_DATA_SIGNATURE_LIST=[] (ArrayList)

I/NetGuard.IAB: Response=OK
I/NetGuard.Main: Preference log=false
I/NetGuard.Main: Preference install=false
I/NetGuard.Main: Preference show_stats=false
I/NetGuard.IAB: Unbind
I/NetGuard.Main: Received Intent { act=eu.faircode.netguard.ACTION_QUEUE_CHANGED (has extras) }
D/NetGuard.Util: Size=1 (Integer)

headless: StoreKit restore
droid: widget eu_faircode_netguard_WidgetMain-small drawn 510x510 px, 1 place(s) to tap, in 44 ms
droid: widget eu_faircode_netguard_WidgetMain-medium drawn 1092x510 px, 1 place(s) to tap, in 29 ms
I/NetGuard.Database: Creating database Netguard version 22
I/NetGuard.Database: Creating log table
I/NetGuard.Database: Creating access table
I/NetGuard.Database: Creating dns table
I/NetGuard.Database: Creating forward table
I/NetGuard.Database: Creating app table
I/NetGuard.Database: Cleanup log before=Dec 26, 2026, 11:02:06 AM rows=0
W/NetGuard.Util: java.lang.IllegalArgumentException: Unknown package: com.google.android.gms
java.lang.IllegalArgumentException: Unknown package: com.google.android.gms
	at android.content.pm.PackageManager.getApplicationEnabledSetting(PackageManager.java:401)
	at eu.faircode.netguard.Util.isEnabled(Unknown Source)
	at eu.faircode.netguard.Rule.isEnabled(Unknown Source)
	at eu.faircode.netguard.Rule.<init>(Unknown Source)
	at eu.faircode.netguard.Rule.getRules(Unknown Source)
	at eu.faircode.netguard.ActivityMain$25.doInBackground(Unknown Source)
	at eu.faircode.netguard.ActivityMain$25.doInBackground(Unknown Source)
	at android.os.AsyncTask$1.call(AsyncTask.java:18)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

I/NetGuard.Database: Cleanup DNS
I/NetGuard.Service: Messages=false wakelock=false
W/NetGuard.Util: java.lang.IllegalArgumentException: Unknown package: com.android.vending
java.lang.IllegalArgumentException: Unknown package: com.android.vending
	at android.content.pm.PackageManager.getApplicationEnabledSetting(PackageManager.java:401)
	at eu.faircode.netguard.Util.isEnabled(Unknown Source)
	at eu.faircode.netguard.Rule.isEnabled(Unknown Source)
	at eu.faircode.netguard.Rule.<init>(Unknown Source)
	at eu.faircode.netguard.Rule.getRules(Unknown Source)
	at eu.faircode.netguard.ActivityMain$25.doInBackground(Unknown Source)
	at eu.faircode.netguard.ActivityMain$25.doInBackground(Unknown Source)
	at android.os.AsyncTask$1.call(AsyncTask.java:18)
	at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:264)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid: widget eu_faircode_netguard_WidgetMain-large drawn 1092x1146 px, 1 place(s) to tap, in 56 ms
I/NetGuard.Main: Received Intent { act=eu.faircode.netguard.ACTION_QUEUE_CHANGED (has extras) }
D/NetGuard.Util: Size=0 (Integer)

droid-gms: App Store restore finished
droid: 2 widget provider(s) drawing their iPhone widgets
droid: widget eu_faircode_netguard_WidgetMain-small drawn 510x510 px, 1 place(s) to tap, in 12 ms
droid: widget eu_faircode_netguard_WidgetMain-medium drawn 1092x510 px, 1 place(s) to tap, in 21 ms
droid: widget eu_faircode_netguard_WidgetMain-large drawn 1092x1146 px, 1 place(s) to tap, in 51 ms
droid: widget eu_faircode_netguard_WidgetLockdown-small drawn 510x510 px, 1 place(s) to tap, in 16 ms
droid: widget eu_faircode_netguard_WidgetLockdown-medium drawn 1092x510 px, 1 place(s) to tap, in 21 ms
droid: widget eu_faircode_netguard_WidgetLockdown-large drawn 1092x1146 px, 1 place(s) to tap, in 43 ms
D/ProfileInstaller: Installing profile for eu.faircode.netguard
I/NetGuard.Main: Preference hint_system=false
I/NetGuard.Main: Menu=Search for app
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{55dfcc6 id 7f090118}
droid: focus androidx.appcompat.widget.SearchView$SearchAutoComplete{55dfcc6 id 7f090118}
I/NetGuard.Main: Menu=Filter apps
I/NetGuard.Main: Menu=Sort apps
I/NetGuard.Main: Pause
I/NetGuard.Main: Destroy
I/NetGuard.Main: Create version=2.337/2026080101
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/NetGuard.Service: Received Intent { act=null cmp=eu.faircode.netguard/.ServiceSinkhole (has extras) }
D/NetGuard.Util: Command=stop (ServiceSinkhole$Command)
Reason=UI (String)
Temporary=false (Boolean)

I/NetGuard.Service: Start intent=Intent { act=null cmp=eu.faircode.netguard/.ServiceSinkhole (has extras) } command=stop reason=UI vpn=false user=0
I/NetGuard.Service: Executing intent=Intent { act=null cmp=eu.faircode.netguard/.ServiceSinkhole (has extras) } command=stop reason=UI vpn=false user=0
I/NetGuard.Service: Messages=false wakelock=false
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/NetGuard.Main: Update search=null
I/NetGuard.IAB: Bind
I/NetGuard.Main: Resume
I/NetGuard.IAB: Connected
I/NetGuard.IAB: getPurchases
D/NetGuard.Util: RESPONSE_CODE=0 (Integer)
DEBUG_MESSAGE= (String)
INAPP_PURCHASE_ITEM_LIST=[] (ArrayList)
INAPP_PURCHASE_DATA_LIST=[] (ArrayList)
INAPP_DATA_SIGNATURE_LIST=[] (ArrayList)

I/NetGuard.IAB: Response=OK
I/NetGuard.IAB: getPurchases
D/NetGuard.Util: RESPONSE_CODE=0 (Integer)
DEBUG_MESSAGE= (String)
INAPP_PURCHASE_ITEM_LIST=[] (ArrayList)
INAPP_PURCHASE_DATA_LIST=[] (ArrayList)
INAPP_DATA_SIGNATURE_LIST=[] (ArrayList)

I/NetGuard.IAB: Response=OK
I/NetGuard.IAB: Unbind
droid: widget eu_faircode_netguard_WidgetMain-small drawn 510x510 px, 1 place(s) to tap, in 12 ms
droid: widget eu_faircode_netguard_WidgetMain-medium drawn 1092x510 px, 1 place(s) to tap, in 20 ms
droid: widget eu_faircode_netguard_WidgetMain-large drawn 1092x1146 px, 1 place(s) to tap, in 45 ms
```
