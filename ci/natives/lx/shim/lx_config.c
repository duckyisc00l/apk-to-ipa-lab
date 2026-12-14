// lx shim: AConfiguration (android/configuration.h), which native engines (SDL, cocos2d-x, raylib, Unity's native
// side) read for language, screen size, density and orientation. Filled from the iPhone's own settings: the
// preferred language and region, the main screen's size in points and its scale (160 dpi per point of scale).
#include "lx_shim.h"
#include <CoreFoundation/CoreFoundation.h>
#include <objc/message.h>
#include <objc/runtime.h>
#include <stdlib.h>
#include <string.h>

struct cfg {
  int mcc, mnc; char lang[2], country[2];
  int orientation, touchscreen, density, keyboard, navigation, keysHidden, navHidden, sdkVersion, screenSize, screenLong,
      screenRound, uiModeType, uiModeNight, screenWidthDp, screenHeightDp, smallestScreenWidthDp, layoutDirection, gender;
};
typedef struct { double x, y, w, h; } rect;
static void fill(struct cfg *c) {
  memset(c, 0, sizeof *c);
  c->sdkVersion = 34; c->touchscreen = 3; c->keyboard = 1; c->navigation = 1; c->keysHidden = 2; c->navHidden = 2;   // finger, no keys
  c->uiModeType = 1; c->screenRound = 1; c->layoutDirection = 1;                                                        // normal, not round, LTR
  CFLocaleRef loc = CFLocaleCopyCurrent();
  CFStringRef l = CFLocaleGetValue(loc, kCFLocaleLanguageCode), r = CFLocaleGetValue(loc, kCFLocaleCountryCode);
  char b[16];
  if (l && CFStringGetCString(l, b, sizeof b, kCFStringEncodingUTF8) && strlen(b) >= 2) memcpy(c->lang, b, 2);
  if (r && CFStringGetCString(r, b, sizeof b, kCFStringEncodingUTF8) && strlen(b) >= 2) memcpy(c->country, b, 2);
  CFArrayRef langs = CFLocaleCopyPreferredLanguages();     // right-to-left scripts
  if (langs && CFArrayGetCount(langs)) {
    CFStringRef first = CFArrayGetValueAtIndex(langs, 0);
    if (CFLocaleGetLanguageCharacterDirection(first) == kCFLocaleLanguageDirectionRightToLeft) c->layoutDirection = 2;
  }
  if (langs) CFRelease(langs);
  CFRelease(loc);
  Class UIScreen = objc_getClass("UIScreen");
  double w = 390, h = 844, scale = 3;
  if (UIScreen) {
    id s = ((id (*)(Class, SEL))objc_msgSend)(UIScreen, sel_registerName("mainScreen"));
#if defined(__arm64__)
    rect bnd = ((rect (*)(id, SEL))objc_msgSend)(s, sel_registerName("bounds"));
#else
    rect bnd = ((rect (*)(id, SEL))objc_msgSend_stret)(s, sel_registerName("bounds"));
#endif
    if (bnd.w > 0) { w = bnd.w; h = bnd.h; }
    scale = ((double (*)(id, SEL))objc_msgSend)(s, sel_registerName("scale"));
    id tc = ((id (*)(id, SEL))objc_msgSend)(s, sel_registerName("traitCollection"));
    if (tc && ((long (*)(id, SEL))objc_msgSend)(tc, sel_registerName("userInterfaceStyle")) == 2) c->uiModeNight = 2;   // dark
    else c->uiModeNight = 1;
  }
  c->density = (int)(scale * 160 + .5);
  c->orientation = w > h ? 2 : 1;
  c->screenWidthDp = (int)w; c->screenHeightDp = (int)h; c->smallestScreenWidthDp = (int)(w < h ? w : h);
  int sw = c->smallestScreenWidthDp;
  c->screenSize = sw >= 720 ? 4 : sw >= 600 ? 3 : sw >= 320 ? 2 : 1;   // xlarge / large / normal / small
  c->screenLong = (w > h ? w / h : h / w) > 1.7 ? 2 : 1;
}

LXS(struct cfg *, AConfiguration_new, void) { struct cfg *c = calloc(1, sizeof *c); return c; }
LXS(void, AConfiguration_delete, struct cfg *c) { free(c); }
LXS(void, AConfiguration_fromAssetManager, struct cfg *c, void *am) { (void)am; fill(c); }
LXS(void, AConfiguration_copy, struct cfg *d, struct cfg *s) { *d = *s; }
LXS(void, AConfiguration_getLanguage, struct cfg *c, char *out) { memcpy(out, c->lang, 2); }
LXS(void, AConfiguration_setLanguage, struct cfg *c, const char *v) { if (v) memcpy(c->lang, v, 2); else memset(c->lang, 0, 2); }
LXS(void, AConfiguration_getCountry, struct cfg *c, char *out) { memcpy(out, c->country, 2); }
LXS(void, AConfiguration_setCountry, struct cfg *c, const char *v) { if (v) memcpy(c->country, v, 2); else memset(c->country, 0, 2); }
// one getter and one setter per field, written out so mknames.sh finds each name
LXS(int, AConfiguration_getMcc, struct cfg *c) { return c->mcc; }
LXS(void, AConfiguration_setMcc, struct cfg *c, int v) { c->mcc = v; }
LXS(int, AConfiguration_getMnc, struct cfg *c) { return c->mnc; }
LXS(void, AConfiguration_setMnc, struct cfg *c, int v) { c->mnc = v; }
LXS(int, AConfiguration_getOrientation, struct cfg *c) { return c->orientation; }
LXS(void, AConfiguration_setOrientation, struct cfg *c, int v) { c->orientation = v; }
LXS(int, AConfiguration_getTouchscreen, struct cfg *c) { return c->touchscreen; }
LXS(void, AConfiguration_setTouchscreen, struct cfg *c, int v) { c->touchscreen = v; }
LXS(int, AConfiguration_getDensity, struct cfg *c) { return c->density; }
LXS(void, AConfiguration_setDensity, struct cfg *c, int v) { c->density = v; }
LXS(int, AConfiguration_getKeyboard, struct cfg *c) { return c->keyboard; }
LXS(void, AConfiguration_setKeyboard, struct cfg *c, int v) { c->keyboard = v; }
LXS(int, AConfiguration_getNavigation, struct cfg *c) { return c->navigation; }
LXS(void, AConfiguration_setNavigation, struct cfg *c, int v) { c->navigation = v; }
LXS(int, AConfiguration_getKeysHidden, struct cfg *c) { return c->keysHidden; }
LXS(void, AConfiguration_setKeysHidden, struct cfg *c, int v) { c->keysHidden = v; }
LXS(int, AConfiguration_getNavHidden, struct cfg *c) { return c->navHidden; }
LXS(void, AConfiguration_setNavHidden, struct cfg *c, int v) { c->navHidden = v; }
LXS(int, AConfiguration_getSdkVersion, struct cfg *c) { return c->sdkVersion; }
LXS(void, AConfiguration_setSdkVersion, struct cfg *c, int v) { c->sdkVersion = v; }
LXS(int, AConfiguration_getScreenSize, struct cfg *c) { return c->screenSize; }
LXS(void, AConfiguration_setScreenSize, struct cfg *c, int v) { c->screenSize = v; }
LXS(int, AConfiguration_getScreenLong, struct cfg *c) { return c->screenLong; }
LXS(void, AConfiguration_setScreenLong, struct cfg *c, int v) { c->screenLong = v; }
LXS(int, AConfiguration_getScreenRound, struct cfg *c) { return c->screenRound; }
LXS(void, AConfiguration_setScreenRound, struct cfg *c, int v) { c->screenRound = v; }
LXS(int, AConfiguration_getUiModeType, struct cfg *c) { return c->uiModeType; }
LXS(void, AConfiguration_setUiModeType, struct cfg *c, int v) { c->uiModeType = v; }
LXS(int, AConfiguration_getUiModeNight, struct cfg *c) { return c->uiModeNight; }
LXS(void, AConfiguration_setUiModeNight, struct cfg *c, int v) { c->uiModeNight = v; }
LXS(int, AConfiguration_getScreenWidthDp, struct cfg *c) { return c->screenWidthDp; }
LXS(void, AConfiguration_setScreenWidthDp, struct cfg *c, int v) { c->screenWidthDp = v; }
LXS(int, AConfiguration_getScreenHeightDp, struct cfg *c) { return c->screenHeightDp; }
LXS(void, AConfiguration_setScreenHeightDp, struct cfg *c, int v) { c->screenHeightDp = v; }
LXS(int, AConfiguration_getSmallestScreenWidthDp, struct cfg *c) { return c->smallestScreenWidthDp; }
LXS(void, AConfiguration_setSmallestScreenWidthDp, struct cfg *c, int v) { c->smallestScreenWidthDp = v; }
LXS(int, AConfiguration_getLayoutDirection, struct cfg *c) { return c->layoutDirection; }
LXS(void, AConfiguration_setLayoutDirection, struct cfg *c, int v) { c->layoutDirection = v; }
LXS(int, AConfiguration_getGrammaticalGender, struct cfg *c) { return c->gender; }
LXS(void, AConfiguration_setGrammaticalGender, struct cfg *c, int v) { c->gender = v; }
LXS(int, AConfiguration_diff, struct cfg *a, struct cfg *b) {
  int d = 0;
  if (a->mcc != b->mcc) d |= 1; if (a->mnc != b->mnc) d |= 2;
  if (memcmp(a->lang, b->lang, 2) || memcmp(a->country, b->country, 2)) d |= 4;
  if (a->touchscreen != b->touchscreen) d |= 8; if (a->keyboard != b->keyboard) d |= 0x10; if (a->keysHidden != b->keysHidden) d |= 0x20;
  if (a->navigation != b->navigation) d |= 0x40; if (a->orientation != b->orientation) d |= 0x80; if (a->density != b->density) d |= 0x100;
  if (a->screenSize != b->screenSize || a->screenLong != b->screenLong) d |= 0x200; if (a->uiModeType != b->uiModeType || a->uiModeNight != b->uiModeNight) d |= 0x1000;
  if (a->smallestScreenWidthDp != b->smallestScreenWidthDp) d |= 0x2000; if (a->layoutDirection != b->layoutDirection) d |= 0x4000;
  if (a->screenRound != b->screenRound) d |= 0x8000;
  return d;
}
LXS(int, AConfiguration_match, struct cfg *base, struct cfg *req) {   // 1 when every set field of req fits base
#define M(f) if (req->f && req->f != base->f) return 0;
  M(mcc) M(mnc) M(orientation) M(touchscreen) M(keyboard) M(navigation) M(uiModeType) M(uiModeNight)
  if (req->lang[0] && memcmp(req->lang, base->lang, 2)) return 0;
  if (req->sdkVersion && req->sdkVersion > base->sdkVersion) return 0;
  if (req->smallestScreenWidthDp && req->smallestScreenWidthDp > base->smallestScreenWidthDp) return 0;
  return 1;
#undef M
}
LXS(int, AConfiguration_isBetterThan, struct cfg *base, struct cfg *test, struct cfg *req) {
  (void)req; int a = 0, b = 0;   // more specific (more fields set) wins
  for (size_t i = 0; i < sizeof *base / sizeof(int); i++) { a += ((int *)base)[i] != 0; b += ((int *)test)[i] != 0; }
  return a > b;
}
