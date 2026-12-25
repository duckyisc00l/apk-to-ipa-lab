// a32 test set 11 (guest side): OpenSL ES as Unity and FMOD use it: libOpenSLES.so opened with dlopen, an engine,
// an output mix and a PCM player on an Android simple buffer queue, fed again from its own callback.
typedef unsigned u32; typedef const void *IID;
void *dlopen(const char *, int); void *dlsym(void *, const char *); int usleep(u32);
extern IID SL_IID_ENGINE;                          // imported directly, as when linked against libOpenSLES
typedef const struct ObjItf_ *const *Obj;
struct ObjItf_ { u32 (*Realize)(Obj, u32); u32 (*Resume)(Obj, u32); u32 (*GetState)(Obj, u32 *); u32 (*GetInterface)(Obj, IID, void *);
                 void *r1, *r2; void (*Destroy)(Obj); };
typedef const struct EngItf_ *const *Eng;
struct EngItf_ { void *a, *b; u32 (*CreateAudioPlayer)(Eng, Obj *, void *, void *, u32, const IID *, const u32 *); void *c, *d, *e, *f;
                 u32 (*CreateOutputMix)(Eng, Obj *, u32, const IID *, const u32 *); };
typedef const struct PlayItf_ *const *Play;
struct PlayItf_ { u32 (*SetPlayState)(Play, u32); u32 (*GetPlayState)(Play, u32 *); u32 (*GetDuration)(Play, u32 *); u32 (*GetPosition)(Play, u32 *); };
typedef const struct BqItf_ *const *Bq;
struct BqItf_ { u32 (*Enqueue)(Bq, const void *, u32); u32 (*Clear)(Bq); u32 (*GetState)(Bq, u32 *); u32 (*RegisterCallback)(Bq, void (*)(Bq, void *), void *); };
typedef const struct VolItf_ *const *Vol;
struct VolItf_ { u32 (*SetVolumeLevel)(Vol, short); u32 (*GetVolumeLevel)(Vol, short *); };
static short pcm[2][441 * 2];
static volatile int played;
static void refill(Bq bq, void *ctx) {             // runs on the audio thread
    int *n = ctx; (*n)++; played++;
    if (*n < 8) (*bq)->Enqueue(bq, pcm[*n & 1], sizeof pcm[0]);
}
int sound(void) {
    void *h = dlopen("libOpenSLES.so", 0); if (!h) return -1;
    u32 (*create)(Obj *, u32, const void *, u32, const IID *, const u32 *) = dlsym(h, "slCreateEngine"); if (!create) return -2;
    IID *iidE = dlsym(h, "SL_IID_ENGINE"), *iidP = dlsym(h, "SL_IID_PLAY"), *iidB = dlsym(h, "SL_IID_ANDROIDSIMPLEBUFFERQUEUE"), *iidV = dlsym(h, "SL_IID_VOLUME");
    if (!iidE || !iidP || !iidB || !iidV) return -3;
    if (*iidE != SL_IID_ENGINE) return -4;          // dlsym and the direct import agree
    Obj eo; if (create(&eo, 0, 0, 0, 0, 0) || (*eo)->Realize(eo, 0)) return -5;
    Eng e; if ((*eo)->GetInterface(eo, *iidE, &e)) return -6;
    Obj mix; if ((*e)->CreateOutputMix(e, &mix, 0, 0, 0) || (*mix)->Realize(mix, 0)) return -7;
    u32 loc[2] = {0x800007BD, 2}, fmt[7] = {2, 2, 44100000, 16, 16, 3, 2};
    void *src[2] = {loc, fmt}; u32 mloc[2] = {4, (u32)mix}; void *snk[2] = {mloc, 0};
    IID ids[2] = {*iidB, *iidV}; u32 req[2] = {1, 1};
    Obj po; if ((*e)->CreateAudioPlayer(e, &po, src, snk, 2, ids, req) || (*po)->Realize(po, 0)) return -8;
    Play p; Bq bq; Vol v;
    if ((*po)->GetInterface(po, *iidP, &p) || (*po)->GetInterface(po, *iidB, &bq) || (*po)->GetInterface(po, *iidV, &v)) return -9;
    (*v)->SetVolumeLevel(v, -600); short lv; (*v)->GetVolumeLevel(v, &lv);
    static int count; (*bq)->RegisterCallback(bq, refill, &count);
    (*bq)->Enqueue(bq, pcm[0], sizeof pcm[0]); (*bq)->Enqueue(bq, pcm[1], sizeof pcm[1]);
    if ((*p)->SetPlayState(p, 3)) return -10;
    for (int i = 0; i < 400 && played < 9; i++) usleep(5000);
    u32 st; (*p)->GetPlayState(p, &st);
    u32 ms; (*p)->GetPosition(p, &ms);
    u32 q[2]; (*bq)->GetState(bq, q);
    (*p)->SetPlayState(p, 1);
    (*po)->Destroy(po); (*mix)->Destroy(mix); (*eo)->Destroy(eo);
    return played * 1000 + (st == 3) * 100 + (lv == -600) * 10 + (q[0] == 0 && q[1] == 9 && ms >= 80);
}
