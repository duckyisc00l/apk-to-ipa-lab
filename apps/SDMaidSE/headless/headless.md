SUMMARY: FAIL (app errors logged)

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png

## Missing Android features hit
- system service usagestats

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.0 ms, 6 views measured
- one-view relayout: 0.03 ms, 4 views measured

## Notes (system actions)

## Log (last 200 lines)
```
droid: start eu.darken.sdmse density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
droid-missing: system service usagestats
droid-crash: Application.onCreate: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local2>" is null
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.SingleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get3(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.Hilt_App.onCreate(Unknown Source)
	at eu.darken.sdmse.App.onCreate(Unknown Source)
	at lab.droid.Droid$5.run(Droid.java:66)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.start(Droid.java:66)
	at lab.droid.headless.Main.main(Main.java:24)

droid-crash: start eu.darken.sdmse.main.ui.MainActivity: java.lang.NullPointerException: Cannot invoke "Object.getClass()" because "<local2>" is null
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get1(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get0(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$SingletonCImpl$SwitchingProvider.get(Unknown Source)
	at dagger.internal.DoubleCheck.get(Unknown Source)
	at eu.darken.sdmse.DaggerApp_HiltComponents_SingletonC$ViewModelCImpl$SwitchingProvider.get(Unknown Source)
	at androidx.lifecycle.viewmodel.InitializerViewModelFactory.create(Unknown Source)
	at dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.create(Unknown Source)
	at androidx.lifecycle.ViewModelProvider$Factory.create(Unknown Source)
	at okhttp3.Dispatcher.getViewModel$lifecycle_viewmodel(Unknown Source)
	at retrofit2.Retrofit.getValue(Unknown Source)
	at eu.darken.sdmse.main.ui.MainActivity.getVm(Unknown Source)
	at eu.darken.sdmse.main.ui.MainActivity.onCreate(Unknown Source)
	at android.app.Activity.performCreate(Activity.java:80)
	at lab.droid.Droid$9.run(Droid.java:147)
	at lab.droid.Droid.guard(Droid.java:270)
	at lab.droid.Droid.launch(Droid.java:134)
	at lab.droid.Droid.start(Droid.java:70)
	at lab.droid.headless.Main.main(Main.java:24)

D/ProfileInstaller: Installing profile for eu.darken.sdmse
```
