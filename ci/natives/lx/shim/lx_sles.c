// lx shim: OpenSL ES (Android's C audio API, used by Godot, Unity, SDL and many players) on Apple's AudioQueue.
// Covers what games use: an engine, an output mix and PCM players fed through a buffer queue, with play state and
// volume. Each enqueued buffer becomes an AudioQueue buffer; when it has played, the app's callback runs, as on
// Android. Recording and file/URI players report "feature unsupported", which apps treat as "no such device".
#include "lx_shim.h"
#include <AudioToolbox/AudioToolbox.h>
#include <math.h>
#include <pthread.h>
#include <stdlib.h>
#include <string.h>

#define LXD(type, name) type lxs_##name
enum { OK = 0, PRECOND = 1, PARAM = 2, MEM = 3, RES = 4, UNSUP = 12 };
struct iid { uint32_t a; uint16_t b, c, d; uint8_t e[6]; };
// One distinct 16-byte id per interface; apps compare the pointers. Written out so mknames.sh finds each name.
static const struct iid iid_NULL = {1};
static const struct iid iid_OBJECT = {2};
static const struct iid iid_ENGINE = {3};
static const struct iid iid_ENGINECAPABILITIES = {4};
static const struct iid iid_OUTPUTMIX = {5};
static const struct iid iid_PLAY = {6};
static const struct iid iid_BUFFERQUEUE = {7};
static const struct iid iid_ANDROIDSIMPLEBUFFERQUEUE = {8};
static const struct iid iid_VOLUME = {9};
static const struct iid iid_ANDROIDCONFIGURATION = {10};
static const struct iid iid_EFFECTSEND = {11};
static const struct iid iid_ENVIRONMENTALREVERB = {12};
static const struct iid iid_PRESETREVERB = {13};
static const struct iid iid_RECORD = {14};
static const struct iid iid_PLAYBACKRATE = {15};
static const struct iid iid_PREFETCHSTATUS = {16};
static const struct iid iid_SEEK = {17};
static const struct iid iid_MUTESOLO = {18};
static const struct iid iid_AUDIOIODEVICECAPABILITIES = {19};
static const struct iid iid_METADATAEXTRACTION = {20};
static const struct iid iid_ANDROIDEFFECT = {21};
static const struct iid iid_ANDROIDBUFFERQUEUESOURCE = {22};
static const struct iid iid_BASSBOOST = {23};
static const struct iid iid_EQUALIZER = {24};
static const struct iid iid_VIRTUALIZER = {25};
static const struct iid iid_DYNAMICINTERFACEMANAGEMENT = {26};
LXD(const struct iid *, SL_IID_NULL) = &iid_NULL;
LXD(const struct iid *, SL_IID_OBJECT) = &iid_OBJECT;
LXD(const struct iid *, SL_IID_ENGINE) = &iid_ENGINE;
LXD(const struct iid *, SL_IID_ENGINECAPABILITIES) = &iid_ENGINECAPABILITIES;
LXD(const struct iid *, SL_IID_OUTPUTMIX) = &iid_OUTPUTMIX;
LXD(const struct iid *, SL_IID_PLAY) = &iid_PLAY;
LXD(const struct iid *, SL_IID_BUFFERQUEUE) = &iid_BUFFERQUEUE;
LXD(const struct iid *, SL_IID_ANDROIDSIMPLEBUFFERQUEUE) = &iid_ANDROIDSIMPLEBUFFERQUEUE;
LXD(const struct iid *, SL_IID_VOLUME) = &iid_VOLUME;
LXD(const struct iid *, SL_IID_ANDROIDCONFIGURATION) = &iid_ANDROIDCONFIGURATION;
LXD(const struct iid *, SL_IID_EFFECTSEND) = &iid_EFFECTSEND;
LXD(const struct iid *, SL_IID_ENVIRONMENTALREVERB) = &iid_ENVIRONMENTALREVERB;
LXD(const struct iid *, SL_IID_PRESETREVERB) = &iid_PRESETREVERB;
LXD(const struct iid *, SL_IID_RECORD) = &iid_RECORD;
LXD(const struct iid *, SL_IID_PLAYBACKRATE) = &iid_PLAYBACKRATE;
LXD(const struct iid *, SL_IID_PREFETCHSTATUS) = &iid_PREFETCHSTATUS;
LXD(const struct iid *, SL_IID_SEEK) = &iid_SEEK;
LXD(const struct iid *, SL_IID_MUTESOLO) = &iid_MUTESOLO;
LXD(const struct iid *, SL_IID_AUDIOIODEVICECAPABILITIES) = &iid_AUDIOIODEVICECAPABILITIES;
LXD(const struct iid *, SL_IID_METADATAEXTRACTION) = &iid_METADATAEXTRACTION;
LXD(const struct iid *, SL_IID_ANDROIDEFFECT) = &iid_ANDROIDEFFECT;
LXD(const struct iid *, SL_IID_ANDROIDBUFFERQUEUESOURCE) = &iid_ANDROIDBUFFERQUEUESOURCE;
LXD(const struct iid *, SL_IID_BASSBOOST) = &iid_BASSBOOST;
LXD(const struct iid *, SL_IID_EQUALIZER) = &iid_EQUALIZER;
LXD(const struct iid *, SL_IID_VIRTUALIZER) = &iid_VIRTUALIZER;
LXD(const struct iid *, SL_IID_DYNAMICINTERFACEMANAGEMENT) = &iid_DYNAMICINTERFACEMANAGEMENT;

static int stub_ok(void) { return OK; }   // methods of interfaces that change nothing here (effects, reverb...)
static void *stub_vt[48];
__attribute__((constructor)) static void fill_stub(void) { for (size_t k = 0; k < sizeof stub_vt / sizeof *stub_vt; k++) stub_vt[k] = (void *)stub_ok; }

struct obj;
struct itf { const void *vt; struct obj *o; };
struct buf { AudioQueueBufferRef aq; struct buf *next; };
struct obj {
  const void *vt; int kind, state;        // kind: 1 engine, 2 output mix, 3 player
  struct itf engine, play, bq, vol, cfg, stub;
  // player
  AudioStreamBasicDescription f; AudioQueueRef q; int playstate, started;
  void (*cb)(void *, void *); void *cbctx;
  pthread_mutex_t mu; int queued; uint32_t played; struct buf *spare;
  int16_t mb; int muted; float level; int clearing;
};
static void apply_volume(struct obj *o) {
  if (!o->q) return;
  float v = o->muted ? 0.f : (o->mb <= -9600 ? 0.f : powf(10.f, o->mb / 2000.f));
  AudioQueueSetParameter(o->q, kAudioQueueParam_Volume, v);
}

// ---------- SLObjectItf ----------
static int ob_Realize(struct obj *self, int async);
static int ob_Resume(struct obj *self, int async) { (void)self; (void)async; return OK; }
static int ob_GetState(struct obj *self, uint32_t *st) { *st = self->state; return OK; }
static int ob_GetInterface(struct obj *self, const struct iid *id, void *out);
static int ob_RegisterCallback(struct obj *self, void *cb, void *ctx) { (void)self; (void)cb; (void)ctx; return OK; }
static void ob_Abort(struct obj *self) { (void)self; }
static void ob_Destroy(struct obj *self);
static int ob_SetPriority(struct obj *self, int p, int pre) { (void)self; (void)p; (void)pre; return OK; }
static int ob_GetPriority(struct obj *self, int *p, int *pre) { (void)self; *p = 0; *pre = 1; return OK; }
static int ob_SetLoss(struct obj *self, int16_t n, const void *ids, int en) { (void)self; (void)n; (void)ids; (void)en; return OK; }
static const void *obj_vt[] = { ob_Realize, ob_Resume, ob_GetState, ob_GetInterface, ob_RegisterCallback, ob_Abort, ob_Destroy,
                                ob_SetPriority, ob_GetPriority, ob_SetLoss };
#define SELF(x) (((struct itf *)(x))->o)
static struct obj *new_obj(int kind) {
  struct obj *o = calloc(1, sizeof *o); o->vt = obj_vt; o->kind = kind; o->state = 1; o->level = 1;
  pthread_mutex_init(&o->mu, NULL);
  return o;
}

// ---------- the player: AudioQueue output ----------
static void aq_done(void *ud, AudioQueueRef q, AudioQueueBufferRef b) {   // a buffer has played
  (void)q; struct obj *o = ud;
  pthread_mutex_lock(&o->mu);
  struct buf *x = b->mUserData; x->next = o->spare; o->spare = x;
  if (o->queued > 0) o->queued--;
  o->played++;
  void (*cb)(void *, void *) = o->clearing ? NULL : o->cb; void *ctx = o->cbctx;
  pthread_mutex_unlock(&o->mu);
  if (cb) cb(&o->bq, ctx);
}
static int ob_Realize(struct obj *self, int async) {
  (void)async; struct obj *o = self;
  if (o->state == 2) return PRECOND;
  if (o->kind == 3) {
    if (AudioQueueNewOutput(&o->f, aq_done, o, NULL, NULL, 0, &o->q)) { o->q = NULL; return RES; }
    apply_volume(o);
  }
  o->state = 2; return OK;
}
static void ob_Destroy(struct obj *self) {
  struct obj *o = self;
  if (o->q) { AudioQueueStop(o->q, true); AudioQueueDispose(o->q, true); }
  for (struct buf *b = o->spare, *n; b; b = n) { n = b->next; free(b); }
  free(o);
}
// SLPlayItf
static int pl_SetPlayState(struct itf *s, uint32_t st) {
  struct obj *o = SELF(s); if (!o->q) return PRECOND;
  o->playstate = st;
  if (st == 3) { if (AudioQueueStart(o->q, NULL)) return RES; o->started = 1; }                 // PLAYING
  else if (st == 2) AudioQueuePause(o->q);                                                       // PAUSED
  else if (st == 1) { o->clearing = 1; AudioQueueStop(o->q, true); o->clearing = 0; pthread_mutex_lock(&o->mu); o->queued = 0; pthread_mutex_unlock(&o->mu); }   // STOPPED
  return OK;
}
static int pl_GetPlayState(struct itf *s, uint32_t *st) { *st = SELF(s)->playstate ? SELF(s)->playstate : 1; return OK; }
static int pl_GetDuration(struct itf *s, uint32_t *ms) { (void)s; *ms = 0xFFFFFFFF; return OK; }   // UNKNOWN
static int pl_GetPosition(struct itf *s, uint32_t *ms) {
  struct obj *o = SELF(s); AudioTimeStamp t; *ms = 0;
  if (o->q && !AudioQueueGetCurrentTime(o->q, NULL, &t, NULL) && (t.mFlags & kAudioTimeStampSampleTimeValid)) *ms = (uint32_t)(t.mSampleTime * 1000 / o->f.mSampleRate);
  return OK;
}
static const void *play_vt[] = { pl_SetPlayState, pl_GetPlayState, pl_GetDuration, pl_GetPosition, stub_ok, stub_ok, stub_ok,
                                 stub_ok, stub_ok, stub_ok, stub_ok, stub_ok };
// SLAndroidSimpleBufferQueueItf / SLBufferQueueItf: Enqueue, Clear, GetState, RegisterCallback
static int bq_Enqueue(struct itf *s, const void *data, uint32_t n) {
  struct obj *o = SELF(s); if (!o->q) return PRECOND;
  if (!n) return PARAM;
  pthread_mutex_lock(&o->mu);
  struct buf *b = NULL, **pp = &o->spare;
  for (; *pp; pp = &(*pp)->next) if ((*pp)->aq->mAudioDataBytesCapacity >= n) { b = *pp; *pp = b->next; break; }
  pthread_mutex_unlock(&o->mu);
  if (!b) {
    b = calloc(1, sizeof *b);
    if (AudioQueueAllocateBuffer(o->q, n, &b->aq)) { free(b); return MEM; }
    b->aq->mUserData = b;
  }
  memcpy(b->aq->mAudioData, data, n); b->aq->mAudioDataByteSize = n;
  pthread_mutex_lock(&o->mu); o->queued++; pthread_mutex_unlock(&o->mu);
  if (AudioQueueEnqueueBuffer(o->q, b->aq, 0, NULL)) { pthread_mutex_lock(&o->mu); o->queued--; b->next = o->spare; o->spare = b; pthread_mutex_unlock(&o->mu); return RES; }
  return OK;
}
static int bq_Clear(struct itf *s) {
  struct obj *o = SELF(s); if (!o->q) return OK;
  o->clearing = 1; AudioQueueStop(o->q, true); o->clearing = 0;
  pthread_mutex_lock(&o->mu); o->queued = 0; pthread_mutex_unlock(&o->mu);
  if (o->playstate == 3) AudioQueueStart(o->q, NULL);
  return OK;
}
static int bq_GetState(struct itf *s, uint32_t *st) { struct obj *o = SELF(s); pthread_mutex_lock(&o->mu); st[0] = (uint32_t)o->queued; st[1] = o->played; pthread_mutex_unlock(&o->mu); return OK; }
static int bq_RegisterCallback(struct itf *s, void (*cb)(void *, void *), void *ctx) { struct obj *o = SELF(s); pthread_mutex_lock(&o->mu); o->cb = cb; o->cbctx = ctx; pthread_mutex_unlock(&o->mu); return OK; }
static const void *bq_vt[] = { bq_Enqueue, bq_Clear, bq_GetState, bq_RegisterCallback };
// SLVolumeItf
static int vo_Set(struct itf *s, int16_t mb) { SELF(s)->mb = mb; apply_volume(SELF(s)); return OK; }
static int vo_Get(struct itf *s, int16_t *mb) { *mb = SELF(s)->mb; return OK; }
static int vo_Max(struct itf *s, int16_t *mb) { (void)s; *mb = 0; return OK; }
static int vo_SetMute(struct itf *s, int m) { SELF(s)->muted = m; apply_volume(SELF(s)); return OK; }
static int vo_GetMute(struct itf *s, int *m) { *m = SELF(s)->muted; return OK; }
static const void *vol_vt[] = { vo_Set, vo_Get, vo_Max, vo_SetMute, vo_GetMute, stub_ok, stub_ok, stub_ok, stub_ok };
// SLAndroidConfigurationItf: stream type and performance mode are accepted and ignored
static int cf_Set(struct itf *s, const char *k, const void *v, uint32_t n) { (void)s; (void)k; (void)v; (void)n; return OK; }
static int cf_Get(struct itf *s, const char *k, uint32_t *n, void *v) { (void)s; (void)k; if (v && n && *n >= 4) *(uint32_t *)v = 0; return OK; }
static const void *cfg_vt[] = { cf_Set, cf_Get, stub_ok, stub_ok };

// ---------- SLEngineItf ----------
static int supported(const struct iid *id) {
  return id == &iid_PLAY || id == &iid_BUFFERQUEUE || id == &iid_ANDROIDSIMPLEBUFFERQUEUE || id == &iid_VOLUME || id == &iid_ANDROIDCONFIGURATION ||
         id == &iid_EFFECTSEND || id == &iid_ENVIRONMENTALREVERB || id == &iid_PRESETREVERB || id == &iid_PLAYBACKRATE || id == &iid_OUTPUTMIX ||
         id == &iid_MUTESOLO || id == &iid_OBJECT || id == &iid_ENGINE || id == &iid_DYNAMICINTERFACEMANAGEMENT;
}
static int check_required(uint32_t n, const struct iid *const *ids, const uint32_t *req) {
  for (uint32_t i = 0; i < n; i++) if (req && req[i] && !supported(ids[i])) return UNSUP;
  return OK;
}
struct loc { uint32_t type, n; };
struct pcm { uint32_t type, channels, rate, bits, container, mask, endian, repr; };
static int en_CreateAudioPlayer(struct itf *s, struct obj **out, const void **src, const void **snk, uint32_t n, const struct iid *const *ids, const uint32_t *req) {
  (void)s; (void)snk;
  if (!out || !src || !src[0] || !src[1]) return PARAM;
  const struct loc *l = src[0]; const struct pcm *p = src[1];
  if (l->type != 0x800007BD && l->type != 6) return UNSUP;   // only buffer queues: no file or URI players
  if (p->type != 2 && p->type != 4) return UNSUP;            // PCM, PCM_EX
  int r = check_required(n, ids, req); if (r) return r;
  struct obj *o = new_obj(3);
  AudioStreamBasicDescription *f = &o->f;
  int isfloat = p->type == 4 && p->repr == 3;
  f->mSampleRate = p->rate / 1000.0;   // milliHertz in both PCM and PCM_EX
  f->mFormatID = kAudioFormatLinearPCM;
  f->mFormatFlags = (isfloat ? kAudioFormatFlagIsFloat : (p->bits == 8 ? 0 : kAudioFormatFlagIsSignedInteger)) | kAudioFormatFlagIsPacked;
  f->mChannelsPerFrame = p->channels ? p->channels : 1; f->mBitsPerChannel = p->bits;
  f->mBytesPerFrame = f->mChannelsPerFrame * (p->container ? p->container : p->bits) / 8; f->mFramesPerPacket = 1; f->mBytesPerPacket = f->mBytesPerFrame;
  o->engine.vt = NULL; o->play = (struct itf){ play_vt, o }; o->bq = (struct itf){ bq_vt, o }; o->vol = (struct itf){ vol_vt, o };
  o->cfg = (struct itf){ cfg_vt, o }; o->stub = (struct itf){ stub_vt, o };
  *out = o; return OK;
}
static int en_CreateOutputMix(struct itf *s, struct obj **out, uint32_t n, const struct iid *const *ids, const uint32_t *req) {
  (void)s; int r = check_required(n, ids, req); if (r) return r;
  struct obj *o = new_obj(2); o->stub = (struct itf){ stub_vt, o }; *out = o; return OK;
}
static int en_Unsupported(void) { return UNSUP; }
static int en_QueryNum(struct itf *s, uint32_t *n) { (void)s; *n = 0; return OK; }
static const void *engine_vt[] = { en_Unsupported, en_Unsupported, en_CreateAudioPlayer, en_Unsupported /* recorder */, en_Unsupported,
                                   en_Unsupported, en_Unsupported, en_CreateOutputMix, en_Unsupported, en_Unsupported, stub_ok, stub_ok,
                                   en_QueryNum, stub_ok, stub_ok };
static int ob_GetInterface(struct obj *self, const struct iid *id, void *out) {
  struct obj *o = self; struct itf *i = NULL;
  if (o->state != 2) return PRECOND;
  if (o->kind == 1 && id == &iid_ENGINE) i = &o->engine;
  else if (o->kind == 3 && id == &iid_PLAY) i = &o->play;
  else if (o->kind == 3 && (id == &iid_BUFFERQUEUE || id == &iid_ANDROIDSIMPLEBUFFERQUEUE)) i = &o->bq;
  else if (o->kind == 3 && id == &iid_VOLUME) i = &o->vol;
  else if (o->kind == 3 && id == &iid_ANDROIDCONFIGURATION) i = &o->cfg;
  else if (id == &iid_OBJECT) { *(void **)out = o; return OK; }
  else if (supported(id) && id != &iid_ENGINE) i = &o->stub;
  if (!i) return UNSUP;
  *(void **)out = i; return OK;
}
LXS(int, slCreateEngine, struct obj **out, uint32_t nopt, const void *opts, uint32_t n, const struct iid *const *ids, const uint32_t *req) {
  (void)nopt; (void)opts;
  int r = check_required(n, ids, req); if (r) return r;
  struct obj *o = new_obj(1); o->engine = (struct itf){ engine_vt, o }; o->stub = (struct itf){ stub_vt, o };
  *out = o; return OK;
}
LXS(int, slQueryNumSupportedEngineInterfaces, uint32_t *n) { *n = 1; return OK; }
LXS(int, slQuerySupportedEngineInterfaces, uint32_t i, const struct iid **id) { if (i) return PARAM; *id = &iid_ENGINE; return OK; }
