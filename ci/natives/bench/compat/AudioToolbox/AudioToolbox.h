/* Apple's AudioQueue as far as the shim's sound files use it (../../../lx/shim/lx_aaudio.c, lx_sles.c), played into a
   silent speaker that takes sound at the speed a real one does (../../audio.c). */
#pragma once
#include <stdint.h>
#include <stddef.h>
#include <stdbool.h>
typedef int32_t OSStatus; typedef double Float64; typedef float Float32; typedef uint32_t UInt32; typedef unsigned char Boolean;
typedef struct { Float64 mSampleRate; UInt32 mFormatID, mFormatFlags, mBytesPerPacket, mFramesPerPacket, mBytesPerFrame, mChannelsPerFrame, mBitsPerChannel, mReserved; } AudioStreamBasicDescription;
typedef struct AudioQueueBuffer { UInt32 mAudioDataBytesCapacity; void *mAudioData; UInt32 mAudioDataByteSize; void *mUserData; struct AudioQueueBuffer *next; } AudioQueueBuffer, *AudioQueueBufferRef;
typedef struct bench_queue *AudioQueueRef;
typedef void (*AudioQueueOutputCallback)(void *user, AudioQueueRef q, AudioQueueBufferRef b);
typedef struct { Float64 mSampleTime; uint64_t mHostTime; Float64 mRateScalar; uint64_t mWordClockTime; char mSMPTETime[24]; UInt32 mFlags, mReserved; } AudioTimeStamp;
enum { kAudioFormatLinearPCM = 'lpcm', kAudioFormatFlagIsFloat = 1, kAudioFormatFlagIsSignedInteger = 4, kAudioFormatFlagIsPacked = 8, kAudioQueueParam_Volume = 1, kAudioTimeStampSampleTimeValid = 1 };
OSStatus AudioQueueNewOutput(const AudioStreamBasicDescription *f, AudioQueueOutputCallback cb, void *user, void *loop, void *mode, UInt32 flags, AudioQueueRef *out);
OSStatus AudioQueueAllocateBuffer(AudioQueueRef q, UInt32 bytes, AudioQueueBufferRef *out);
OSStatus AudioQueueEnqueueBuffer(AudioQueueRef q, AudioQueueBufferRef b, UInt32 n, const void *d);
OSStatus AudioQueueStart(AudioQueueRef q, const AudioTimeStamp *t);
OSStatus AudioQueuePause(AudioQueueRef q);
OSStatus AudioQueueReset(AudioQueueRef q);
OSStatus AudioQueueStop(AudioQueueRef q, Boolean now);
OSStatus AudioQueueDispose(AudioQueueRef q, Boolean now);
OSStatus AudioQueueSetParameter(AudioQueueRef q, UInt32 id, Float32 v);
OSStatus AudioQueueGetCurrentTime(AudioQueueRef q, void *timeline, AudioTimeStamp *t, Boolean *gap);
