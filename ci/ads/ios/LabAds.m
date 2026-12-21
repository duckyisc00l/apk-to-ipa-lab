// Google's iPhone ads kit (GoogleMobileAds, UserMessagingPlatform) for converted Android apps.
// The runtime's lab.droid.ios.IosAds calls these JNI functions; everything that comes back (loaded, failed, shown,
// reward, paid...) goes to IosAds.ev(id, what, text, a, b) on the main thread. Event numbers: see lab.droid.gms.AdsHost.
// Built by ci/ads/ios.sh for each slice (iPhone, Simulator) next to Google's own static libraries.
#import <UIKit/UIKit.h>
#import <GoogleMobileAds/GoogleMobileAds.h>
#import <UserMessagingPlatform/UserMessagingPlatform.h>
#import <AppTrackingTransparency/AppTrackingTransparency.h>
#include <jni.h>

static JavaVM *gVM; static jclass gCls; static jmethodID gEv;

static void ev(int ident, int what, NSString *s, double a, double b) {
  if (!gVM || !gEv) return;
  JNIEnv *env = NULL; BOOL attached = NO;
  if ((*gVM)->GetEnv(gVM, (void **)&env, JNI_VERSION_1_6) != JNI_OK) {
    if ((*gVM)->AttachCurrentThread(gVM, (void **)&env, NULL) != JNI_OK) return;
    attached = YES;
  }
  jstring js = s ? (*env)->NewStringUTF(env, s.UTF8String) : NULL;
  (*env)->CallStaticVoidMethod(env, gCls, gEv, (jint)ident, (jint)what, js, (jdouble)a, (jdouble)b);
  if ((*env)->ExceptionCheck(env)) { (*env)->ExceptionDescribe(env); (*env)->ExceptionClear(env); }
  if (js) (*env)->DeleteLocalRef(env, js);
  if (attached && ![NSThread isMainThread]) (*gVM)->DetachCurrentThread(gVM);
}
static void onMain(dispatch_block_t b) { if ([NSThread isMainThread]) b(); else dispatch_async(dispatch_get_main_queue(), b); }
static NSString *str(JNIEnv *env, jstring s) {
  if (!s) return nil;
  const char *c = (*env)->GetStringUTFChars(env, s, NULL);
  NSString *r = c ? [NSString stringWithUTF8String:c] : nil;
  if (c) (*env)->ReleaseStringUTFChars(env, s, c);
  return r;
}
static UIViewController *top(void) {
  UIWindow *w = nil;
  for (UIScene *sc in UIApplication.sharedApplication.connectedScenes)
    if ([sc isKindOfClass:UIWindowScene.class]) for (UIWindow *x in ((UIWindowScene *)sc).windows) if (x.isKeyWindow) w = x;
#pragma clang diagnostic push
#pragma clang diagnostic ignored "-Wdeprecated-declarations"
  if (!w) w = UIApplication.sharedApplication.keyWindow;
  if (!w) w = UIApplication.sharedApplication.windows.firstObject;
#pragma clang diagnostic pop
  UIViewController *vc = w.rootViewController;
  while (vc.presentedViewController && !vc.presentedViewController.isBeingDismissed) vc = vc.presentedViewController;
  return vc;
}
static NSString *errText(NSError *e) { return [NSString stringWithFormat:@"%@ (%@ %ld)", e.localizedDescription ?: @"", e.domain ?: @"", (long)e.code]; }

// ---- one object per ad: banner or full-screen ----
@interface LabAd : NSObject <GADBannerViewDelegate, GADFullScreenContentDelegate>
@property(nonatomic) int ident; @property(nonatomic) int kind;
@property(nonatomic, strong) GADBannerView *banner; @property(nonatomic, strong) id full;
@end
@implementation LabAd
- (void)bannerViewDidReceiveAd:(GADBannerView *)v { CGSize z = CGSizeFromGADAdSize(v.adSize); ev(self.ident, 10, v.responseInfo.responseIdentifier, z.width, z.height); }
- (void)bannerView:(GADBannerView *)v didFailToReceiveAdWithError:(NSError *)e { ev(self.ident, 11, errText(e), e.code, 0); }
- (void)bannerViewDidRecordImpression:(GADBannerView *)v { ev(self.ident, 12, nil, 0, 0); }
- (void)bannerViewDidRecordClick:(GADBannerView *)v { ev(self.ident, 13, nil, 0, 0); }
- (void)bannerViewWillPresentScreen:(GADBannerView *)v { ev(self.ident, 14, nil, 0, 0); }
- (void)bannerViewDidDismissScreen:(GADBannerView *)v { ev(self.ident, 15, nil, 0, 0); }
- (void)bannerView:(GADBannerView *)v didRecordPaidEventWithAdValue:(GADAdValue *)value { [self paid:value]; }
- (void)adDidRecordImpression:(id<GADFullScreenPresentingAd>)ad { ev(self.ident, 12, nil, 0, 0); }
- (void)adDidRecordClick:(id<GADFullScreenPresentingAd>)ad { ev(self.ident, 13, nil, 0, 0); }
- (void)adWillPresentFullScreenContent:(id<GADFullScreenPresentingAd>)ad { ev(self.ident, 14, nil, 0, 0); }
- (void)adDidDismissFullScreenContent:(id<GADFullScreenPresentingAd>)ad { ev(self.ident, 15, nil, 0, 0); }
- (void)ad:(id<GADFullScreenPresentingAd>)ad didFailToPresentFullScreenContentWithError:(NSError *)e { ev(self.ident, 16, errText(e), e.code, 0); }
- (void)ad:(id<GADFullScreenPresentingAd>)ad didRecordPaidEventWithAdValue:(GADAdValue *)value { [self paid:value]; }
- (void)paid:(GADAdValue *)v {
  double micros = [[v.value decimalNumberByMultiplyingByPowerOf10:6] doubleValue];
  ev(self.ident, 18, v.currencyCode, micros, (double)v.precision);
}
@end

static NSMutableDictionary<NSNumber *, LabAd *> *gAds;
static GADRequest *gRequest(void) { return [GADRequest request]; }

// ---- JNI ----
#define J(name) Java_lab_droid_ios_IosAds_##name

// start(testDevices "a,b", childTag -1/0/1, underAgeTag -1/0/1, maxRating "G"/"PG"/"T"/"MA"/"", consent 0 none / 1 ask Google's
// consent form if the app's AdMob account has one, att 0/1 ask App Tracking Transparency first): the init result comes as
// event 1 (text = adapter names) on id 0
JNIEXPORT void JNICALL J(start0)(JNIEnv *env, jclass cls, jstring devices, jint child, jint underAge, jstring rating, jint consent, jint att) {
  if (!gVM) { (*env)->GetJavaVM(env, &gVM); gCls = (*env)->NewGlobalRef(env, cls); gEv = (*env)->GetStaticMethodID(env, cls, "ev", "(IILjava/lang/String;DD)V"); }
  NSString *dev = str(env, devices), *rat = str(env, rating);
  onMain(^{
    if (!gAds) gAds = [NSMutableDictionary dictionary];
    GADRequestConfiguration *rc = GADMobileAds.sharedInstance.requestConfiguration;
    if (dev.length) {
      NSMutableArray *ids = [NSMutableArray array];
      for (NSString *d in [dev componentsSeparatedByString:@","]) if (d.length) [ids addObject:d];
#if TARGET_OS_SIMULATOR
      [ids addObject:@"Simulator"];
#endif
      rc.testDeviceIdentifiers = ids;
    }
    if (child == 1) rc.ageRestrictedTreatment = GADAgeRestrictedTreatmentChild;
    else if (underAge == 1) rc.ageRestrictedTreatment = GADAgeRestrictedTreatmentTeen;
    if ([rat isEqualToString:@"G"]) rc.maxAdContentRating = GADMaxAdContentRatingGeneral;
    else if ([rat isEqualToString:@"PG"]) rc.maxAdContentRating = GADMaxAdContentRatingParentalGuidance;
    else if ([rat isEqualToString:@"T"]) rc.maxAdContentRating = GADMaxAdContentRatingTeen;
    else if ([rat isEqualToString:@"MA"]) rc.maxAdContentRating = GADMaxAdContentRatingMatureAudience;
    void (^go)(void) = ^{
      [GADMobileAds.sharedInstance startWithCompletionHandler:^(GADInitializationStatus *st) {
        ev(0, 1, [st.adapterStatusesByClassName.allKeys componentsJoinedByString:@","], 0, 0);
      }];
    };
    void (^tracking)(void) = ^{
      if (att && ATTrackingManager.trackingAuthorizationStatus == ATTrackingManagerAuthorizationStatusNotDetermined) {
        [ATTrackingManager requestTrackingAuthorizationWithCompletionHandler:^(ATTrackingManagerAuthorizationStatus s) { onMain(go); }];
      } else go();
    };
    if (!consent) { tracking(); return; }
    // Google's consent message (GDPR and US states), when the developer set one up in their AdMob account
    UMPRequestParameters *p = [[UMPRequestParameters alloc] init];
    if (underAge == 1) p.tagForUnderAgeOfConsent = YES;
    [UMPConsentInformation.sharedInstance requestConsentInfoUpdateWithParameters:p completionHandler:^(NSError *e) {
      if (e) { ev(0, 2, errText(e), e.code, 0); tracking(); return; }
      [UMPConsentForm loadAndPresentIfRequiredFromViewController:top() completionHandler:^(NSError *fe) {
        if (fe) ev(0, 2, errText(fe), fe.code, 0);
        if (UMPConsentInformation.sharedInstance.canRequestAds) tracking();
        else ev(0, 3, @"no consent to show ads", 0, 0);
      }];
    }];
  });
}

// a banner inside the Android view's own UIView (host): kind 0 fixed w x h points, 1 anchored adaptive (w), 2 inline
// adaptive (w, max h), 3 fluid
JNIEXPORT void JNICALL J(banner0)(JNIEnv *env, jclass cls, jint ident, jlong host, jstring unit, jint kind, jdouble w, jdouble h) {
  NSString *u = str(env, unit);
  UIView *hv = (__bridge UIView *)(void *)(intptr_t)host;
  onMain(^{
    LabAd *a = gAds[@(ident)];
    GADAdSize sz;
    switch (kind) {
      case 1: sz = GADCurrentOrientationAnchoredAdaptiveBannerAdSizeWithWidth(w); break;
      case 2: sz = h > 0 ? GADInlineAdaptiveBannerAdSizeWithWidthAndMaxHeight(w, h) : GADCurrentOrientationInlineAdaptiveBannerAdSizeWithWidth(w); break;
      case 3: sz = GADAdSizeFluid; break;
      default: sz = GADAdSizeFromCGSize(CGSizeMake(w, h));
    }
    if (!a) {
      a = [LabAd new]; a.ident = ident; a.kind = -1; gAds[@(ident)] = a;
      a.banner = [[GADBannerView alloc] initWithAdSize:sz];
      a.banner.delegate = a;
    } else a.banner.adSize = sz;
    a.banner.adUnitID = u;
    a.banner.rootViewController = top();
    if (a.banner.superview != hv) {
      [a.banner removeFromSuperview];
      [hv addSubview:a.banner];
    }
    hv.clipsToBounds = NO;
    CGSize z = CGSizeFromGADAdSize(sz);
    if (kind == 3) z = hv.bounds.size;
    a.banner.frame = CGRectMake((hv.bounds.size.width - z.width) / 2, 0, z.width, z.height);
    a.banner.autoresizingMask = UIViewAutoresizingFlexibleLeftMargin | UIViewAutoresizingFlexibleRightMargin;
    [a.banner loadRequest:gRequest()];
  });
}
// the Android view moved or changed size: keep the banner centred at the top
JNIEXPORT void JNICALL J(place0)(JNIEnv *env, jclass cls, jint ident) {
  onMain(^{
    LabAd *a = gAds[@(ident)]; UIView *hv = a.banner.superview; if (!hv) return;
    CGRect f = a.banner.frame; f.origin.x = (hv.bounds.size.width - f.size.width) / 2; f.origin.y = 0; a.banner.frame = f;
  });
}

// full-screen ads: kind 0 interstitial, 1 rewarded, 2 rewarded interstitial, 3 app open
JNIEXPORT void JNICALL J(load0)(JNIEnv *env, jclass cls, jint ident, jint kind, jstring unit) {
  NSString *u = str(env, unit);
  onMain(^{
    LabAd *a = [LabAd new]; a.ident = ident; a.kind = kind; gAds[@(ident)] = a;
    void (^done)(id, NSError *) = ^(id ad, NSError *e) {
      if (!ad || e) { [gAds removeObjectForKey:@(ident)]; ev(ident, 11, e ? errText(e) : @"no ad", e ? e.code : 1, 0); return; }
      a.full = ad; [ad setFullScreenContentDelegate:a];
      NSString *rtype = nil; double ramount = 0;
      if ([ad respondsToSelector:@selector(adReward)]) { GADAdReward *r = [ad adReward]; rtype = r.type; ramount = r.amount.doubleValue; }
      ev(ident, 10, rtype, ramount, 0);
    };
    if (kind == 1) [GADRewardedAd loadWithAdUnitID:u request:gRequest() completionHandler:^(GADRewardedAd *ad, NSError *e) { done(ad, e); }];
    else if (kind == 2) [GADRewardedInterstitialAd loadWithAdUnitID:u request:gRequest() completionHandler:^(GADRewardedInterstitialAd *ad, NSError *e) { done(ad, e); }];
    else if (kind == 3) [GADAppOpenAd loadWithAdUnitID:u request:gRequest() completionHandler:^(GADAppOpenAd *ad, NSError *e) { done(ad, e); }];
    else [GADInterstitialAd loadWithAdUnitID:u request:gRequest() completionHandler:^(GADInterstitialAd *ad, NSError *e) { done(ad, e); }];
  });
}
JNIEXPORT void JNICALL J(show0)(JNIEnv *env, jclass cls, jint ident) {
  onMain(^{
    LabAd *a = gAds[@(ident)];
    if (!a.full) { ev(ident, 16, @"the ad isn't loaded", 0, 0); return; }
    UIViewController *vc = top();
    NSError *e = nil;
    if ([a.full respondsToSelector:@selector(canPresentFromRootViewController:error:)] && ![a.full canPresentFromRootViewController:vc error:&e]) {
      ev(ident, 16, e ? errText(e) : @"can't show", e ? e.code : 0, 0); return;
    }
    if (a.kind == 1 || a.kind == 2) {
      id ad = a.full; int ident2 = ident;
      [ad presentFromRootViewController:vc userDidEarnRewardHandler:^{
        GADAdReward *r = [ad adReward]; ev(ident2, 17, r.type, r.amount.doubleValue, 0);
      }];
    } else [a.full presentFromRootViewController:vc];
  });
}
JNIEXPORT void JNICALL J(free0)(JNIEnv *env, jclass cls, jint ident) {
  onMain(^{
    LabAd *a = gAds[@(ident)]; if (!a) return;
    a.banner.delegate = nil; [a.banner removeFromSuperview]; a.banner = nil;
    if (a.full) [a.full setFullScreenContentDelegate:nil];
    [gAds removeObjectForKey:@(ident)];
  });
}
JNIEXPORT void JNICALL J(volume0)(JNIEnv *env, jclass cls, jfloat v, jint muted) {
  onMain(^{ if (v >= 0) GADMobileAds.sharedInstance.applicationVolume = v; if (muted >= 0) GADMobileAds.sharedInstance.applicationMuted = muted != 0; });
}
JNIEXPORT void JNICALL J(inspector0)(JNIEnv *env, jclass cls) {
  onMain(^{ [GADMobileAds.sharedInstance presentAdInspectorFromViewController:top() completionHandler:^(NSError *e) { ev(0, 4, e ? errText(e) : nil, 0, 0); }]; });
}

// ---- the app's own consent calls (com.google.android.ump): op 0 update (event 30/31), 1 load and show if required
// (event 32), 2 privacy options form (event 32), 3 reset, 4 load a form (event 33/34), 5 show the loaded form (event 32)
static UMPConsentForm *gForm;
JNIEXPORT void JNICALL J(consent0)(JNIEnv *env, jclass cls, jint ident, jint op, jint underAge, jint geography, jstring devices) {
  NSString *dev = str(env, devices);
  if (!gVM) { (*env)->GetJavaVM(env, &gVM); gCls = (*env)->NewGlobalRef(env, cls); gEv = (*env)->GetStaticMethodID(env, cls, "ev", "(IILjava/lang/String;DD)V"); }
  onMain(^{
    void (^dismissed)(NSError *) = ^(NSError *e) { ev(ident, 32, e ? errText(e) : nil, e ? e.code : 0, 0); };
    switch (op) {
      case 0: {
        UMPRequestParameters *p = [[UMPRequestParameters alloc] init];
        p.tagForUnderAgeOfConsent = underAge == 1;
        if (geography > 0 || dev.length) {
          UMPDebugSettings *d = [[UMPDebugSettings alloc] init];
          if (geography > 0) d.geography = (UMPDebugGeography)geography;
          if (dev.length) d.testDeviceIdentifiers = [dev componentsSeparatedByString:@","];
          p.debugSettings = d;
        }
        [UMPConsentInformation.sharedInstance requestConsentInfoUpdateWithParameters:p completionHandler:^(NSError *e) {
          if (e) ev(ident, 31, errText(e), e.code, 0); else ev(ident, 30, nil, 0, 0);
        }];
        break;
      }
      case 1: { [UMPConsentForm loadAndPresentIfRequiredFromViewController:top() completionHandler:dismissed]; break; }
      case 2: { [UMPConsentForm presentPrivacyOptionsFormFromViewController:top() completionHandler:dismissed]; break; }
      case 3: { [UMPConsentInformation.sharedInstance reset]; break; }
      case 4: {
        [UMPConsentForm loadWithCompletionHandler:^(UMPConsentForm *f, NSError *e) {
          if (e || !f) ev(ident, 34, e ? errText(e) : @"no form", e ? e.code : 0, 0); else { gForm = f; ev(ident, 33, nil, 0, 0); }
        }];
        break;
      }
      case 5: { if (gForm) { UMPConsentForm *f = gForm; gForm = nil; [f presentFromViewController:top() completionHandler:dismissed]; } else dismissed(nil); break; }
    }
  });
}
// consent state: what 0 consentStatus (UMP: 0 unknown, 1 required, 2 not required, 3 obtained), 1 canRequestAds,
// 2 privacy options (0 unknown, 1 required, 2 not required), 3 form available
JNIEXPORT jint JNICALL J(state0)(JNIEnv *env, jclass cls, jint what) {
  __block jint r = 0;
  void (^q)(void) = ^{
    UMPConsentInformation *c = UMPConsentInformation.sharedInstance;
    switch (what) {
      case 0: r = (jint)c.consentStatus; break;
      case 1: r = c.canRequestAds ? 1 : 0; break;
      case 2: r = (jint)c.privacyOptionsRequirementStatus; break;
      case 3: r = c.formStatus == UMPFormStatusAvailable ? 1 : 0; break;
    }
  };
  if ([NSThread isMainThread]) q(); else dispatch_sync(dispatch_get_main_queue(), q);
  return r;
}
