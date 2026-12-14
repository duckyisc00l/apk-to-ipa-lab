// lx shim: AAudio (Android's newer audio API, used directly and through Google's Oboe library) on Apple's AudioQueue.
// Output streams only, in both styles: a data callback that the system calls for more frames, or blocking writes.
// Input (recording) streams report "unavailable", and Oboe then falls back to OpenSL ES, which lx_sles.c covers.
#include "lx_shim.h"
#include <AudioToolbox/AudioToolbox.h>
#include <pthread.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>

enum { OK = 0, E_ILLEGAL_ARG = -898, E_INTERNAL = -896, E_INVALID_STATE = -895, E_UNIMPLEMENTED = -890, E_UNAVAILABLE = -889 };
enum { F_I16 = 1, F_F32 = 2, F_I24 = 3, F_I32 = 4 };
enum { S_OPEN = 2, S_STARTING = 3, S_STARTED = 4, S_PAUSING = 5, S_PAUSED = 6, S_FLUSHING = 7, S_FLUSHED = 8, S_STOPPING = 9,
       S_STOPPED = 10, S_CLOSING = 11, S_CLOSED = 12, S_DISCONNECTED = 13 };
#define NBUF 3

typedef int (*data_cb)(void *stream, void *user, void *data, int32_t frames);
typedef void (*err_cb)(void *stream, void *user, int32_t err);
struct builder { int rate, channels, format, direction, perf, sharing, frames_per_cb, capacity; data_cb dcb; void *duser; err_cb ecb; void *euser; };
struct stream {
  struct builder b; AudioQueueRef q; AudioQueueBufferRef bufs[NBUF]; uint32_t bytes_per_frame, frames_per_buf;
  int state; int64_t written, played;
  pthread_mutex_t mu; pthread_cond_t cv; AudioQueueBufferRef free_[NBUF]; int nfree;
};

LXS(int, AAudio_createStreamBuilder, struct builder **out) {
  struct builder *b = calloc(1, sizeof *b); if (!b) return E_INTERNAL;
  b->rate = 0; b->channels = 0; b->format = 0; b->perf = 10; *out = b; return OK;
}
LXS(int, AAudioStreamBuilder_delete, struct builder *b) { free(b); return OK; }
LXS(void, AAudioStreamBuilder_setSampleRate, struct builder *b, int v) { b->rate = v; }
LXS(void, AAudioStreamBuilder_setChannelCount, struct builder *b, int v) { b->channels = v; }
LXS(void, AAudioStreamBuilder_setSamplesPerFrame, struct builder *b, int v) { b->channels = v; }
LXS(void, AAudioStreamBuilder_setFormat, struct builder *b, int v) { b->format = v; }
LXS(void, AAudioStreamBuilder_setDirection, struct builder *b, int v) { b->direction = v; }
LXS(void, AAudioStreamBuilder_setPerformanceMode, struct builder *b, int v) { b->perf = v; }
LXS(void, AAudioStreamBuilder_setSharingMode, struct builder *b, int v) { b->sharing = v; }
LXS(void, AAudioStreamBuilder_setFramesPerDataCallback, struct builder *b, int v) { b->frames_per_cb = v; }
LXS(void, AAudioStreamBuilder_setBufferCapacityInFrames, struct builder *b, int v) { b->capacity = v; }
LXS(void, AAudioStreamBuilder_setDataCallback, struct builder *b, data_cb cb, void *u) { b->dcb = cb; b->duser = u; }
LXS(void, AAudioStreamBuilder_setErrorCallback, struct builder *b, err_cb cb, void *u) { b->ecb = cb; b->euser = u; }
// settings that change nothing on iOS
LXS(void, AAudioStreamBuilder_setDeviceId, struct builder *b, int v) { (void)b; (void)v; }
LXS(void, AAudioStreamBuilder_setUsage, struct builder *b, int v) { (void)b; (void)v; }
LXS(void, AAudioStreamBuilder_setContentType, struct builder *b, int v) { (void)b; (void)v; }
LXS(void, AAudioStreamBuilder_setInputPreset, struct builder *b, int v) { (void)b; (void)v; }
LXS(void, AAudioStreamBuilder_setSessionId, struct builder *b, int v) { (void)b; (void)v; }
LXS(void, AAudioStreamBuilder_setAllowedCapturePolicy, struct builder *b, int v) { (void)b; (void)v; }
LXS(void, AAudioStreamBuilder_setPrivacySensitive, struct builder *b, int v) { (void)b; (void)v; }
LXS(void, AAudioStreamBuilder_setChannelMask, struct builder *b, uint32_t m) { b->channels = __builtin_popcount(m); }
LXS(void, AAudioStreamBuilder_setAttributionTag, struct builder *b, const char *t) { (void)b; (void)t; }
LXS(void, AAudioStreamBuilder_setPackageName, struct builder *b, const char *t) { (void)b; (void)t; }
LXS(void, AAudioStreamBuilder_setIsContentSpatialized, struct builder *b, int v) { (void)b; (void)v; }
LXS(void, AAudioStreamBuilder_setSpatializationBehavior, struct builder *b, int v) { (void)b; (void)v; }

static void out_cb(void *ud, AudioQueueRef q, AudioQueueBufferRef buf) {
  struct stream *s = ud;
  if (s->b.dcb) {   // callback style: ask the app for the next frames and queue them straight back
    if (s->state != S_STARTED) { memset(buf->mAudioData, 0, buf->mAudioDataBytesCapacity); }
    else {
      int r = s->b.dcb(s, s->b.duser, buf->mAudioData, (int32_t)s->frames_per_buf);
      if (r != 0) { s->state = S_STOPPING; AudioQueueStop(q, false); s->state = S_STOPPED; return; }   // STOP
    }
    buf->mAudioDataByteSize = s->frames_per_buf * s->bytes_per_frame;
    pthread_mutex_lock(&s->mu); s->played += s->frames_per_buf; s->written += s->frames_per_buf; pthread_mutex_unlock(&s->mu);
    AudioQueueEnqueueBuffer(q, buf, 0, NULL);
    return;
  }
  pthread_mutex_lock(&s->mu);   // write style: the buffer is free again
  s->played += buf->mAudioDataByteSize / s->bytes_per_frame;
  s->free_[s->nfree++] = buf;
  pthread_cond_broadcast(&s->cv);
  pthread_mutex_unlock(&s->mu);
}

LXS(int, AAudioStreamBuilder_openStream, struct builder *b, struct stream **out) {
  if (b->direction == 1) return E_UNAVAILABLE;   // INPUT: not supported here
  struct stream *s = calloc(1, sizeof *s); if (!s) return E_INTERNAL;
  s->b = *b;
  if (!s->b.rate) s->b.rate = 48000; if (!s->b.channels) s->b.channels = 2; if (!s->b.format) s->b.format = F_F32;
  int bits = s->b.format == F_I16 ? 16 : s->b.format == F_I24 ? 24 : 32;
  AudioStreamBasicDescription f = {0};
  f.mSampleRate = s->b.rate; f.mFormatID = kAudioFormatLinearPCM; f.mChannelsPerFrame = s->b.channels; f.mBitsPerChannel = bits;
  f.mFormatFlags = (s->b.format == F_F32 ? kAudioFormatFlagIsFloat : kAudioFormatFlagIsSignedInteger) | kAudioFormatFlagIsPacked;
  f.mBytesPerFrame = f.mBytesPerPacket = s->b.channels * bits / 8; f.mFramesPerPacket = 1;
  s->bytes_per_frame = f.mBytesPerFrame;
  // low latency: about 5 ms per buffer; otherwise about 20 ms
  s->frames_per_buf = s->b.frames_per_cb > 0 ? (uint32_t)s->b.frames_per_cb : (uint32_t)(s->b.rate / (s->b.perf == 12 ? 200 : 50));
  if (AudioQueueNewOutput(&f, out_cb, s, NULL, NULL, 0, &s->q)) { free(s); return E_UNAVAILABLE; }
  pthread_mutex_init(&s->mu, NULL); pthread_cond_init(&s->cv, NULL);
  for (int i = 0; i < NBUF; i++) {
    if (AudioQueueAllocateBuffer(s->q, s->frames_per_buf * s->bytes_per_frame, &s->bufs[i])) { AudioQueueDispose(s->q, true); free(s); return E_INTERNAL; }
    s->free_[s->nfree++] = s->bufs[i];
  }
  s->state = S_OPEN; *out = s; return OK;
}
LXS(int, AAudioStream_requestStart, struct stream *s) {
  if (s->b.dcb) {   // prime every buffer through the callback before the queue starts
    s->state = S_STARTED;
    pthread_mutex_lock(&s->mu); int n = s->nfree; s->nfree = 0; pthread_mutex_unlock(&s->mu);
    for (int i = 0; i < n; i++) out_cb(s, s->q, s->free_[i]);
    if (s->state != S_STARTED) return OK;
  }
  if (AudioQueueStart(s->q, NULL)) return E_INTERNAL;
  s->state = S_STARTED; return OK;
}
LXS(int, AAudioStream_requestPause, struct stream *s) { AudioQueuePause(s->q); s->state = S_PAUSED; return OK; }
LXS(int, AAudioStream_requestFlush, struct stream *s) { AudioQueueReset(s->q); s->state = S_FLUSHED; return OK; }
LXS(int, AAudioStream_requestStop, struct stream *s) { s->state = S_STOPPING; AudioQueueStop(s->q, true); s->state = S_STOPPED; return OK; }
LXS(int, AAudioStream_close, struct stream *s) {
  s->state = S_CLOSING; AudioQueueStop(s->q, true); AudioQueueDispose(s->q, true);
  pthread_mutex_destroy(&s->mu); pthread_cond_destroy(&s->cv); free(s); return OK;
}
LXS(int, AAudioStream_release, struct stream *s) { (void)s; return OK; }
LXS(int, AAudioStream_getState, struct stream *s) { return s->state; }
LXS(int, AAudioStream_waitForStateChange, struct stream *s, int from, int *next, int64_t timeout_ns) {
  (void)timeout_ns; if (next) *next = s->state; return s->state == from ? OK : OK;
}
// blocking write: copy into free buffers and queue them, waiting up to the timeout for one to come back
LXS(int32_t, AAudioStream_write, struct stream *s, const void *data, int32_t frames, int64_t timeout_ns) {
  if (s->b.dcb) return E_INVALID_STATE;
  const char *p = data; int32_t done = 0;
  struct timespec until; clock_gettime(CLOCK_REALTIME, &until);
  until.tv_sec += timeout_ns / 1000000000; until.tv_nsec += timeout_ns % 1000000000; if (until.tv_nsec >= 1000000000) { until.tv_sec++; until.tv_nsec -= 1000000000; }
  while (done < frames) {
    pthread_mutex_lock(&s->mu);
    while (!s->nfree) {
      if (timeout_ns <= 0 || pthread_cond_timedwait(&s->cv, &s->mu, &until)) { pthread_mutex_unlock(&s->mu); return done; }
    }
    AudioQueueBufferRef b = s->free_[--s->nfree];
    pthread_mutex_unlock(&s->mu);
    uint32_t n = (uint32_t)(frames - done); if (n > s->frames_per_buf) n = s->frames_per_buf;
    memcpy(b->mAudioData, p + (size_t)done * s->bytes_per_frame, n * s->bytes_per_frame);
    b->mAudioDataByteSize = n * s->bytes_per_frame;
    if (AudioQueueEnqueueBuffer(s->q, b, 0, NULL)) { pthread_mutex_lock(&s->mu); s->free_[s->nfree++] = b; pthread_mutex_unlock(&s->mu); return done ? done : E_INTERNAL; }
    pthread_mutex_lock(&s->mu); s->written += n; pthread_mutex_unlock(&s->mu);
    done += (int32_t)n;
  }
  return done;
}
LXS(int32_t, AAudioStream_read, struct stream *s, void *d, int32_t n, int64_t t) { (void)s; (void)d; (void)n; (void)t; return E_UNIMPLEMENTED; }
LXS(int32_t, AAudioStream_getSampleRate, struct stream *s) { return s->b.rate; }
LXS(int32_t, AAudioStream_getChannelCount, struct stream *s) { return s->b.channels; }
LXS(int32_t, AAudioStream_getSamplesPerFrame, struct stream *s) { return s->b.channels; }
LXS(int32_t, AAudioStream_getFormat, struct stream *s) { return s->b.format; }
LXS(int32_t, AAudioStream_getDirection, struct stream *s) { (void)s; return 0; }
LXS(int32_t, AAudioStream_getPerformanceMode, struct stream *s) { return s->b.perf; }
LXS(int32_t, AAudioStream_getSharingMode, struct stream *s) { (void)s; return 1; }   // SHARED
LXS(int32_t, AAudioStream_getDeviceId, struct stream *s) { (void)s; return 0; }
LXS(int32_t, AAudioStream_getSessionId, struct stream *s) { (void)s; return -1; }
LXS(int32_t, AAudioStream_getUsage, struct stream *s) { (void)s; return 1; }
LXS(int32_t, AAudioStream_getContentType, struct stream *s) { (void)s; return 2; }
LXS(int32_t, AAudioStream_getFramesPerBurst, struct stream *s) { return (int32_t)s->frames_per_buf; }
LXS(int32_t, AAudioStream_getFramesPerDataCallback, struct stream *s) { return s->b.dcb ? (int32_t)s->frames_per_buf : 0; }
LXS(int32_t, AAudioStream_getBufferSizeInFrames, struct stream *s) { return (int32_t)(s->frames_per_buf * NBUF); }
LXS(int32_t, AAudioStream_getBufferCapacityInFrames, struct stream *s) { return (int32_t)(s->frames_per_buf * NBUF); }
LXS(int32_t, AAudioStream_setBufferSizeInFrames, struct stream *s, int32_t n) { (void)n; return (int32_t)(s->frames_per_buf * NBUF); }
LXS(int32_t, AAudioStream_getXRunCount, struct stream *s) { (void)s; return 0; }
LXS(int64_t, AAudioStream_getFramesWritten, struct stream *s) { pthread_mutex_lock(&s->mu); int64_t v = s->written; pthread_mutex_unlock(&s->mu); return v; }
LXS(int64_t, AAudioStream_getFramesRead, struct stream *s) { pthread_mutex_lock(&s->mu); int64_t v = s->played; pthread_mutex_unlock(&s->mu); return v; }
LXS(int, AAudioStream_getTimestamp, struct stream *s, int clock, int64_t *frame, int64_t *ns) {
  (void)clock; if (s->state != S_STARTED) return E_INVALID_STATE;
  struct timespec t; clock_gettime(CLOCK_MONOTONIC, &t);
  *frame = lxs_AAudioStream_getFramesRead(s); *ns = (int64_t)t.tv_sec * 1000000000 + t.tv_nsec; return OK;
}
LXS(const char *, AAudio_convertResultToText, int r) {
  switch (r) {
    case OK: return "AAUDIO_OK"; case E_ILLEGAL_ARG: return "AAUDIO_ERROR_ILLEGAL_ARGUMENT"; case E_INTERNAL: return "AAUDIO_ERROR_INTERNAL";
    case E_INVALID_STATE: return "AAUDIO_ERROR_INVALID_STATE"; case E_UNAVAILABLE: return "AAUDIO_ERROR_UNAVAILABLE";
    case E_UNIMPLEMENTED: return "AAUDIO_ERROR_UNIMPLEMENTED";
  }
  return "AAUDIO_ERROR_BASE";
}
LXS(const char *, AAudio_convertStreamStateToText, int s) {
  static const char *n[] = { "UNINITIALIZED", "UNKNOWN", "OPEN", "STARTING", "STARTED", "PAUSING", "PAUSED", "FLUSHING", "FLUSHED",
                             "STOPPING", "STOPPED", "CLOSING", "CLOSED", "DISCONNECTED" };
  return s >= 0 && s <= 13 ? n[s] : "UNKNOWN";
}
