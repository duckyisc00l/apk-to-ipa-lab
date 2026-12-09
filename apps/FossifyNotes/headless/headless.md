SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.2 ms, 16 views measured
- one-view relayout: 0.17 ms, 11 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start org.fossify.notes density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/AppCompatDelegate: Checking for metadata for AppLocalesMetadataHolderService : Service not found
I/AppCompatDelegate: The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
droid-crash: uncaught on Thread-1: android.database.sqlite.SQLiteException: [SQLITE_ERROR_MISSING_COLLSEQ] An SQL statement could not be prepared because a collating sequence named in that SQL statement could not be located (no such collation sequence: UNICODE) (code 1): , while compiling: SELECT * FROM notes ORDER BY title COLLATE UNICODE ASC
	at android.database.sqlite.SQLiteDatabase.error(SQLiteDatabase.java:145)
	at android.database.sqlite.SQLiteDatabase.prepare(SQLiteDatabase.java:66)
	at android.database.sqlite.SQLiteProgram.<init>(SQLiteProgram.java:12)
	at android.database.sqlite.SQLiteQuery.<init>(SQLiteQuery.java:3)
	at android.database.sqlite.SQLiteDirectCursorDriver.query(SQLiteDirectCursorDriver.java:7)
	at android.database.sqlite.SQLiteDatabase.rawQueryWithFactory(SQLiteDatabase.java:177)
	at android.database.sqlite.SQLiteDatabase.rawQueryWithFactory(SQLiteDatabase.java:174)
	at u2.b.j(Unknown Source)
	at v2.e.n(Unknown Source)
	at v2.e.getColumnCount(Unknown Source)
	at j2.x.g(Unknown Source)
	at j2.x.f(Unknown Source)
	at j2.x.l(Unknown Source)
	at C5.b.j(Unknown Source)
	at o2.b.r(Unknown Source)
	at o2.b.h(Unknown Source)
	at l2.q.r(Unknown Source)
	at l2.q.h(Unknown Source)
	at j2.x.y(Unknown Source)
	at H4.z.z(Unknown Source)
	at l2.r.H(Unknown Source)
	at o2.c.r(Unknown Source)
	at o2.c.h(Unknown Source)
	at j2.x.y(Unknown Source)
	at H4.z.z(Unknown Source)
	at o2.d.r(Unknown Source)
	at o2.d.h(Unknown Source)
	at l2.E.r(Unknown Source)
	at l2.E.h(Unknown Source)
	at H4.a.i0(Unknown Source)
	at l2.G.r(Unknown Source)
	at l4.a.g(Unknown Source)
	at H4.F.run(Unknown Source)
	at H4.Q.W(Unknown Source)
	at H4.z.u(Unknown Source)
	at com.bumptech.glide.d.O(Unknown Source)
	at C5.e.c(Unknown Source)
	at A5.i.a(Unknown Source)
	at A5.j.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-crash: uncaught on Thread-2: android.database.sqlite.SQLiteException: [SQLITE_ERROR_MISSING_COLLSEQ] An SQL statement could not be prepared because a collating sequence named in that SQL statement could not be located (no such collation sequence: UNICODE) (code 1): , while compiling: SELECT * FROM notes ORDER BY title COLLATE UNICODE ASC
	at android.database.sqlite.SQLiteDatabase.error(SQLiteDatabase.java:145)
	at android.database.sqlite.SQLiteDatabase.prepare(SQLiteDatabase.java:66)
	at android.database.sqlite.SQLiteProgram.<init>(SQLiteProgram.java:12)
	at android.database.sqlite.SQLiteQuery.<init>(SQLiteQuery.java:3)
	at android.database.sqlite.SQLiteDirectCursorDriver.query(SQLiteDirectCursorDriver.java:7)
	at android.database.sqlite.SQLiteDatabase.rawQueryWithFactory(SQLiteDatabase.java:177)
	at android.database.sqlite.SQLiteDatabase.rawQueryWithFactory(SQLiteDatabase.java:174)
	at u2.b.j(Unknown Source)
	at v2.e.n(Unknown Source)
	at v2.e.getColumnCount(Unknown Source)
	at j2.x.g(Unknown Source)
	at j2.x.f(Unknown Source)
	at j2.x.l(Unknown Source)
	at C5.b.j(Unknown Source)
	at o2.b.r(Unknown Source)
	at o2.b.h(Unknown Source)
	at l2.q.r(Unknown Source)
	at l2.q.h(Unknown Source)
	at j2.x.y(Unknown Source)
	at H4.z.z(Unknown Source)
	at l2.r.H(Unknown Source)
	at o2.c.r(Unknown Source)
	at o2.c.h(Unknown Source)
	at j2.x.y(Unknown Source)
	at H4.z.z(Unknown Source)
	at o2.d.r(Unknown Source)
	at o2.d.h(Unknown Source)
	at l2.E.r(Unknown Source)
	at l2.E.h(Unknown Source)
	at H4.a.i0(Unknown Source)
	at l2.G.r(Unknown Source)
	at l4.a.g(Unknown Source)
	at H4.F.run(Unknown Source)
	at H4.Q.W(Unknown Source)
	at H4.z.u(Unknown Source)
	at com.bumptech.glide.d.O(Unknown Source)
	at C5.e.c(Unknown Source)
	at A5.i.a(Unknown Source)
	at A5.j.run(Unknown Source)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/ProfileInstaller: Installing profile for org.fossify.notes
```
