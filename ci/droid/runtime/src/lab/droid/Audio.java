package lab.droid;

/** Sound for the Android-lite runtime: raw PCM streams (android.media.AudioTrack) and file/stream playback (android.media.MediaPlayer). */
public interface Audio {
    /** a PCM stream: samples are floats in [-1, 1], interleaved by channel */
    interface Pcm {
        void play();
        void pause();
        void flush();
        /** queue frames; blocks while more than the buffer is waiting (as AudioTrack's blocking write does) */
        int write(float[] interleaved, int frames);
        /** frames that can be queued now without blocking (AudioTrack's non-blocking writes take only this many) */
        int space();
        /** frames played since the stream was made */
        long framesPlayed();
        void setVolume(float v);
        void release();
    }
    Pcm openPcm(int sampleRate, int channels, int bufferFrames);

    /** a player for a file path or an http(s) URL */
    interface Player {
        /** load the media; calls ready (or failed with a message) on the main thread */
        void prepare(Runnable ready, Failure failed);
        void play();
        void pause();
        void seek(int ms);
        int position();
        /** -1 while unknown (live streams) */
        int duration();
        boolean playing();
        void setVolume(float v);
        void setLooping(boolean on);
        void setSpeed(float s);
        void onEnd(Runnable r);
        /** show the picture of a video in this sink (null: sound only) */
        void setVideo(Av.Sink s);
        /** {width, height} of the video once known, else null (sound only, or not loaded yet) */
        int[] videoSize();
        void release();
    }
    interface Failure { void failed(String why); }
    Player openPlayer(String pathOrUrl);
    /** a local file's length in ms from the platform's media framework, or -1 when it can't tell (callers then read MP3 frames) */
    int fileDuration(String path);

    /** the microphone, for android.media.AudioRecord: float samples in [-1, 1], interleaved, at the asked rate */
    interface Mic {
        /** false when there is no microphone or the person said no (iPhone asks the first time) */
        boolean start();
        void stop();
        /** up to frames frames into out; blocking waits for at least one; 0 when stopped */
        int read(float[] out, int frames, boolean blocking);
        void release();
    }
    Mic openMic(int sampleRate, int channels);
    /** the microphone into a compressed file (AAC: .m4a, .mp4, .3gp, .aac), for android.media.MediaRecorder */
    interface Recorder {
        boolean start();
        void pause();
        void resume();
        void stop();
        /** loudest sample since the last call, 0..32767 */
        int maxAmplitude();
        void release();
    }
    Recorder openRecorder(String path, int sampleRate, int channels, int bitRate);

    /** text to speech, for android.speech.tts.TextToSpeech */
    interface Speech {
        interface Events { void started(String id); void done(String id); void stopped(String id); }
        /** queue one utterance; lang is a BCP-47 tag ("en-GB") or null for the phone's own; rate and pitch 1 = normal, volume 0..1 */
        void speak(String text, String lang, float rate, float pitch, float volume, String id, Events ev);
        /** stop now and drop the queue; each dropped utterance is reported stopped */
        void stop();
        boolean speaking();
        /** languages that have a voice, as BCP-47 tags */
        String[] languages();
    }
    Speech speech();

    /** a decoder for compressed audio packets (MP3, AAC...), for android.media.MediaCodec */
    interface Decoder {
        /** decode one packet into interleaved 16-bit PCM; may return no frames while the decoder primes */
        short[] decode(byte[] packet, int off, int len);
        int sampleRate();
        int channels();
        void reset();
        void release();
    }
    /** mime: audio/mpeg, audio/mp4a-latm, audio/flac, audio/opus; csd: codec-specific data (AAC AudioSpecificConfig), or null. Null when the platform can't decode it. */
    Decoder openDecoder(String mime, int sampleRate, int channels, byte[] csd);
}
