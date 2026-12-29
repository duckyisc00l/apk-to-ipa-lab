SUMMARY: PASS

## Steps
- `wait 3000` -> ok
- `shot 01-launch` -> saved 01-launch.png
- `dump 01-launch` -> saved 01-launch.tree.txt
- `wait 3000` -> ok
- `shot 02-later` -> saved 02-later.png
- `explore 8` -> 2 taps, 1 opened a screen, dialog or menu, 0 with an error

## The app's native code
native frames: none (no window was asked for)

## Missing Android features hit
- android.database.MergeCursor.<init>
- android.database.MergeCursor.getCount()

## Exploring (taps on the app's screens)
- tap 'Attention' -> the screen changed
- tap 'reason of checking if there' -> opened MediaPickerActivity
- errors after taps: 0

## Smoothness
- idle layouts: 0 in 1 s (0 views measured)
- idle main thread: longest task 0 ms, 0 over 16 ms
- full relayout: 0.1 ms, 14 views measured
- one-view relayout: 0.06 ms, 8 views measured

## Speed on the bench (taps)
- tap response: median 196.7 ms, worst 196.7 ms over 2 taps
- frame rate after taps: 57.3 fps (8 of 180 frames dropped)

## Notes (system actions)
- vibrate 10
- vibrate 10
- vibrate 10

## Log (last 200 lines)
```
droid: start ru.tech.imageresizershrinker density 3.0 screen 1170x2289
droid-gms: Play services stand-in ready (location, push, sign-in, billing on Apple's services)
D/Current Process: ru.tech.imageresizershrinker
D/Current packageName: ru.tech.imageresizershrinker
D/Providers: OLD [0]: SUN - SUN (DSA key/parameter generation; DSA signing; SHA-1, MD5 digests; SecureRandom; X.509 certificates; PKCS12, JKS & DKS keystores; PKIX CertPathValidator; PKIX CertPathBuilder; LDAP, Collection CertStores, JavaPolicy Policy; JavaLoginConfig Configuration)
D/Providers: OLD [1]: SunRsaSign - Sun RSA signature provider
D/Providers: OLD [2]: SunEC - Sun Elliptic Curve provider
D/Providers: OLD [3]: SunJSSE - Sun JSSE provider(PKCS12, SunX509/PKIX key/trust factories, SSLv3/TLSv1/TLSv1.1/TLSv1.2/TLSv1.3/DTLSv1.0/DTLSv1.2)
D/Providers: OLD [4]: SunJCE - SunJCE Provider (implements RSA, DES, Triple DES, AES, Blowfish, ARCFOUR, RC2, PBE, Diffie-Hellman, HMAC, ChaCha20, DHKEM, and ML-KEM)
D/Providers: OLD [5]: SunJGSS - Sun (Kerberos v5, SPNEGO)
D/Providers: OLD [6]: SunSASL - Sun SASL provider(implements client mechanisms for: DIGEST-MD5, EXTERNAL, PLAIN, CRAM-MD5, NTLM; server mechanisms for: DIGEST-MD5, CRAM-MD5, NTLM)
D/Providers: OLD [7]: XMLDSig - XMLDSig (DOM XMLSignatureFactory; DOM KeyInfoFactory; C14N 1.0, C14N 1.1, Exclusive C14N, Base64, Enveloped, XPath, XPath2, XSLT TransformServices)
D/Providers: OLD [8]: SunPCSC - Sun PC/SC provider
D/Providers: OLD [9]: JdkLDAP - JdkLDAP Provider (implements LDAP CertStore)
D/Providers: OLD [10]: JdkSASL - JDK SASL provider(implements client and server mechanisms for GSSAPI)
D/Providers: OLD [11]: SunPKCS11 - Unconfigured and unusable PKCS11 provider
D/Providers: OLD [12]: BC - BouncyCastle Security Provider v1.79
D/Providers: OLD [13]: AndroidKeyStore - Android key store (lab runtime)
D/Providers: NEW [0]: SUN - SUN (DSA key/parameter generation; DSA signing; SHA-1, MD5 digests; SecureRandom; X.509 certificates; PKCS12, JKS & DKS keystores; PKIX CertPathValidator; PKIX CertPathBuilder; LDAP, Collection CertStores, JavaPolicy Policy; JavaLoginConfig Configuration)
D/Providers: NEW [1]: SunRsaSign - Sun RSA signature provider
D/Providers: NEW [2]: SunEC - Sun Elliptic Curve provider
D/Providers: NEW [3]: SunJSSE - Sun JSSE provider(PKCS12, SunX509/PKIX key/trust factories, SSLv3/TLSv1/TLSv1.1/TLSv1.2/TLSv1.3/DTLSv1.0/DTLSv1.2)
D/Providers: NEW [4]: SunJCE - SunJCE Provider (implements RSA, DES, Triple DES, AES, Blowfish, ARCFOUR, RC2, PBE, Diffie-Hellman, HMAC, ChaCha20, DHKEM, and ML-KEM)
D/Providers: NEW [5]: SunJGSS - Sun (Kerberos v5, SPNEGO)
D/Providers: NEW [6]: SunSASL - Sun SASL provider(implements client mechanisms for: DIGEST-MD5, EXTERNAL, PLAIN, CRAM-MD5, NTLM; server mechanisms for: DIGEST-MD5, CRAM-MD5, NTLM)
D/Providers: NEW [7]: XMLDSig - XMLDSig (DOM XMLSignatureFactory; DOM KeyInfoFactory; C14N 1.0, C14N 1.1, Exclusive C14N, Base64, Enveloped, XPath, XPath2, XSLT TransformServices)
D/Providers: NEW [8]: SunPCSC - Sun PC/SC provider
D/Providers: NEW [9]: JdkLDAP - JdkLDAP Provider (implements LDAP CertStore)
D/Providers: NEW [10]: JdkSASL - JDK SASL provider(implements client and server mechanisms for GSSAPI)
D/Providers: NEW [11]: SunPKCS11 - Unconfigured and unusable PKCS11 provider
D/Providers: NEW [12]: BC - BouncyCastle Security Provider v1.79
D/Providers: NEW [13]: AndroidKeyStore - Android key store (lab runtime)
D/Providers: NEW [14]: BC_WORKAROUND - BouncyCastle Security Provider v1.84
I/ColorResLoaderCreator: Table created, length: 10404
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at ox3.a(Unknown Source)
	at k52.invokeSuspend(Unknown Source)
	at k52.invoke(Unknown Source)
	at ng.emit(Unknown Source)
	at mnc.a(Unknown Source)
	at sga.a(Unknown Source)
	at iz4.a(Unknown Source)
	at bd.P(Unknown Source)
	at i3.invokeSuspend(Unknown Source)
	at pv0.resumeWith(Unknown Source)
	at gj3.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
D/adjustPerformance: Average
I/ColorResLoaderCreator: Table created, length: 10404
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at ox3.a(Unknown Source)
	at k52.invokeSuspend(Unknown Source)
	at k52.invoke(Unknown Source)
	at ng.emit(Unknown Source)
	at mnc.a(Unknown Source)
	at lnc.invokeSuspend(Unknown Source)
	at pv0.resumeWith(Unknown Source)
	at gj3.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

I/ColorResLoaderCreator: Table created, length: 10404
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at ox3.a(Unknown Source)
	at k52.invokeSuspend(Unknown Source)
	at k52.invoke(Unknown Source)
	at ng.emit(Unknown Source)
	at mnc.a(Unknown Source)
	at lnc.invokeSuspend(Unknown Source)
	at pv0.resumeWith(Unknown Source)
	at gj3.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

D/ProfileInstaller: Installing profile for ru.tech.imageresizershrinker
D/Navigator: Resize_And_Convert
D/Image Picker Start: EmbeddedMultiple
D/Image Picker Success: EmbeddedMultiple
D/ViewUtils: Could not find method makeOptionalFitsSystemWindows. Oh well...
I/ColorResLoaderCreator: Table created, length: 10404
E/ColorResLoaderCreator: Failed to create the ColorResourcesTableCreator.
android.system.ErrnoException: memfd_create failed: ENOSYS
	at android.system.Os.memfd_create(Os.java:128)
	at ox3.a(Unknown Source)
	at k52.invokeSuspend(Unknown Source)
	at k52.invoke(Unknown Source)
	at ng.emit(Unknown Source)
	at mnc.a(Unknown Source)
	at sga.a(Unknown Source)
	at iz4.a(Unknown Source)
	at bd.P(Unknown Source)
	at i3.invokeSuspend(Unknown Source)
	at pv0.resumeWith(Unknown Source)
	at gj3.run(Unknown Source)
	at java.base/java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1136)
	at java.base/java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:635)
	at java.base/java.lang.Thread.run(Thread.java:840)

droid-missing: android.database.MergeCursor.<init>
droid-missing: android.database.MergeCursor.getCount()
D/Logger_String: Album parsing took: 147ms
```
