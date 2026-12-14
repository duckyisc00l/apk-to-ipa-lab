package android.speech.tts;

import android.content.Context;
import android.os.Bundle;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;

// Speech isn't wired to the iPhone's voices yet: the engine reports that it failed to start, which apps already
// handle (they hide or skip their read-aloud features). Every call answers ERROR or an empty list rather than throwing.
public class TextToSpeech {
    public static final int SUCCESS = 0, ERROR = -1, STOPPED = -2;
    public static final int ERROR_SYNTHESIS = -3, ERROR_SERVICE = -4, ERROR_OUTPUT = -5, ERROR_NETWORK = -6, ERROR_NETWORK_TIMEOUT = -7,
            ERROR_INVALID_REQUEST = -8, ERROR_NOT_INSTALLED_YET = -9;
    public static final int QUEUE_FLUSH = 0, QUEUE_ADD = 1;
    public static final int LANG_COUNTRY_VAR_AVAILABLE = 2, LANG_COUNTRY_AVAILABLE = 1, LANG_AVAILABLE = 0, LANG_MISSING_DATA = -1, LANG_NOT_SUPPORTED = -2;
    public static final String ACTION_TTS_QUEUE_PROCESSING_COMPLETED = "android.speech.tts.TTS_QUEUE_PROCESSING_COMPLETED";

    public interface OnInitListener { void onInit(int status); }
    @Deprecated public interface OnUtteranceCompletedListener { void onUtteranceCompleted(String utteranceId); }

    public static class EngineInfo { public String name, label; public int icon; public boolean system; public int priority; public String toString() { return "EngineInfo{name=" + name + "}"; } }
    public class Engine {
        public static final String KEY_PARAM_STREAM = "streamType", KEY_PARAM_UTTERANCE_ID = "utteranceId", KEY_PARAM_VOLUME = "volume", KEY_PARAM_PAN = "pan",
                KEY_FEATURE_NETWORK_SYNTHESIS = "networkTts", KEY_FEATURE_EMBEDDED_SYNTHESIS = "embeddedTts", KEY_PARAM_SESSION_ID = "sessionId",
                ACTION_CHECK_TTS_DATA = "android.speech.tts.engine.CHECK_TTS_DATA", ACTION_INSTALL_TTS_DATA = "android.speech.tts.engine.INSTALL_TTS_DATA",
                EXTRA_AVAILABLE_VOICES = "availableVoices", EXTRA_UNAVAILABLE_VOICES = "unavailableVoices";
        public static final int CHECK_VOICE_DATA_PASS = 1, CHECK_VOICE_DATA_FAIL = 0, DEFAULT_STREAM = 3;
    }

    private UtteranceProgressListener progress;

    public TextToSpeech(Context context, final OnInitListener listener) { this(context, listener, null); }
    public TextToSpeech(Context context, final OnInitListener listener, String engine) {
        lab.droid.Droid.log("TextToSpeech: no speech engine on this build; reporting ERROR to onInit");
        if (listener != null) lab.droid.Droid.be.post(new Runnable() { public void run() { listener.onInit(ERROR); } }, 0);
    }

    public int speak(CharSequence text, int queueMode, Bundle params, String utteranceId) { return ERROR; }
    @Deprecated public int speak(String text, int queueMode, HashMap<String, String> params) { return ERROR; }
    public int playSilentUtterance(long durationInMs, int queueMode, String utteranceId) { return ERROR; }
    public int playEarcon(String earcon, int queueMode, Bundle params, String utteranceId) { return ERROR; }
    public int synthesizeToFile(CharSequence text, Bundle params, java.io.File file, String utteranceId) { return ERROR; }
    public int addSpeech(CharSequence text, String filename) { return ERROR; }
    public int addEarcon(String earcon, String filename) { return ERROR; }
    public boolean isSpeaking() { return false; }
    public int stop() { return SUCCESS; }
    public void shutdown() {}
    public int setSpeechRate(float rate) { return SUCCESS; }
    public int setPitch(float pitch) { return SUCCESS; }
    public int setLanguage(Locale loc) { return LANG_NOT_SUPPORTED; }
    public int isLanguageAvailable(Locale loc) { return LANG_NOT_SUPPORTED; }
    public Locale getLanguage() { return null; }
    public Locale getDefaultLanguage() { return Locale.getDefault(); }
    public Set<Locale> getAvailableLanguages() { return Collections.emptySet(); }
    public Set<Voice> getVoices() { return Collections.emptySet(); }
    public int setVoice(Voice voice) { return ERROR; }
    public Voice getVoice() { return null; }
    public Voice getDefaultVoice() { return null; }
    public List<EngineInfo> getEngines() { return Collections.emptyList(); }
    public String getDefaultEngine() { return null; }
    public boolean areDefaultsEnforced() { return false; }
    public int setOnUtteranceProgressListener(UtteranceProgressListener l) { progress = l; return SUCCESS; }
    @Deprecated public int setOnUtteranceCompletedListener(OnUtteranceCompletedListener l) { return SUCCESS; }
    public static int getMaxSpeechInputLength() { return 4000; }
}
