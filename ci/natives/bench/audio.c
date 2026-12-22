/* The bench's silent speaker: Apple's AudioQueue for the shim's own sound files. Each queue has a thread that takes a
   buffer, waits as long as it would play, notes the loudest sample, and hands the buffer back. */
#include <AudioToolbox/AudioToolbox.h>
#include <math.h>
#include <pthread.h>
#include <stdio.h>
#include <stdlib.h>
#include <string.h>
#include <time.h>
struct bench_queue { AudioStreamBasicDescription f; AudioQueueOutputCallback cb; void *user; AudioQueueBufferRef head, tail, all[64]; int nall, running, gone; double played; float peak; int told; pthread_mutex_t mu; pthread_cond_t cv; pthread_t th; };
static float loudest(struct bench_queue *q, AudioQueueBufferRef b) {
  float m = 0; if (q->f.mFormatFlags & kAudioFormatFlagIsFloat) { const float *s = b->mAudioData; for (UInt32 i = 0; i < b->mAudioDataByteSize / 4; i++) { float v = fabsf(s[i]); if (v > m) m = v; } }
  else if (q->f.mBitsPerChannel == 16) { const int16_t *s = b->mAudioData; for (UInt32 i = 0; i < b->mAudioDataByteSize / 2; i++) { float v = fabsf(s[i] / 32768.f); if (v > m) m = v; } }
  return m; }
static void *play(void *p) {
  struct bench_queue *q = p; pthread_setname_np(pthread_self(), "bench speaker"); struct timespec due; clock_gettime(CLOCK_MONOTONIC, &due);
  pthread_mutex_lock(&q->mu);
  for (;;) {
    if (q->gone) break;
    if (!q->running || !q->head) { pthread_cond_wait(&q->cv, &q->mu); clock_gettime(CLOCK_MONOTONIC, &due); continue; }
    AudioQueueBufferRef b = q->head; q->head = b->next; if (!q->head) q->tail = NULL; double n = q->f.mBytesPerFrame ? (double)b->mAudioDataByteSize / q->f.mBytesPerFrame : 0; pthread_mutex_unlock(&q->mu);
    float l = loudest(q, b); if (l > q->peak) q->peak = l;
    if (!q->told && l > 0.001f) { q->told = 1; fprintf(stderr, "bench: sound: the app plays (%.0f Hz, %u channel%s)\n", q->f.mSampleRate, q->f.mChannelsPerFrame, q->f.mChannelsPerFrame == 1 ? "" : "s"); }
    long ns = (long)(n / (q->f.mSampleRate > 0 ? q->f.mSampleRate : 48000) * 1e9); due.tv_nsec += ns % 1000000000; due.tv_sec += ns / 1000000000; if (due.tv_nsec >= 1000000000) { due.tv_nsec -= 1000000000; due.tv_sec++; }
    clock_nanosleep(CLOCK_MONOTONIC, TIMER_ABSTIME, &due, NULL);
    pthread_mutex_lock(&q->mu); q->played += n; int go = !q->gone; pthread_mutex_unlock(&q->mu); if (go) q->cb(q->user, q, b); pthread_mutex_lock(&q->mu);
  }
  pthread_mutex_unlock(&q->mu); return NULL; }
OSStatus AudioQueueNewOutput(const AudioStreamBasicDescription *f, AudioQueueOutputCallback cb, void *user, void *loop, void *mode, UInt32 flags, AudioQueueRef *out) {
  struct bench_queue *q = calloc(1, sizeof *q); q->f = *f; q->cb = cb; q->user = user; pthread_mutex_init(&q->mu, NULL); pthread_cond_init(&q->cv, NULL); pthread_create(&q->th, NULL, play, q); *out = q; return 0; }
OSStatus AudioQueueAllocateBuffer(AudioQueueRef q, UInt32 bytes, AudioQueueBufferRef *out) { AudioQueueBufferRef b = calloc(1, sizeof *b); b->mAudioData = calloc(1, bytes + 16); b->mAudioDataBytesCapacity = bytes; if (q->nall < 64) q->all[q->nall++] = b; *out = b; return 0; }
OSStatus AudioQueueEnqueueBuffer(AudioQueueRef q, AudioQueueBufferRef b, UInt32 n, const void *d) { (void)n; (void)d; pthread_mutex_lock(&q->mu); b->next = NULL; if (q->tail) q->tail->next = b; else q->head = b; q->tail = b; pthread_cond_broadcast(&q->cv); pthread_mutex_unlock(&q->mu); return 0; }
static OSStatus set(AudioQueueRef q, int on) { pthread_mutex_lock(&q->mu); q->running = on; pthread_cond_broadcast(&q->cv); pthread_mutex_unlock(&q->mu); return 0; }
OSStatus AudioQueueStart(AudioQueueRef q, const AudioTimeStamp *t) { (void)t; return set(q, 1); }
OSStatus AudioQueuePause(AudioQueueRef q) { return set(q, 0); }
OSStatus AudioQueueReset(AudioQueueRef q) { pthread_mutex_lock(&q->mu); q->head = q->tail = NULL; pthread_mutex_unlock(&q->mu); return 0; }
OSStatus AudioQueueStop(AudioQueueRef q, Boolean now) { set(q, 0); if (now) { pthread_mutex_lock(&q->mu); q->head = q->tail = NULL; q->played = 0; pthread_mutex_unlock(&q->mu); } return 0; }
OSStatus AudioQueueDispose(AudioQueueRef q, Boolean now) { (void)now; pthread_mutex_lock(&q->mu); q->gone = 1; pthread_cond_broadcast(&q->cv); pthread_mutex_unlock(&q->mu); if (!pthread_equal(q->th, pthread_self())) { pthread_join(q->th, NULL); for (int i = 0; i < q->nall; i++) { free(q->all[i]->mAudioData); free(q->all[i]); } free(q); } else pthread_detach(q->th); return 0; }
OSStatus AudioQueueSetParameter(AudioQueueRef q, UInt32 id, Float32 v) { (void)q; (void)id; (void)v; return 0; }
OSStatus AudioQueueGetCurrentTime(AudioQueueRef q, void *timeline, AudioTimeStamp *t, Boolean *gap) { (void)timeline; pthread_mutex_lock(&q->mu); if (t) { memset(t, 0, sizeof *t); t->mSampleTime = q->played; t->mFlags = kAudioTimeStampSampleTimeValid; } int r = q->running; pthread_mutex_unlock(&q->mu); if (gap) *gap = 0; return r ? 0 : -66671; }
