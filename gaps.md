# Missing parts: personalDNSfilter

Stopped by: nothing; it runs, and 1 Android part it used still do nothing. Fixable: yes, in the translator's Android runtime.

dnsfilter.android 1.50.61.5 · converted 2026-12-29 22:43 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52629836499)

**1 Android part called but not translated; 99.4% of Android uses covered; IPA built**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- VPN: an iPhone VPN (a Network Extension packet tunnel that runs the app's own VPN service; it shows in Settings > VPN). PAID ACCOUNT NEEDED: iPhone only switches it on when the IPA is signed with a paid Apple developer account whose profiles have the Network Extensions capability (packet-tunnel-provider) for the app and its .vpn extension. With a free Apple ID (SideStore, AltStore) the app installs but its VPN can't be added. VPN for some apps only (addAllowedApplication) needs a managed iPhone, so every app goes through it. iPhone stops a packet tunnel that uses much over 50 MB of memory, and the tunnel carries its own copy of the app's program (about 45 MB more in the IPA). The app can't bind to its VPN service (it runs in another process); its broadcasts come back to the app about once a second while the VPN is on. A VPN whose code is Go or C (WireGuard, OpenVPN) also needs its native library to translate.

## Phone-wide jobs iPhone keeps to Apple

The app keeps its other features; these jobs can't be done by any iPhone app.

- Quick settings tile: iPhone's Control Center takes no tiles from this app.

## Called while running, not translated

The app really used these on the Linux test run; each one did nothing and returned an empty value.

- `VPN: this build can't make an iPhone VPN (no Network Extension)` (2x)

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.service.quicksettings.Tile.setIcon()` from util.http.DOHHttp2Util$$ExternalSyntheticApiModelOutline0.m
- `android.service.quicksettings.Tile.setState()` from util.http.DOHHttp2Util$$ExternalSyntheticApiModelOutline0.m
- `android.service.quicksettings.Tile.updateTile()` from util.http.DOHHttp2Util$$ExternalSyntheticApiModelOutline0.m
- `android.service.quicksettings.TileService.getQsTile()` from util.http.DOHHttp2Util$$ExternalSyntheticApiModelOutline0.m
- `android.service.quicksettings.TileService.onClick()` from dnsfilter.android.DNSFilterTileService.onClick
- `android.service.quicksettings.TileService.onStartListening()` from dnsfilter.android.DNSFilterTileService.onStartListening
- `android.service.quicksettings.TileService.onTileAdded()` from dnsfilter.android.DNSFilterTileService.onTileAdded
- `android.service.quicksettings.TileService.requestListeningState()` from util.http.DOHHttp2Util$$ExternalSyntheticApiModelOutline0.m
- `android.service.quicksettings.TileService.startActivityAndCollapse()` from util.http.DOHHttp2Util$$ExternalSyntheticApiModelOutline0.m
- `android.service.quicksettings.TileService.startActivityAndCollapse()` from util.http.DOHHttp2Util$$ExternalSyntheticApiModelOutline0.m

## Android classes the runtime lacks

- android.service.quicksettings.TileService (10)
- android.service.quicksettings.Tile (3)

## iPhone build

IPA built.

## Called but missing in the Simulator

- `VPN for some apps only (addAllowedApplication): an iPhone VPN covers every app unless the phone is managed (MDM)` (3x)
- `android.service.quicksettings.TileService.requestListeningState()` (3x)

Simulator:

    SUMMARY: PASS. launched, still running, crash reports 0, steps 1 ok / 0 failed, expects 0 passed / 0 failed
    app: com.duckyisc00l.personaldnsfilter (PersonalDNSfilter)
    simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
    Mach-O 64-bit executable x86_64
    com.duckyisc00l.personaldnsfilter: 25153
    launched (try 1)
    ## input steps
    input tool: axe v2.4.1-dirty
    screen: 375x667 points (steps may give X and Y in points or as 50%)
    shot first-start
    memory in-app:
      pid 25153 AF04A4B8-153B-4547-B9FA-6C2F619122D2/PersonalDNSfilter.app/PersonalDNSfilt : PersonalDNSfilter [25153]: 64-bit Footprint: 82 MB (4096 bytes per page)
    relaunch 
    shot second-start
    memory second-start:

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: personalDNSfilter | package dnsfilter.android | version 1.50.61.5 | sdk 17-36
converter: 81b956f19b | 2026-12-29 22:43 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52629836499
summary: 1 Android part called but not translated; 99.4% of Android uses covered; IPA built
verdict: Stopped by: nothing; it runs, and 1 Android part it used still do nothing. Fixable: yes, in the translator's Android runtime.
called-missing:
  VPN: this build can't make an iPhone VPN (no Network Extension) x2
reached-not-called:
  android.service.quicksettings.Tile.setIcon()
  android.service.quicksettings.Tile.setState()
  android.service.quicksettings.Tile.updateTile()
  android.service.quicksettings.TileService.getQsTile()
  android.service.quicksettings.TileService.onClick()
  android.service.quicksettings.TileService.onStartListening()
  android.service.quicksettings.TileService.onTileAdded()
  android.service.quicksettings.TileService.requestListeningState()
  android.service.quicksettings.TileService.startActivityAndCollapse()
  android.service.quicksettings.TileService.startActivityAndCollapse()
missing-classes:
  android.service.quicksettings.TileService (10)
  android.service.quicksettings.Tile (3)
iphone-parts:
  VPN
kept-to-apple:
  Quick settings tile
ios-called-missing:
  VPN for some apps only (addAllowedApplication): an iPhone VPN covers every app unless the phone is managed (MDM) x3
  android.service.quicksettings.TileService.requestListeningState() x3
end
```
