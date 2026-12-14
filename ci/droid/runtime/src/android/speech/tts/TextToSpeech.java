package android.speech.tts;

import android.content.Context;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import lab.droid.Audio;
import lab.droid.Droid;

/** Android's text to speech, spoken by the phone's own voices (AVSpeechSynthesizer on iPhone) */
public class TextToSpeech {
    public static final int SUCCESS = 0, ERROR = -1, STOPPED = -2;
    public static final int ERROR_SYNTHESIS = -3, ERROR_SERVICE = -4, ERROR_OUTPUT = -5, ERROR_NETWORK = -6, ERROR_NETWORK_TIMEOUT = -7,
        ERROR_INVALID_REQUEST = -8, ERROR_NOT_INSTALLED_YET = -9;
    public static final int QUEUE_FLUSH = 0, QUEUE_ADD = 1;
    public static final int LANG_COUNTRY_VAR_AVAILABLE = 2, LANG_COUNTRY_AVAILABLE = 1, LANG_AVAILABLE = 0, LANG_MISSING_DATA = -1, LANG_NOT_SUPPORTED = -2;
    public static final String ACTION_TTS_QUEUE_PROCESSING_COMPLETED = "android.speech.tts.TTS_QUEUE_PROCESSING_COMPLETED";

    public interface OnInitListener { void onInit(int status); }
    @Deprecated public interface OnUtteranceCompletedListener { void onUtteranceCompleted(String utteranceId); }

    public static class Engine {
        public static final int DEFAULT_RATE = 100, DEFAULT_PITCH = 100, DEFAULT_STREAM = 3;
        public static final float DEFAULT_VOLUME = 1.0f, DEFAULT_PAN = 0.0f;
        public static final String ACTION_CHECK_TTS_DATA = "android.speech.tts.engine.CHECK_TTS_DATA",
            ACTION_INSTALL_TTS_DATA = "android.speech.tts.engine.INSTALL_TTS_DATA",
            ACTION_GET_SAMPLE_TEXT = "android.speech.tts.engine.GET_SAMPLE_TEXT",
            INTENT_ACTION_TTS_SERVICE = "android.intent.action.TTS_SERVICE",
            SERVICE_META_DATA = "android.speech.tts",
            EXTRA_AVAILABLE_VOICES = "availableVoices", EXTRA_UNAVAILABLE_VOICES = "unavailableVoices", EXTRA_CHECK_VOICE_DATA_FOR = "checkVoiceDataFor",
            EXTRA_SAMPLE_TEXT = "sampleText",
            KEY_PARAM_UTTERANCE_ID = "utteranceId", KEY_PARAM_VOLUME = "volume", KEY_PARAM_PAN = "pan", KEY_PARAM_STREAM = "streamType",
            KEY_PARAM_SESSION_ID = "sessionId", KEY_FEATURE_NETWORK_SYNTHESIS = "networkTts", KEY_FEATURE_EMBEDDED_SYNTHESIS = "embeddedTts",
            KEY_FEATURE_NOT_INSTALLED = "notInstalled", KEY_FEATURE_NETWORK_TIMEOUT_MS = "networkTimeoutMs", KEY_FEATURE_NETWORK_RETRIES_COUNT = "networkRetriesCount";
        public static final int CHECK_VOICE_DATA_PASS = 1, CHECK_VOICE_DATA_FAIL = 0, CHECK_VOICE_DATA_BAD_DATA = -1, CHECK_VOICE_DATA_MISSING_DATA = -2, CHECK_VOICE_DATA_MISSING_VOLUME = -3;
    }
    public static class EngineInfo {
        public String name = ENGINE, label = "Phone voices"; public int icon; public int priority; public boolean system = true;
        @Override public String toString() { return "EngineInfo{name=" + name + "}"; }
    }
    static final String ENGINE = "com.apple.speech";

    private final Audio.Speech mSpeech;
    private volatile UtteranceProgressListener mListener;
    private volatile OnUtteranceCompletedListener mCompleted;
    private Locale mLocale = Locale.getDefault();
    private float mRate = 1f, mPitch = 1f;
    private boolean mShut;
    private int mAnon;

    public TextToSpeech(Context c, final OnInitListener l) { this(c, l, null); }
    public TextToSpeech(Context c, final OnInitListener l, String engine) {
        Audio.Speech s = null;
        try { s = Droid.be.audio().speech(); } catch (Throwable t) { Droid.log("tts: no speech here: " + t); }
        mSpeech = s;
        final int status = s != null ? SUCCESS : ERROR;
        if (l != null) Droid.be.post(new Runnable() { public void run() { l.onInit(status); } }, 0);
    }

    private final Audio.Speech.Events mEvents = new Audio.Speech.Events() {
        public void started(String id) { UtteranceProgressListener l = mListener; if (l != null) l.onStart(id); }
        public void done(String id) {
            UtteranceProgressListener l = mListener; if (l != null) l.onDone(id);
            OnUtteranceCompletedListener c = mCompleted; if (c != null) c.onUtteranceCompleted(id);
        }
        public void stopped(String id) { UtteranceProgressListener l = mListener; if (l != null) l.onStop(id, true); }
    };

    public int speak(CharSequence text, int queueMode, Bundle params, String utteranceId) {
        if (mSpeech == null || mShut || text == null) return ERROR;
        if (queueMode == QUEUE_FLUSH) mSpeech.stop();
        float vol = params == null ? 1f : params.getFloat(Engine.KEY_PARAM_VOLUME, 1f);
        String id = utteranceId != null ? utteranceId : "lab-tts-" + (++mAnon);
        mSpeech.speak(text.toString(), mLocale == null ? null : tag(mLocale), mRate, mPitch, vol, id, mEvents);
        return SUCCESS;
    }
    @Deprecated public int speak(String text, int queueMode, HashMap<String, String> params) {
        Bundle b = null; String id = null;
        if (params != null) {
            id = params.get(Engine.KEY_PARAM_UTTERANCE_ID);
            String v = params.get(Engine.KEY_PARAM_VOLUME);
            if (v != null) { b = new Bundle(); try { b.putFloat(Engine.KEY_PARAM_VOLUME, Float.parseFloat(v)); } catch (NumberFormatException e) {} }
        }
        return speak(text, queueMode, b, id);
    }
    public int playSilentUtterance(long durationInMs, int queueMode, final String utteranceId) {
        if (mSpeech == null || mShut) return ERROR;
        if (queueMode == QUEUE_FLUSH) mSpeech.stop();
        Droid.be.post(new Runnable() { public void run() { mEvents.started(utteranceId); } }, 0);
        Droid.be.post(new Runnable() { public void run() { mEvents.done(utteranceId); } }, Math.max(0, durationInMs));
        return SUCCESS;
    }
    @Deprecated public int playSilence(long durationInMs, int queueMode, HashMap<String, String> params) {
        return playSilentUtterance(durationInMs, queueMode, params == null ? null : params.get(Engine.KEY_PARAM_UTTERANCE_ID));
    }
    public int playEarcon(String earcon, int queueMode, Bundle params, String utteranceId) { return ERROR; }
    public int addEarcon(String earcon, String filename) { return ERROR; }
    public int addEarcon(String earcon, String packagename, int resourceId) { return ERROR; }
    public int addSpeech(CharSequence text, String filename) { return ERROR; }
    public int addSpeech(String text, String packagename, int resourceId) { return ERROR; }
    public int addSpeech(CharSequence text, String packagename, int resourceId) { return ERROR; }
    /** writing speech to a file isn't offered: the listener hears an error, as on a phone without that engine feature */
    public int synthesizeToFile(CharSequence text, Bundle params, java.io.File file, final String utteranceId) {
        Droid.log("tts: synthesizeToFile isn't available on iPhone");
        final UtteranceProgressListener l = mListener;
        if (l != null) Droid.be.post(new Runnable() { public void run() { l.onError(utteranceId, ERROR_SYNTHESIS); } }, 0);
        return ERROR;
    }
    public int synthesizeToFile(CharSequence text, Bundle params, android.os.ParcelFileDescriptor fd, String utteranceId) { return synthesizeToFile(text, params, (java.io.File) null, utteranceId); }
    @Deprecated public int synthesizeToFile(String text, HashMap<String, String> params, String filename) { return synthesizeToFile(text, null, (java.io.File) null, params == null ? null : params.get(Engine.KEY_PARAM_UTTERANCE_ID)); }

    public boolean isSpeaking() { return mSpeech != null && mSpeech.speaking(); }
    public int stop() { if (mSpeech != null) mSpeech.stop(); return SUCCESS; }
    public void shutdown() { stop(); mShut = true; }

    public int setSpeechRate(float r) { if (r > 0) mRate = r; return SUCCESS; }
    public int setPitch(float p) { if (p > 0) mPitch = p; return SUCCESS; }
    public int setAudioAttributes(android.media.AudioAttributes a) { return SUCCESS; }

    private String[] langs() { return mSpeech == null ? new String[0] : mSpeech.languages(); }
    public int isLanguageAvailable(Locale l) {
        if (l == null) return LANG_NOT_SUPPORTED;
        int best = LANG_NOT_SUPPORTED;
        for (String t : langs()) {
            Locale v = locale(t);
            if (!v.getLanguage().equals(l.getLanguage())) continue;
            int m = l.getCountry().isEmpty() || !v.getCountry().equals(l.getCountry()) ? LANG_AVAILABLE : LANG_COUNTRY_AVAILABLE;
            if (m > best) best = m;
        }
        return best;
    }
    public int setLanguage(Locale l) { int r = isLanguageAvailable(l); if (r >= LANG_AVAILABLE) mLocale = l; return r; }
    @Deprecated public Locale getLanguage() { return mLocale; }
    public Locale getDefaultLanguage() { return Locale.getDefault(); }
    public Set<Locale> getAvailableLanguages() { Set<Locale> s = new HashSet<Locale>(); for (String t : langs()) s.add(locale(t)); return s; }
    public Set<Voice> getVoices() { Set<Voice> s = new HashSet<Voice>(); for (String t : langs()) s.add(voice(t)); return s; }
    private static Voice voice(String tag) { return new Voice(tag + "-voice", locale(tag), Voice.QUALITY_NORMAL, Voice.LATENCY_NORMAL, false, null); }
    public int setVoice(Voice v) { if (v == null) return ERROR; mLocale = v.getLocale(); return SUCCESS; }
    public Voice getVoice() { return mLocale == null ? null : voice(tag(mLocale)); }
    public Voice getDefaultVoice() { return voice(tag(Locale.getDefault())); }

    public int setOnUtteranceProgressListener(UtteranceProgressListener l) { mListener = l; return SUCCESS; }
    @Deprecated public int setOnUtteranceCompletedListener(OnUtteranceCompletedListener l) { mCompleted = l; return SUCCESS; }
    public String getDefaultEngine() { return ENGINE; }
    @Deprecated public boolean areDefaultsEnforced() { return false; }
    public List<EngineInfo> getEngines() { List<EngineInfo> l = new ArrayList<EngineInfo>(); l.add(new EngineInfo()); return l; }
    @Deprecated public int setEngineByPackageName(String name) { return SUCCESS; }
    public Set<String> getFeatures(Locale l) { Set<String> s = new HashSet<String>(); s.add(Engine.KEY_FEATURE_EMBEDDED_SYNTHESIS); return s; }
    static String tag(Locale l) { return l.getCountry().isEmpty() ? l.getLanguage() : l.getLanguage() + "-" + l.getCountry(); }
    static Locale locale(String tag) { String[] p = tag.split("[-_]"); return p.length > 1 ? new Locale(p[0], p[1]) : new Locale(p[0]); }
    public static int getMaxSpeechInputLength() { return 4000; }
}
