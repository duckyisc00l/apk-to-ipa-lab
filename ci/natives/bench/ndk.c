/* NDK parts the bench answers simply: no sound card, no sensors. (Assets, bitmaps, loopers, input queues and
   activities are the iPhone shim's own files, compiled for Linux.) */
#include <stdint.h>
#include <stddef.h>
#include "../lx/shim/lx_shim.h"
#define V __attribute__((visibility("default")))
#define F(ret, name, ...) V ret lxs_##name(__VA_ARGS__)
F(unsigned, slCreateEngine, void *a, unsigned b, const void *c, unsigned d, const void *e, const void *f) { (void)a; (void)b; (void)c; (void)d; (void)e; (void)f; lx_log(4, "bench", "no sound here: OpenSL ES engine refused"); return 12; }
F(int, AAudio_createStreamBuilder, void **b) { if (b) *b = 0; lx_log(4, "bench", "no sound here: AAudio refused"); return -889; }
F(const char *, AAudio_convertResultToText, int r) { (void)r; return "AAUDIO_ERROR_UNAVAILABLE"; }
static const uint8_t guid[64][16];
#define ID(n, i) V const void *lxs_SL_IID_##n = guid[i];
ID(NULL, 0) ID(OBJECT, 1) ID(ENGINE, 2) ID(ENGINECAPABILITIES, 3) ID(OUTPUTMIX, 4) ID(PLAY, 5) ID(BUFFERQUEUE, 6) ID(ANDROIDSIMPLEBUFFERQUEUE, 7) ID(VOLUME, 8) ID(ANDROIDCONFIGURATION, 9)
ID(EFFECTSEND, 10) ID(ENVIRONMENTALREVERB, 11) ID(PRESETREVERB, 12) ID(RECORD, 13) ID(PLAYBACKRATE, 14) ID(PREFETCHSTATUS, 15) ID(SEEK, 16) ID(MUTESOLO, 17) ID(EQUALIZER, 18) ID(BASSBOOST, 19) ID(VIRTUALIZER, 20)
static char sm; static void *none[1];
F(void *, ASensorManager_getInstance, void) { return &sm; }
F(void *, ASensorManager_getInstanceForPackage, const char *p) { (void)p; return &sm; }
F(int, ASensorManager_getSensorList, void *m, void ***l) { (void)m; if (l) *l = none; return 0; }
F(void *, ASensorManager_getDefaultSensor, void *m, int t) { (void)m; (void)t; return NULL; }
F(void *, ASensorManager_createEventQueue, void *m, void *l, int i, void *cb, void *d) { (void)m; (void)l; (void)i; (void)cb; (void)d; return &sm; }
F(int, ASensorManager_destroyEventQueue, void *m, void *q) { (void)m; (void)q; return 0; }
F(int, ASensorEventQueue_enableSensor, void *q, const void *s) { (void)q; (void)s; return -22; }
F(int, ASensorEventQueue_disableSensor, void *q, const void *s) { (void)q; (void)s; return 0; }
F(int, ASensorEventQueue_setEventRate, void *q, const void *s, int r) { (void)q; (void)s; (void)r; return 0; }
F(int, ASensorEventQueue_hasEvents, void *q) { (void)q; return 0; }
F(long, ASensorEventQueue_getEvents, void *q, void *e, size_t n) { (void)q; (void)e; (void)n; return 0; }
F(const char *, ASensor_getName, const void *s) { (void)s; return ""; }
F(const char *, ASensor_getVendor, const void *s) { (void)s; return ""; }
F(int, ASensor_getType, const void *s) { (void)s; return 0; }
F(float, ASensor_getResolution, const void *s) { (void)s; return 0; }
F(int, ASensor_getMinDelay, const void *s) { (void)s; return 0; }
