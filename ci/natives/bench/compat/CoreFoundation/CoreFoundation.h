/* the app bundle's folder and "no answer" for the rest */
#pragma once
#include <stdint.h>
#include <stdlib.h>
#include <string.h>
#include <stdbool.h>
#include <stdio.h>
typedef const void *CFTypeRef, *CFURLRef, *CFBundleRef, *CFLocaleRef, *CFStringRef, *CFArrayRef; typedef unsigned char UInt8; typedef long CFIndex;
#define kCFLocaleLanguageCode ((CFStringRef)1)
#define kCFLocaleCountryCode ((CFStringRef)2)
#define kCFStringEncodingUTF8 0
#define kCFLocaleLanguageDirectionRightToLeft 2
static inline CFBundleRef CFBundleGetMainBundle(void) { return ""; }
static inline CFURLRef CFBundleCopyBundleURL(CFBundleRef b) { (void)b; return ""; }
static inline bool CFURLGetFileSystemRepresentation(CFURLRef u, bool r, UInt8 *b, CFIndex n) { (void)u; (void)r; const char *d = getenv("BENCH_BUNDLE"); snprintf((char *)b, (size_t)n, "%s", d ? d : "."); return true; }
static inline void CFRelease(CFTypeRef r) { (void)r; }
static inline CFLocaleRef CFLocaleCopyCurrent(void) { return ""; }
static inline CFStringRef CFLocaleGetValue(CFLocaleRef l, CFStringRef k) { (void)l; return k; }
static inline bool CFStringGetCString(CFStringRef s, char *b, CFIndex n, int e) { (void)e; snprintf(b, (size_t)n, "%s", s == kCFLocaleLanguageCode ? "en" : "US"); return true; }
static inline CFArrayRef CFLocaleCopyPreferredLanguages(void) { return NULL; }
static inline CFIndex CFArrayGetCount(CFArrayRef a) { (void)a; return 0; }
static inline const void *CFArrayGetValueAtIndex(CFArrayRef a, CFIndex i) { (void)a; (void)i; return NULL; }
static inline int CFLocaleGetLanguageCharacterDirection(CFStringRef s) { (void)s; return 1; }
