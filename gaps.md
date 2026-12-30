# Missing parts: VPN Check

Stopped by: nothing; it runs, and 1 Android part it used still do nothing. Fixable: yes, in the translator's Android runtime.

lab.vpncheck 1.0 · converted 2026-12-30 01:19 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52653363911)

**1 Android part called but not translated; 100.0% of Android uses covered; IPA built**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## Phone-wide jobs that became part of iPhone

- VPN: an iPhone VPN (a Network Extension packet tunnel that runs the app's own VPN service; it shows in Settings > VPN). PAID ACCOUNT NEEDED: iPhone only switches it on when the IPA is signed with a paid Apple developer account whose profiles have the Network Extensions capability (packet-tunnel-provider) for the app and its .vpn extension. With a free Apple ID (SideStore, AltStore) the app installs but its VPN can't be added. VPN for some apps only (addAllowedApplication) needs a managed iPhone, so every app goes through it. iPhone stops a packet tunnel that uses much over 50 MB of memory, and the tunnel carries its own copy of the app's program (about 45 MB more in the IPA). The app can't bind to its VPN service (it runs in another process); its broadcasts come back to the app about once a second while the VPN is on. A VPN whose code is Go or C (WireGuard, OpenVPN) also needs its native library to translate.

## Called while running, not translated

The app really used these on the Linux test run; each one did nothing and returned an empty value.

- `VPN: this build can't make an iPhone VPN (no Network Extension)` (2x)

## iPhone build

IPA built.

Simulator:

    SUMMARY: PASS. launched, still running, crash reports 0, steps 3 ok / 0 failed, expects 0 passed / 0 failed
    app: com.duckyisc00l.vpncheck (VpnCheck)
    simulator: iPhone SE E72ADCE3-924A-4B15-95BB-653A8DB412F5
    Mach-O 64-bit executable x86_64
    com.duckyisc00l.vpncheck: 20054
    launched (try 1)
    ## input steps
    input tool: axe v2.4.1-dirty
    screen: 375x667 points (steps may give X and Y in points or as 50%)
    shot app
    tap 50% 22%
    shot connected
    memory in-app:
      pid 20054 6FB186F4-4AF7-48F5-9159-23D2315F29C6/VpnCheck.app/VpnCheck : VpnCheck [20054]: 64-bit Footprint: 68 MB (4096 bytes per page)
    tap 50% 30%

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: VPN Check | package lab.vpncheck | version 1.0 | sdk 21-34
converter: 19923a60bc | 2026-12-30 01:19 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52653363911
summary: 1 Android part called but not translated; 100.0% of Android uses covered; IPA built
verdict: Stopped by: nothing; it runs, and 1 Android part it used still do nothing. Fixable: yes, in the translator's Android runtime.
called-missing:
  VPN: this build can't make an iPhone VPN (no Network Extension) x2
iphone-parts:
  VPN
end
```
