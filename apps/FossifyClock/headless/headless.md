SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- android.widget.TextClock.<init>
- android.widget.TextClock.setFormat24Hour()
- android.widget.TextClock.setFormat12Hour()
- android.media.RingtoneManager.getDefaultUri()
- android.media.RingtoneManager.getRingtone()

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 1.2 ms, 88 views measured
- one-view relayout: 0.31 ms, 60 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.clock density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-missing: android.widget.TextClock.<init>
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
I/FloatingActionButton: Setting a custom background is not supported.
D/EventBus: No subscribers registered for event class q5.e
D/EventBus: No subscribers registered for event class O5.g
droid-missing: android.widget.TextClock.setFormat24Hour()
droid-missing: android.widget.TextClock.setFormat12Hour()
W/RecyclerView: No adapter attached; skipping layout
droid-missing: android.media.RingtoneManager.getDefaultUri()
droid-missing: android.media.RingtoneManager.getRingtone()
droid-crash: uncaught on Thread-1: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null
	at f4.f.y(Unknown Source)
	at j5.e.c(Unknown Source)
	at m5.h.onCreate(Unknown Source)
	at android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(SQLiteOpenHelper.java:66)
	at android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(SQLiteOpenHelper.java:36)
	at m5.h.<init>(Unknown Source)
	at j5.e.l(Unknown Source)
	at j5.e.f(Unknown Source)
	at I5.j.a(Unknown Source)
	at J0.u.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: uncaught on Thread-5: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null
	at f4.f.y(Unknown Source)
	at j5.e.c(Unknown Source)
	at m5.h.onCreate(Unknown Source)
	at android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(SQLiteOpenHelper.java:66)
	at android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(SQLiteOpenHelper.java:36)
	at m5.h.<init>(Unknown Source)
	at j5.e.l(Unknown Source)
	at A5.O.a(Unknown Source)
	at J0.u.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: uncaught on Thread-2: java.lang.NullPointerException: Cannot invoke "android.net.Uri.toString()" because the return value of "android.media.RingtoneManager.getDefaultUri(int)" is null
	at f4.f.y(Unknown Source)
	at j5.e.c(Unknown Source)
	at m5.h.onCreate(Unknown Source)
	at android.database.sqlite.SQLiteOpenHelper.getDatabaseLocked(SQLiteOpenHelper.java:66)
	at android.database.sqlite.SQLiteOpenHelper.getWritableDatabase(SQLiteOpenHelper.java:36)
	at m5.h.<init>(Unknown Source)
	at j5.e.l(Unknown Source)
	at A5.O.a(Unknown Source)
	at J0.u.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/ProfileInstaller: Installing profile for org.fossify.clock
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
W/RecyclerView: No adapter attached; skipping layout
```
