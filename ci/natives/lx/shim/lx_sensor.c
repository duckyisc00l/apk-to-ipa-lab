// lx shim: ASensorManager (android/sensor.h) on Apple's CoreMotion: accelerometer, gyroscope, magnetometer, gravity,
// linear acceleration and rotation vector, delivered through an ALooper like Android does. CoreMotion is opened at
// run time, so apps that never ask for sensors don't link it. Units follow Android: m/s^2 (iOS reports g, with the
// opposite sign), rad/s and microtesla.
#include "lx_shim.h"
#include <dispatch/dispatch.h>
#include <dlfcn.h>
#include <fcntl.h>
#include <objc/message.h>
#include <objc/runtime.h>
#include <pthread.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <unistd.h>

typedef struct objc_object *id_;
#define SEL_(s) sel_registerName(s)
#define MSG(R, ...) ((R (*)(__VA_ARGS__))objc_msgSend)
typedef struct { double x, y, z; } v3;
typedef struct { double x, y, z, w; } q4;
enum { ACC = 1, MAG = 2, GYRO = 4, GRAV = 9, LIN = 10, ROT = 11, GAMEROT = 15 };
struct sensor { int type; const char *name, *str; float res, range; int min_delay_us; };
static const struct sensor sensors[] = {
  { ACC, "Accelerometer", "android.sensor.accelerometer", 0.001f, 78.4f, 10000 },
  { GYRO, "Gyroscope", "android.sensor.gyroscope", 0.0001f, 34.9f, 10000 },
  { MAG, "Magnetometer", "android.sensor.magnetic_field", 0.1f, 2000.f, 10000 },
  { GRAV, "Gravity", "android.sensor.gravity", 0.001f, 19.6f, 10000 },
  { LIN, "Linear Acceleration", "android.sensor.linear_acceleration", 0.001f, 78.4f, 10000 },
  { ROT, "Rotation Vector", "android.sensor.rotation_vector", 0.00001f, 1.f, 10000 },
  { GAMEROT, "Game Rotation Vector", "android.sensor.game_rotation_vector", 0.00001f, 1.f, 10000 },
};
#define NS (int)(sizeof sensors / sizeof *sensors)
static const struct sensor *list[NS];
static int mgr_token;

struct event { int32_t version, sensor, type, reserved0; int64_t timestamp; float data[16]; uint64_t flags; int32_t reserved1[2]; };
_Static_assert(sizeof(struct event) == 104, "ASensorEvent is 104 bytes");
#define RING 256
struct queue {
  int rfd, wfd; void *looper; pthread_mutex_t mu; struct event ring[RING]; int head, count;
  int rate_us[NS]; int on[NS]; dispatch_source_t timer; id_ mm; int64_t last_us;
};
static id_ motion;   // one CMMotionManager for the app, as Apple advises
static pthread_mutex_t motion_mu = PTHREAD_MUTEX_INITIALIZER;
static id_ get_motion(void) {
  pthread_mutex_lock(&motion_mu);
  if (!motion) {
    dlopen("/System/Library/Frameworks/CoreMotion.framework/CoreMotion", RTLD_LAZY);
    void *cls = objc_getClass("CMMotionManager");
    if (cls) motion = MSG(id_, void *, SEL)(cls, SEL_("new"));
  }
  pthread_mutex_unlock(&motion_mu);
  return motion;
}
static int idx(const struct sensor *s) { return (int)(s - sensors); }

LXS(void *, ASensorManager_getInstance, void) { return &mgr_token; }
LXS(void *, ASensorManager_getInstanceForPackage, const char *p) { (void)p; return &mgr_token; }
LXS(int, ASensorManager_getSensorList, void *m, const struct sensor *const **out) {
  (void)m; for (int i = 0; i < NS; i++) list[i] = &sensors[i]; *out = list; return NS;
}
LXS(const struct sensor *, ASensorManager_getDefaultSensor, void *m, int type) {
  (void)m; for (int i = 0; i < NS; i++) if (sensors[i].type == type) return &sensors[i]; return NULL;
}
LXS(const struct sensor *, ASensorManager_getDefaultSensorEx, void *m, int type, int wake) { (void)wake; return lxs_ASensorManager_getDefaultSensor(m, type); }
LXS(const char *, ASensor_getName, const struct sensor *s) { return s->name; }
LXS(const char *, ASensor_getVendor, const struct sensor *s) { (void)s; return "Apple"; }
LXS(const char *, ASensor_getStringType, const struct sensor *s) { return s->str; }
LXS(int, ASensor_getType, const struct sensor *s) { return s->type; }
LXS(float, ASensor_getResolution, const struct sensor *s) { return s->res; }
LXS(int, ASensor_getMinDelay, const struct sensor *s) { return s->min_delay_us; }
LXS(int, ASensor_getFifoMaxEventCount, const struct sensor *s) { (void)s; return 0; }
LXS(int, ASensor_getFifoReservedEventCount, const struct sensor *s) { (void)s; return 0; }
LXS(int, ASensor_getReportingMode, const struct sensor *s) { (void)s; return 0; }   // continuous
LXS(int, ASensor_isWakeUpSensor, const struct sensor *s) { (void)s; return 0; }
LXS(int, ASensor_getHandle, const struct sensor *s) { return idx(s) + 1; }

int lxs_ALooper_addFd(void *l, int fd, int ident, int events, int (*cb)(int, int, void *), void *data);
int lxs_ALooper_removeFd(void *l, int fd);
LXS(struct queue *, ASensorManager_createEventQueue, void *m, void *looper, int ident, int (*cb)(int, int, void *), void *data) {
  (void)m; struct queue *q = calloc(1, sizeof *q); int p[2];
  if (!q || pipe(p)) { free(q); return NULL; }
  fcntl(p[0], F_SETFL, O_NONBLOCK); fcntl(p[1], F_SETFL, O_NONBLOCK);
  q->rfd = p[0]; q->wfd = p[1]; q->looper = looper; pthread_mutex_init(&q->mu, NULL);
  if (looper) lxs_ALooper_addFd(looper, q->rfd, ident, 1, cb, data);
  return q;
}
static void push(struct queue *q, int i, int64_t ts, const float *d, int n) {
  struct event e = {0}; e.version = sizeof e; e.sensor = i + 1; e.type = sensors[i].type; e.timestamp = ts;
  memcpy(e.data, d, n * sizeof *d); if (n == 3) ((int8_t *)&e.data[3])[0] = 3;   // ASensorVector.status: accuracy high
  pthread_mutex_lock(&q->mu);
  int at = (q->head + q->count) % RING;
  if (q->count == RING) { q->head = (q->head + 1) % RING; q->count--; }   // full: drop the oldest
  q->ring[at] = e; q->count++;
  pthread_mutex_unlock(&q->mu);
}
static void tick(void *ctx) {
  struct queue *q = ctx; id_ mm = q->mm; if (!mm) return;
  struct timespec t; clock_gettime(CLOCK_MONOTONIC, &t); int64_t ts = (int64_t)t.tv_sec * 1000000000 + t.tv_nsec;
  int64_t now_us = ts / 1000; int n0 = q->count;
  for (int i = 0; i < NS; i++) {
    if (!q->on[i]) continue;
    int type = sensors[i].type; float f[5]; int n = 3; id_ d;
    if (type == ACC) {
      if (!(d = MSG(id_, id_, SEL)(mm, SEL_("accelerometerData")))) continue;
      v3 a = MSG(v3, id_, SEL)(d, SEL_("acceleration")); f[0] = (float)(-a.x * 9.80665); f[1] = (float)(-a.y * 9.80665); f[2] = (float)(-a.z * 9.80665);
    } else if (type == GYRO) {
      if (!(d = MSG(id_, id_, SEL)(mm, SEL_("gyroData")))) continue;
      v3 r = MSG(v3, id_, SEL)(d, SEL_("rotationRate")); f[0] = (float)r.x; f[1] = (float)r.y; f[2] = (float)r.z;
    } else if (type == MAG) {
      if (!(d = MSG(id_, id_, SEL)(mm, SEL_("magnetometerData")))) continue;
      v3 b = MSG(v3, id_, SEL)(d, SEL_("magneticField")); f[0] = (float)b.x; f[1] = (float)b.y; f[2] = (float)b.z;
    } else {
      if (!(d = MSG(id_, id_, SEL)(mm, SEL_("deviceMotion")))) continue;
      if (type == GRAV || type == LIN) {
        v3 g = MSG(v3, id_, SEL)(d, SEL_(type == GRAV ? "gravity" : "userAcceleration"));
        f[0] = (float)(-g.x * 9.80665); f[1] = (float)(-g.y * 9.80665); f[2] = (float)(-g.z * 9.80665);
      } else {
        id_ att = MSG(id_, id_, SEL)(d, SEL_("attitude"));
        q4 a = MSG(q4, id_, SEL)(att, SEL_("quaternion"));
        f[0] = (float)a.x; f[1] = (float)a.y; f[2] = (float)a.z; f[3] = (float)a.w; f[4] = -1; n = 5;
      }
    }
    push(q, i, ts, f, n);
  }
  q->last_us = now_us;
  if (q->count > n0) { char c = 1; ssize_t w = write(q->wfd, &c, 1); (void)w; }
}
static void retime(struct queue *q) {
  id_ mm = q->mm; int any = 0, best = 200000;
  for (int i = 0; i < NS; i++) if (q->on[i]) { any = 1; int r = q->rate_us[i] > 0 ? q->rate_us[i] : 66667; if (r < best) best = r; }
  if (best < 10000) best = 10000;   // 100 Hz at most
  if (!any) { if (q->timer) { dispatch_source_cancel(q->timer); q->timer = NULL; } return; }
  double iv = best / 1e6;
  for (int i = 0; i < NS; i++) {
    int t = sensors[i].type;
    const char *start = t == ACC ? "startAccelerometerUpdates" : t == GYRO ? "startGyroUpdates" : t == MAG ? "startMagnetometerUpdates" : "startDeviceMotionUpdates";
    const char *setiv = t == ACC ? "setAccelerometerUpdateInterval:" : t == GYRO ? "setGyroUpdateInterval:" : t == MAG ? "setMagnetometerUpdateInterval:" : "setDeviceMotionUpdateInterval:";
    if (q->on[i] && mm) { MSG(void, id_, SEL, double)(mm, SEL_(setiv), iv); MSG(void, id_, SEL)(mm, SEL_(start)); }
  }
  if (!q->timer) {
    q->timer = dispatch_source_create(DISPATCH_SOURCE_TYPE_TIMER, 0, 0, dispatch_get_global_queue(QOS_CLASS_USER_INTERACTIVE, 0));
    dispatch_set_context(q->timer, q); dispatch_source_set_event_handler_f(q->timer, tick); dispatch_resume(q->timer);
  }
  dispatch_source_set_timer(q->timer, dispatch_time(DISPATCH_TIME_NOW, (int64_t)best * 1000), (uint64_t)best * 1000, (uint64_t)best * 100);
}
LXS(int, ASensorEventQueue_registerSensor, struct queue *q, const struct sensor *s, int32_t period_us, int64_t latency_us) {
  (void)latency_us; if (!q || !s) return -22; int i = idx(s);
  q->mm = get_motion(); q->on[i] = 1; q->rate_us[i] = period_us; retime(q); return 0;
}
LXS(int, ASensorEventQueue_enableSensor, struct queue *q, const struct sensor *s) { return lxs_ASensorEventQueue_registerSensor(q, s, 66667, 0); }
LXS(int, ASensorEventQueue_setEventRate, struct queue *q, const struct sensor *s, int32_t us) { if (!q || !s) return -22; q->rate_us[idx(s)] = us; if (q->on[idx(s)]) retime(q); return 0; }
LXS(int, ASensorEventQueue_disableSensor, struct queue *q, const struct sensor *s) {
  if (!q || !s) return -22; int i = idx(s); q->on[i] = 0;
  int t = sensors[i].type, still = 0;
  for (int k = 0; k < NS; k++) if (q->on[k] && (sensors[k].type == t || (t >= GRAV && sensors[k].type >= GRAV))) still = 1;
  if (!still && q->mm) {
    const char *stop = t == ACC ? "stopAccelerometerUpdates" : t == GYRO ? "stopGyroUpdates" : t == MAG ? "stopMagnetometerUpdates" : "stopDeviceMotionUpdates";
    MSG(void, id_, SEL)(q->mm, SEL_(stop));
  }
  retime(q); return 0;
}
LXS(int, ASensorEventQueue_hasEvents, struct queue *q) { return q->count > 0 ? 1 : 0; }
LXS(ssize_t, ASensorEventQueue_getEvents, struct queue *q, struct event *out, size_t n) {
  char drain[64]; while (read(q->rfd, drain, sizeof drain) > 0) {}
  pthread_mutex_lock(&q->mu);
  size_t k = 0;
  for (; k < n && q->count; k++) { out[k] = q->ring[q->head]; q->head = (q->head + 1) % RING; q->count--; }
  pthread_mutex_unlock(&q->mu);
  return (ssize_t)k;
}
LXS(int, ASensorManager_destroyEventQueue, void *m, struct queue *q) {
  (void)m; if (!q) return -22;
  for (int i = 0; i < NS; i++) if (q->on[i]) lxs_ASensorEventQueue_disableSensor(q, &sensors[i]);
  if (q->timer) { dispatch_source_cancel(q->timer); q->timer = NULL; }
  if (q->looper) lxs_ALooper_removeFd(q->looper, q->rfd);
  close(q->rfd); close(q->wfd);
  // the timer may still be finishing a tick on another thread; keep the memory (one small block per queue)
  return 0;
}
