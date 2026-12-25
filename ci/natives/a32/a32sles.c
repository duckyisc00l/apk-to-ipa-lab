// a32: OpenSL ES for 32-bit guest code (Unity and FMOD open libOpenSLES.so and look up slCreateEngine and the
// SL_IID_* ids). Objects and interfaces live in guest memory: each is a guest word holding the guest address of a
// table of thunks, so the guest's (*itf)->Method(itf, ...) calls land in the handlers here. What games use is
// covered, as in the 64-bit shim (ci/natives/lx/shim/lx_sles.c): an engine, an output mix and PCM players fed
// through a buffer queue, with play state and volume. Each enqueued buffer is copied and played; when it has
// played, the guest's callback runs on the audio thread, as on Android. On iPhone the sound goes to AudioQueue;
// on Linux (tests) a thread consumes the buffers in real time without making a sound.
#include <pthread.h>
#include <stdint.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
#include <unistd.h>
#include "a32rt.h"
#ifdef __APPLE__
#include <AudioToolbox/AudioToolbox.h>
#include <math.h>
#endif

#define ARG(i) a32_arg(c, i)
#define G(a) ((void *)A32_G(c, a))
#define RET(v) (c->r[0] = (uint32_t)(v))
enum { OK = 0, PRECOND = 1, PARAM = 2, MEM = 3, RES = 4, UNSUP = 12 };
// what a game asked OpenSL ES for and didn't get, once each (sound that fails to start says why)
static void slog(const char *what, int v) {
    static struct { const char *w; int v; } seen[64]; static int n; static pthread_mutex_t m = PTHREAD_MUTEX_INITIALIZER;
    pthread_mutex_lock(&m);
    for (int k = 0; k < n; k++) if (seen[k].w == what && seen[k].v == v) { pthread_mutex_unlock(&m); return; }
    if (n < 64) { seen[n].w = what; seen[n].v = v; n++; fprintf(stderr, "a32 sles: %s (%d)\n", what, v); }
    pthread_mutex_unlock(&m);
}

// ---------- interface ids: one distinct 16-byte guest block per name; the guest compares the pointers ----------
static const char *iid_names[] = {"NULL", "OBJECT", "ENGINE", "ENGINECAPABILITIES", "OUTPUTMIX", "PLAY", "BUFFERQUEUE",
    "ANDROIDSIMPLEBUFFERQUEUE", "VOLUME", "ANDROIDCONFIGURATION", "EFFECTSEND", "ENVIRONMENTALREVERB", "PRESETREVERB",
    "RECORD", "PLAYBACKRATE", "PREFETCHSTATUS", "SEEK", "MUTESOLO", "AUDIOIODEVICECAPABILITIES", "METADATAEXTRACTION",
    "ANDROIDEFFECT", "ANDROIDBUFFERQUEUESOURCE", "BASSBOOST", "EQUALIZER", "VIRTUALIZER", "DYNAMICINTERFACEMANAGEMENT",
    "ANDROIDEFFECTSEND", "ANDROIDEFFECTCAPABILITIES", "ANDROIDACOUSTICECHOCANCELLATION", "ANDROIDAUTOMATICGAINCONTROL",
    "ANDROIDNOISESUPPRESSION", "AUDIODECODERCAPABILITIES", "AUDIOENCODER", "AUDIOENCODERCAPABILITIES", "THREADSYNC"};
enum { I_NULL, I_OBJECT, I_ENGINE, I_ENGINECAPS, I_OUTPUTMIX, I_PLAY, I_BUFFERQUEUE, I_ASBQ, I_VOLUME, I_CONFIG, I_EFFECTSEND,
       I_ENVREVERB, I_PRESETREVERB, I_RECORD, I_PLAYBACKRATE, I_PREFETCH, I_SEEK, I_MUTESOLO, I_N = sizeof iid_names / sizeof *iid_names };
static uint32_t iid_g[I_N], iid_var[I_N];   // the id blocks, and the SL_IID_* variables that point at them
static pthread_mutex_t mu = PTHREAD_MUTEX_INITIALIZER;
static int iid_index(const char *name) {
    if (strncmp(name, "SL_IID_", 7)) return -1;
    for (int i = 0; i < (int)I_N; i++) if (!strcmp(name + 7, iid_names[i])) return i;
    return -1;
}
static uint32_t iid_block(struct a32ctx *c, int i) {
    pthread_mutex_lock(&mu);
    if (!iid_g[i]) { iid_g[i] = a32_malloc(c, 16); memset(G(iid_g[i]), 0, 16); *(uint32_t *)G(iid_g[i]) = 0xA3250000u + (uint32_t)i; }
    pthread_mutex_unlock(&mu);
    return iid_g[i];
}
uint32_t a32_sles_iid(struct a32ctx *c, const char *name) { int i = iid_index(name); return i < 0 ? 0 : iid_block(c, i); }
uint32_t a32_sles_data(struct a32ctx *c, const char *name) {   // dlsym of SL_IID_X: the variable's own address
    int i = iid_index(name); if (i < 0) return 0;
    uint32_t b = iid_block(c, i);
    pthread_mutex_lock(&mu);
    if (!iid_var[i]) { iid_var[i] = a32_malloc(c, 4); *(uint32_t *)G(iid_var[i]) = b; }
    pthread_mutex_unlock(&mu);
    return iid_var[i];
}
static int which(struct a32ctx *c, uint32_t id) {   // a guest id pointer -> its index (by address, then by content)
    for (int i = 0; i < (int)I_N; i++) if (iid_g[i] && iid_g[i] == id) return i;
    if (id) { uint32_t v = *(uint32_t *)G(id); if ((v & 0xFFFF0000u) == 0xA3250000u && (v & 0xFFFF) < I_N) return (int)(v & 0xFFFF); }
    return -1;
}

// ---------- objects ----------
// guest block (32-aligned): word k is interface k's vtable pointer; word 7 is the host object's number
enum { W_OBJ, W_ENGINE, W_PLAY, W_BQ, W_VOL, W_CFG, W_STUB, W_HOST };
struct buf { uint8_t *data; uint32_t n; struct buf *next;
#ifdef __APPLE__
    AudioQueueBufferRef aq;
#endif
};
struct obj {
    int kind, state;                  // kind: 1 engine, 2 output mix, 3 player; state: 1 unrealized, 2 realized
    uint32_t g;                       // the guest block
    // player
    uint32_t channels, rate_mhz, bits, container; int isfloat;
    pthread_mutex_t mu; pthread_cond_t cv;
    uint32_t cb, cbctx;               // the guest's buffer queue callback and its context
    uint32_t playstate; int queued; uint32_t played; int16_t mb; int muted; int clearing, quit;
    struct buf *head, *tail;          // waiting to play (Linux), or in the AudioQueue (iPhone, for counting)
#ifdef __APPLE__
    AudioQueueRef q; struct buf *spare;
#else
    pthread_t th; int has_th; uint64_t played_frames;
#endif
};
static struct obj **objs; static uint32_t nobj;
static uint32_t vt[W_STUB + 1];       // the guest vtables (tables of thunks)
static struct obj *OBJ(struct a32ctx *c, uint32_t itf) {
    uint32_t b = itf & ~31u; uint32_t k = *(uint32_t *)G(b + 4 * W_HOST);
    pthread_mutex_lock(&mu); struct obj *o = k && k <= nobj ? objs[k - 1] : NULL; pthread_mutex_unlock(&mu);
    return o;
}
static struct obj *new_obj(struct a32ctx *c, int kind) {
    struct obj *o = calloc(1, sizeof *o); o->kind = kind; o->state = 1;
    pthread_mutex_init(&o->mu, NULL); pthread_cond_init(&o->cv, NULL);
    uint32_t raw = a32_malloc(c, 64), b = (raw + 31) & ~31u;
    o->g = b;
    uint32_t *w = G(b);
    for (int k = 0; k <= W_STUB; k++) w[k] = vt[k];
    pthread_mutex_lock(&mu);
    objs = realloc(objs, (nobj + 1) * sizeof *objs); objs[nobj++] = o; w[W_HOST] = nobj;
    pthread_mutex_unlock(&mu);
    return o;
}
static uint32_t itf_of(struct obj *o, int k) { return o->g + 4u * (uint32_t)k; }

// ---------- playing ----------
static void run_callback(struct obj *o) {             // on the audio thread: the guest's "a buffer has played"
    pthread_mutex_lock(&o->mu);
    uint32_t cb = o->clearing ? 0 : o->cb, ctx = o->cbctx;
    pthread_mutex_unlock(&o->mu);
    if (cb) { struct a32ctx *tc = a32_thread_ctx(); uint32_t a[2] = {itf_of(o, W_BQ), ctx}; a32_callx(tc, cb, a, 2); }
}
#ifdef __APPLE__
static void apply_volume(struct obj *o) {
    if (!o->q) return;
    float v = o->muted ? 0.f : (o->mb <= -9600 ? 0.f : powf(10.f, o->mb / 2000.f));
    AudioQueueSetParameter(o->q, kAudioQueueParam_Volume, v);
}
static void aq_done(void *ud, AudioQueueRef q, AudioQueueBufferRef b) {
    (void)q; struct obj *o = ud; struct buf *x = b->mUserData;
    pthread_mutex_lock(&o->mu); x->next = o->spare; o->spare = x; if (o->queued > 0) o->queued--; o->played++; pthread_mutex_unlock(&o->mu);
    run_callback(o);
}
static int start_player(struct obj *o) {
    AudioStreamBasicDescription f = {0};
    f.mSampleRate = o->rate_mhz / 1000.0; f.mFormatID = kAudioFormatLinearPCM;
    f.mFormatFlags = (o->isfloat ? kAudioFormatFlagIsFloat : (o->bits == 8 ? 0 : kAudioFormatFlagIsSignedInteger)) | kAudioFormatFlagIsPacked;
    f.mChannelsPerFrame = o->channels; f.mBitsPerChannel = o->bits;
    f.mBytesPerFrame = o->channels * (o->container ? o->container : o->bits) / 8; f.mFramesPerPacket = 1; f.mBytesPerPacket = f.mBytesPerFrame;
    if (AudioQueueNewOutput(&f, aq_done, o, NULL, NULL, 0, &o->q)) { o->q = NULL; return RES; }
    apply_volume(o); return OK;
}
static int play_set(struct obj *o, uint32_t st) {
    if (!o->q) return PRECOND;
    o->playstate = st;
    if (st == 3) { if (AudioQueueStart(o->q, NULL)) return RES; }
    else if (st == 2) AudioQueuePause(o->q);
    else if (st == 1) { o->clearing = 1; AudioQueueStop(o->q, true); o->clearing = 0; pthread_mutex_lock(&o->mu); o->queued = 0; pthread_mutex_unlock(&o->mu); }
    return OK;
}
static int enqueue(struct obj *o, const void *data, uint32_t n) {
    if (!o->q) return PRECOND;
    pthread_mutex_lock(&o->mu);
    struct buf *b = NULL, **pp = &o->spare;
    for (; *pp; pp = &(*pp)->next) if ((*pp)->aq->mAudioDataBytesCapacity >= n) { b = *pp; *pp = b->next; break; }
    pthread_mutex_unlock(&o->mu);
    if (!b) { b = calloc(1, sizeof *b); if (AudioQueueAllocateBuffer(o->q, n, &b->aq)) { free(b); return MEM; } b->aq->mUserData = b; }
    memcpy(b->aq->mAudioData, data, n); b->aq->mAudioDataByteSize = n;
    pthread_mutex_lock(&o->mu); o->queued++; pthread_mutex_unlock(&o->mu);
    if (AudioQueueEnqueueBuffer(o->q, b->aq, 0, NULL)) { pthread_mutex_lock(&o->mu); o->queued--; b->next = o->spare; o->spare = b; pthread_mutex_unlock(&o->mu); return RES; }
    return OK;
}
static void clear(struct obj *o) {
    if (!o->q) return;
    o->clearing = 1; AudioQueueStop(o->q, true); o->clearing = 0;
    pthread_mutex_lock(&o->mu); o->queued = 0; pthread_mutex_unlock(&o->mu);
    if (o->playstate == 3) AudioQueueStart(o->q, NULL);
}
static uint32_t position_ms(struct obj *o) {
    AudioTimeStamp t;
    if (o->q && !AudioQueueGetCurrentTime(o->q, NULL, &t, NULL) && (t.mFlags & kAudioTimeStampSampleTimeValid)) return (uint32_t)(t.mSampleTime * 1e6 / o->rate_mhz);
    return 0;
}
static void stop_player(struct obj *o) {
    if (o->q) { AudioQueueStop(o->q, true); AudioQueueDispose(o->q, true); }
    for (struct buf *b = o->spare, *n; b; b = n) { n = b->next; free(b); }
}
static void apply_volume_any(struct obj *o) { apply_volume(o); }
#else
// Linux: a thread takes each buffer when its time comes (the length of its frames at the stream's rate)
static void *consumer(void *arg) {
    struct obj *o = arg;
    uint32_t fb = o->channels * (o->container ? o->container : o->bits) / 8; if (!fb) fb = 2;
    for (;;) {
        pthread_mutex_lock(&o->mu);
        while (!o->quit && (o->playstate != 3 || !o->head)) pthread_cond_wait(&o->cv, &o->mu);
        if (o->quit) { pthread_mutex_unlock(&o->mu); return NULL; }
        struct buf *b = o->head; o->head = b->next; if (!o->head) o->tail = NULL;
        pthread_mutex_unlock(&o->mu);
        uint64_t frames = b->n / fb, ns = o->rate_mhz ? frames * 1000000000000ull / o->rate_mhz : 0;
        struct timespec ts = {(time_t)(ns / 1000000000ull), (long)(ns % 1000000000ull)}; nanosleep(&ts, NULL);
        free(b->data); free(b);
        pthread_mutex_lock(&o->mu); if (o->queued > 0) o->queued--; o->played++; o->played_frames += frames; pthread_mutex_unlock(&o->mu);
        run_callback(o);
    }
}
static int start_player(struct obj *o) { if (pthread_create(&o->th, NULL, consumer, o)) return RES; o->has_th = 1; return OK; }
static int play_set(struct obj *o, uint32_t st) {
    pthread_mutex_lock(&o->mu);
    o->playstate = st;
    if (st == 1) { for (struct buf *b = o->head, *n; b; b = n) { n = b->next; free(b->data); free(b); } o->head = o->tail = NULL; o->queued = 0; }
    pthread_cond_broadcast(&o->cv); pthread_mutex_unlock(&o->mu);
    return OK;
}
static int enqueue(struct obj *o, const void *data, uint32_t n) {
    struct buf *b = calloc(1, sizeof *b); b->data = malloc(n); memcpy(b->data, data, n); b->n = n;
    pthread_mutex_lock(&o->mu);
    if (o->tail) o->tail->next = b; else o->head = b;
    o->tail = b; o->queued++;
    pthread_cond_broadcast(&o->cv); pthread_mutex_unlock(&o->mu);
    return OK;
}
static void clear(struct obj *o) {
    pthread_mutex_lock(&o->mu);
    for (struct buf *b = o->head, *n; b; b = n) { n = b->next; free(b->data); free(b); }
    o->head = o->tail = NULL; o->queued = 0;
    pthread_mutex_unlock(&o->mu);
}
static uint32_t position_ms(struct obj *o) { return o->rate_mhz ? (uint32_t)(o->played_frames * 1000000ull / o->rate_mhz) : 0; }
static void stop_player(struct obj *o) {
    if (o->has_th) { pthread_mutex_lock(&o->mu); o->quit = 1; pthread_cond_broadcast(&o->cv); pthread_mutex_unlock(&o->mu); pthread_join(o->th, NULL); }
    clear(o);
}
static void apply_volume_any(struct obj *o) { (void)o; }
#endif

// ---------- SLObjectItf ----------
static void ob_Realize(struct a32ctx *c) {
    struct obj *o = OBJ(c, ARG(0)); if (!o) { RET(PARAM); return; }
    if (o->state == 2) { RET(PRECOND); return; }
    if (o->kind == 3) { int r = start_player(o); if (r) { slog("Realize: the player didn't start", r); RET(r); return; }
                        slog("audio player started, sample rate in mHz", (int)o->rate_mhz); }
    o->state = 2; RET(OK);
}
static void ob_GetState(struct a32ctx *c) { struct obj *o = OBJ(c, ARG(0)); *(uint32_t *)G(ARG(1)) = o ? (uint32_t)o->state : 1; RET(OK); }
static int supported(int id) {
    return id == I_PLAY || id == I_BUFFERQUEUE || id == I_ASBQ || id == I_VOLUME || id == I_CONFIG || id == I_EFFECTSEND ||
           id == I_ENVREVERB || id == I_PRESETREVERB || id == I_PLAYBACKRATE || id == I_OUTPUTMIX || id == I_MUTESOLO ||
           id == I_OBJECT || id == I_ENGINE || id == 25 /* dynamic interface management */;
}
static void ob_GetInterface(struct a32ctx *c) {
    struct obj *o = OBJ(c, ARG(0)); int id = which(c, ARG(1)); uint32_t out = ARG(2), i = 0;
    if (!o) { RET(PARAM); return; }
    if (o->state != 2) { RET(PRECOND); return; }
    if (o->kind == 1 && id == I_ENGINE) i = itf_of(o, W_ENGINE);
    else if (o->kind == 3 && id == I_PLAY) i = itf_of(o, W_PLAY);
    else if (o->kind == 3 && (id == I_BUFFERQUEUE || id == I_ASBQ)) i = itf_of(o, W_BQ);
    else if (o->kind == 3 && id == I_VOLUME) i = itf_of(o, W_VOL);
    else if (o->kind == 3 && id == I_CONFIG) i = itf_of(o, W_CFG);
    else if (id == I_OBJECT) i = itf_of(o, W_OBJ);
    else if (id >= 0 && supported(id) && id != I_ENGINE) i = itf_of(o, W_STUB);
    if (!i) { slog("GetInterface: interface not offered", id); RET(UNSUP); return; }
    *(uint32_t *)G(out) = i; RET(OK);
}
static void ob_Destroy(struct a32ctx *c) {
    struct obj *o = OBJ(c, ARG(0)); if (!o) return;
    if (o->kind == 3) stop_player(o);
    pthread_mutex_lock(&mu); uint32_t k = *(uint32_t *)G(o->g + 4 * W_HOST); if (k && k <= nobj) objs[k - 1] = NULL; pthread_mutex_unlock(&mu);
    *(uint32_t *)G(o->g + 4 * W_HOST) = 0;
    free(o);
}
static void ok(struct a32ctx *c) { RET(OK); }
static void ob_GetPriority(struct a32ctx *c) { if (ARG(1)) *(int32_t *)G(ARG(1)) = 0; if (ARG(2)) *(uint32_t *)G(ARG(2)) = 1; RET(OK); }
// ---------- SLPlayItf ----------
static void pl_SetPlayState(struct a32ctx *c) { struct obj *o = OBJ(c, ARG(0)); RET(o && o->state == 2 ? play_set(o, ARG(1)) : PRECOND); }
static void pl_GetPlayState(struct a32ctx *c) { struct obj *o = OBJ(c, ARG(0)); *(uint32_t *)G(ARG(1)) = o && o->playstate ? o->playstate : 1; RET(OK); }
static void pl_GetDuration(struct a32ctx *c) { *(uint32_t *)G(ARG(1)) = 0xFFFFFFFFu; RET(OK); }
static void pl_GetPosition(struct a32ctx *c) { struct obj *o = OBJ(c, ARG(0)); *(uint32_t *)G(ARG(1)) = o ? position_ms(o) : 0; RET(OK); }
// ---------- SLAndroidSimpleBufferQueueItf / SLBufferQueueItf ----------
static void bq_Enqueue(struct a32ctx *c) {
    struct obj *o = OBJ(c, ARG(0)); uint32_t n = ARG(2);
    if (!o || o->state != 2) { RET(PRECOND); return; }
    if (!n || !ARG(1)) { RET(PARAM); return; }
    RET(enqueue(o, G(ARG(1)), n));
}
static void bq_Clear(struct a32ctx *c) { struct obj *o = OBJ(c, ARG(0)); if (o) clear(o); RET(OK); }
static void bq_GetState(struct a32ctx *c) {
    struct obj *o = OBJ(c, ARG(0)); uint32_t *st = G(ARG(1));
    if (!o) { RET(PARAM); return; }
    pthread_mutex_lock(&o->mu); st[0] = (uint32_t)o->queued; st[1] = o->played; pthread_mutex_unlock(&o->mu); RET(OK);
}
static void bq_RegisterCallback(struct a32ctx *c) {
    struct obj *o = OBJ(c, ARG(0)); if (!o) { RET(PARAM); return; }
    pthread_mutex_lock(&o->mu); o->cb = ARG(1); o->cbctx = ARG(2); pthread_mutex_unlock(&o->mu); RET(OK);
}
// ---------- SLVolumeItf ----------
static void vo_Set(struct a32ctx *c) { struct obj *o = OBJ(c, ARG(0)); if (o) { o->mb = (int16_t)ARG(1); apply_volume_any(o); } RET(OK); }
static void vo_Get(struct a32ctx *c) { struct obj *o = OBJ(c, ARG(0)); *(int16_t *)G(ARG(1)) = o ? o->mb : 0; RET(OK); }
static void vo_Max(struct a32ctx *c) { *(int16_t *)G(ARG(1)) = 0; RET(OK); }
static void vo_SetMute(struct a32ctx *c) { struct obj *o = OBJ(c, ARG(0)); if (o) { o->muted = (int)ARG(1); apply_volume_any(o); } RET(OK); }
static void vo_GetMute(struct a32ctx *c) { struct obj *o = OBJ(c, ARG(0)); *(uint32_t *)G(ARG(1)) = o ? (uint32_t)o->muted : 0; RET(OK); }
// ---------- SLAndroidConfigurationItf ----------
static void cf_Get(struct a32ctx *c) { if (ARG(2) && ARG(3) && *(uint32_t *)G(ARG(2)) >= 4) *(uint32_t *)G(ARG(3)) = 0; RET(OK); }
// ---------- SLEngineItf ----------
static int check_required(struct a32ctx *c, uint32_t n, uint32_t ids, uint32_t req) {
    for (uint32_t i = 0; i < n && ids; i++)
        if (req && *(uint32_t *)G(req + 4 * i) && !supported(which(c, *(uint32_t *)G(ids + 4 * i)))) {
            slog("a required interface isn't offered", which(c, *(uint32_t *)G(ids + 4 * i))); return UNSUP; }
    return OK;
}
static void en_CreateAudioPlayer(struct a32ctx *c) {   // (self, SLObjectItf *out, SLDataSource *src, SLDataSink *snk, n, ids, req)
    uint32_t out = ARG(1), src = ARG(2), n = ARG(4), ids = ARG(5), req = ARG(6);
    if (!out || !src) { RET(PARAM); return; }
    uint32_t *s = G(src); if (!s[0] || !s[1]) { RET(PARAM); return; }
    uint32_t *l = G(s[0]), *p = G(s[1]);
    if (l[0] != 0x800007BDu && l[0] != 6) { slog("CreateAudioPlayer: source isn't a buffer queue", (int)l[0]); RET(UNSUP); return; }
    if (p[0] != 2 && p[0] != 4) { slog("CreateAudioPlayer: format isn't PCM", (int)p[0]); RET(UNSUP); return; }
    int r = check_required(c, n, ids, req); if (r) { RET(r); return; }
    struct obj *o = new_obj(c, 3);
    o->channels = p[1] ? p[1] : 1; o->rate_mhz = p[2]; o->bits = p[3]; o->container = p[4]; o->isfloat = p[0] == 4 && p[7] == 3;
    *(uint32_t *)G(out) = itf_of(o, W_OBJ); RET(OK);
}
static void en_CreateOutputMix(struct a32ctx *c) {     // (self, SLObjectItf *out, n, ids, req)
    int r = check_required(c, ARG(2), ARG(3), ARG(4)); if (r) { RET(r); return; }
    struct obj *o = new_obj(c, 2); *(uint32_t *)G(ARG(1)) = itf_of(o, W_OBJ); RET(OK);
}
static void unsup(struct a32ctx *c) { RET(UNSUP); }
#define EU(k) static void eu##k(struct a32ctx *c) { slog("engine method not offered (0 LED, 1 vibra, 3 recorder, 4 MIDI, 5 listener, 6 3D group...)", k); RET(UNSUP); }
EU(0) EU(1) EU(3) EU(4) EU(5) EU(6) EU(8) EU(9) EU(11) EU(13)
static void en_QueryNum(struct a32ctx *c) { if (ARG(2)) *(uint32_t *)G(ARG(2)) = 0; RET(OK); }
static void en_QueryNumExt(struct a32ctx *c) { if (ARG(1)) *(uint32_t *)G(ARG(1)) = 0; RET(OK); }
static void en_IsExt(struct a32ctx *c) { if (ARG(2)) *(uint32_t *)G(ARG(2)) = 0; RET(OK); }

// ---------- the entry points ----------
static uint32_t table(struct a32ctx *c, const a32_handler *h, int n) {
    uint32_t g = a32_malloc(c, 4u * (uint32_t)n);
    for (int k = 0; k < n; k++) ((uint32_t *)G(g))[k] = a32_thunk(h[k]);
    return g;
}
static void make_tables(struct a32ctx *c) {
    struct a32ctx *mc = c;
    pthread_mutex_lock(&mu); int done = vt[W_OBJ] != 0; pthread_mutex_unlock(&mu);
    if (done) return;
    static const a32_handler obj_h[] = {ob_Realize, ok, ob_GetState, ob_GetInterface, ok, ok, ob_Destroy, ok, ob_GetPriority, ok};
    static const a32_handler eng_h[] = {eu0, eu1, en_CreateAudioPlayer, eu3, eu4, eu5, eu6, en_CreateOutputMix, eu8, eu9,
                                        en_QueryNum, eu11, en_QueryNumExt, eu13, en_IsExt};
    static const a32_handler play_h[] = {pl_SetPlayState, pl_GetPlayState, pl_GetDuration, pl_GetPosition, ok, ok, ok, ok, ok, ok, ok, ok};
    static const a32_handler bq_h[] = {bq_Enqueue, bq_Clear, bq_GetState, bq_RegisterCallback};
    static const a32_handler vol_h[] = {vo_Set, vo_Get, vo_Max, vo_SetMute, vo_GetMute, ok, ok, ok, ok};
    static const a32_handler cfg_h[] = {ok, cf_Get, ok, ok};
    a32_handler stub_h[48]; for (int k = 0; k < 48; k++) stub_h[k] = ok;
    uint32_t t[W_STUB + 1];
    t[W_OBJ] = table(mc, obj_h, 10); t[W_ENGINE] = table(mc, eng_h, 15); t[W_PLAY] = table(mc, play_h, 12);
    t[W_BQ] = table(mc, bq_h, 4); t[W_VOL] = table(mc, vol_h, 9); t[W_CFG] = table(mc, cfg_h, 4); t[W_STUB] = table(mc, stub_h, 48);
    pthread_mutex_lock(&mu); if (!vt[W_OBJ]) memcpy(vt, t, sizeof t); pthread_mutex_unlock(&mu);
}
static void sl_CreateEngine(struct a32ctx *c) {         // (SLObjectItf *out, nopt, opts, n, ids, req)
    make_tables(c);
    int r = check_required(c, ARG(3), ARG(4), ARG(5)); if (r) { RET(r); return; }
    struct obj *o = new_obj(c, 1);
    *(uint32_t *)G(ARG(0)) = itf_of(o, W_OBJ); RET(OK);
}
static void sl_QueryNum(struct a32ctx *c) { *(uint32_t *)G(ARG(0)) = 1; RET(OK); }
static void sl_QuerySupported(struct a32ctx *c) { if (ARG(0)) { RET(PARAM); return; } *(uint32_t *)G(ARG(1)) = iid_block(c, I_ENGINE); RET(OK); }

void a32_sles_bind(void) {
    a32_bind("slCreateEngine", sl_CreateEngine);
    a32_bind("slQueryNumSupportedEngineInterfaces", sl_QueryNum);
    a32_bind("slQuerySupportedEngineInterfaces", sl_QuerySupported);
}
