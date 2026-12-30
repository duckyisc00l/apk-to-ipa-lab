# Missing parts: Capybara Adventure

Stopped by: nothing; it ran with no errors and no missing parts on the test run.

com.Revenko.org.CapybaraAdventure 1.1.4 · converted 2026-12-30 11:33 UTC · [run](https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52741019819)

**0 Android parts called but not translated; 4 native libraries; 99.4% of Android uses covered**

These are the parts of the app the translator could not turn into working iPhone code. To get them covered, copy the block at the end and send it to Claude.

## In the app's code but not reached on the test run

These are stand-ins too; they matter when a screen the test didn't open uses them.

- `android.media.AudioManager.startBluetoothSco()` from com.unity3d.player.HFPStatus.requestHFPStat
- `android.media.AudioManager.stopBluetoothSco()` from com.unity3d.player.HFPStatus.c
- `android.net.ConnectivityManager.getBackgroundDataSetting()` from com.unity3d.services.core.device.Device.isUsingWifi
- `android.net.http.SslError.getUrl()` from com.unity3d.services.ads.webplayer.WebPlayerView$WebPlayerClient.onReceivedSslError
- `android.view.PixelCopy.request()` from com.unity3d.player.h$a.a
- `android.webkit.ClientCertRequest.getHost()` from com.unity3d.services.ads.webplayer.WebPlayerView$WebPlayerClient.onReceivedClientCertRequest
- `android.webkit.ClientCertRequest.getPort()` from com.unity3d.services.ads.webplayer.WebPlayerView$WebPlayerClient.onReceivedClientCertRequest
- `android.webkit.RenderProcessGoneDetail.didCrash()` from com.unity3d.services.core.webview.WebViewApp$WebAppClient$2.<init>
- `android.webkit.RenderProcessGoneDetail.rendererPriorityAtExit()` from com.unity3d.services.core.webview.WebViewApp$WebAppClient$2.<init>
- `android.webkit.WebSettings.setLightTouchEnabled()` from com.unity3d.services.core.webview.WebView.<init>
- `android.webkit.WebViewClient.onFormResubmission()` from com.unity3d.services.ads.webplayer.WebPlayerView$WebPlayerClient.onFormResubmission
- `android.webkit.WebViewClient.onReceivedClientCertRequest()` from com.unity3d.services.ads.webplayer.WebPlayerView$WebPlayerClient.onReceivedClientCertRequest
- `android.webkit.WebViewClient.onReceivedHttpAuthRequest()` from com.unity3d.services.ads.webplayer.WebPlayerView$WebPlayerClient.onReceivedHttpAuthRequest
- `android.webkit.WebViewClient.onReceivedLoginRequest()` from com.unity3d.services.ads.webplayer.WebPlayerView$WebPlayerClient.onReceivedLoginRequest
- `android.webkit.WebViewClient.onReceivedSslError()` from com.unity3d.services.ads.webplayer.WebPlayerView$WebPlayerClient.onReceivedSslError
- `android.webkit.WebViewClient.onUnhandledKeyEvent()` from com.unity3d.services.ads.webplayer.WebPlayerView$WebPlayerClient.onUnhandledKeyEvent
- `android.webkit.WebViewClient.shouldOverrideKeyEvent()` from com.unity3d.services.ads.webplayer.WebPlayerView$WebPlayerClient.shouldOverrideKeyEvent

## Android classes the runtime lacks

- android.net.http.SslError (3)
- android.webkit.ClientCertRequest (2)
- android.webkit.RenderProcessGoneDetail (2)
- android.view.PixelCopy (1)

## Java parts missing on iPhone

- NO HELPER  java/lang/invoke/MethodHandle.bindTo(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;  x2
- NO HELPER  java/lang/invoke/MethodHandle.invokeWithArguments([Ljava/lang/Object;)Ljava/lang/Object;  x2
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.in(Ljava/lang/Class;)Ljava/lang/invoke/MethodHandles$Lookup;  x2
- NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflectSpecial(Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x2

## Native libraries

- `lib_burst_generated.so`
- `libil2cpp.so`
- `libmain.so`
- `libunity.so`

```
lib_burst_generated.so: code 101 KB, data 6 KB, 104 pointers, 149 exports, ADRP re-aimed 924, canary loads 0, thread pointer stubs 0, unwind table fixes 0
libil2cpp.so: code 60694 KB, data 7057 KB, 433106 pointers, 2358 exports, ADRP re-aimed 385508, canary loads 0, thread pointer stubs 1837, unwind table fixes 6659
libmain.so: code 3 KB, data 4 KB, 20 pointers, 8 exports, ADRP re-aimed 19, canary loads 0, thread pointer stubs 1, unwind table fixes 0
libunity.so: code 17488 KB, data 1313 KB, 29320 pointers, 6 exports, ADRP re-aimed 35424, canary loads 0, thread pointer stubs 2731, unwind table fixes 1
  note: x18 (cleared by Apple's kernel): 5038 instructions moved to stubs that keep it per thread
imports: 411 bound (236 shim), 2 missing: __system_property_read gethostbyaddr
```

## Send this back

Copy everything in the box and send it to Claude to get these parts into the translator.

```text
APK2IPA missing-parts feedback v1
app: Capybara Adventure | package com.Revenko.org.CapybaraAdventure | version 1.1.4 | sdk 24-34
converter: 0ef4931537 | 2026-12-30 11:33 UTC | https://github.com/duckyisc00l/apk-to-ipa-lab/actions/runs/52741019819
summary: 0 Android parts called but not translated; 4 native libraries; 99.4% of Android uses covered
verdict: Stopped by: nothing; it ran with no errors and no missing parts on the test run.
reached-not-called:
  android.media.AudioManager.startBluetoothSco()
  android.media.AudioManager.stopBluetoothSco()
  android.net.ConnectivityManager.getBackgroundDataSetting()
  android.net.http.SslError.getUrl()
  android.view.PixelCopy.request()
  android.webkit.ClientCertRequest.getHost()
  android.webkit.ClientCertRequest.getPort()
  android.webkit.RenderProcessGoneDetail.didCrash()
  android.webkit.RenderProcessGoneDetail.rendererPriorityAtExit()
  android.webkit.WebSettings.setLightTouchEnabled()
  android.webkit.WebViewClient.onFormResubmission()
  android.webkit.WebViewClient.onReceivedClientCertRequest()
  android.webkit.WebViewClient.onReceivedHttpAuthRequest()
  android.webkit.WebViewClient.onReceivedLoginRequest()
  android.webkit.WebViewClient.onReceivedSslError()
  android.webkit.WebViewClient.onUnhandledKeyEvent()
  android.webkit.WebViewClient.shouldOverrideKeyEvent()
missing-classes:
  android.net.http.SslError (3)
  android.webkit.ClientCertRequest (2)
  android.webkit.RenderProcessGoneDetail (2)
  android.view.PixelCopy (1)
java:
  NO HELPER  java/lang/invoke/MethodHandle.bindTo(Ljava/lang/Object;)Ljava/lang/invoke/MethodHandle;  x2
  NO HELPER  java/lang/invoke/MethodHandle.invokeWithArguments([Ljava/lang/Object;)Ljava/lang/Object;  x2
  NO HELPER  java/lang/invoke/MethodHandles$Lookup.in(Ljava/lang/Class;)Ljava/lang/invoke/MethodHandles$Lookup;  x2
  NO HELPER  java/lang/invoke/MethodHandles$Lookup.unreflectSpecial(Ljava/lang/reflect/Method;Ljava/lang/Class;)Ljava/lang/invoke/MethodHandle;  x2
native:
  lib_burst_generated.so
  libil2cpp.so
  libmain.so
  libunity.so
end
```
