/* NDK parts the bench answers simply: no sensors. (Assets, bitmaps, loopers, input queues, activities and sound are the
   iPhone shim's own files, compiled for Linux.) */
#include <stdint.h>
#include <stddef.h>
#include "../lx/shim/lx_shim.h"
#define V __attribute__((visibility("default")))
#define F(ret, name, ...) V ret lxs_##name(__VA_ARGS__)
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
