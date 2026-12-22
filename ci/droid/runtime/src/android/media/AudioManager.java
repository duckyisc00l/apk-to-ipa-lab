package android.media;

/** Audio focus is always granted (iOS's audio session handles mixing); volume and devices describe the phone's speaker. */
public class AudioManager {
    public static final int STREAM_VOICE_CALL = 0, STREAM_SYSTEM = 1, STREAM_RING = 2, STREAM_MUSIC = 3, STREAM_ALARM = 4, STREAM_NOTIFICATION = 5, STREAM_DTMF = 8, STREAM_ACCESSIBILITY = 10, USE_DEFAULT_STREAM_TYPE = Integer.MIN_VALUE;
    public static final int AUDIOFOCUS_NONE = 0, AUDIOFOCUS_GAIN = 1, AUDIOFOCUS_GAIN_TRANSIENT = 2, AUDIOFOCUS_GAIN_TRANSIENT_MAY_DUCK = 3, AUDIOFOCUS_GAIN_TRANSIENT_EXCLUSIVE = 4,
        AUDIOFOCUS_LOSS = -1, AUDIOFOCUS_LOSS_TRANSIENT = -2, AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK = -3;
    public static final int AUDIOFOCUS_REQUEST_FAILED = 0, AUDIOFOCUS_REQUEST_GRANTED = 1, AUDIOFOCUS_REQUEST_DELAYED = 2;
    public static final int MODE_INVALID = -2, MODE_CURRENT = -1, MODE_NORMAL = 0, MODE_RINGTONE = 1, MODE_IN_CALL = 2, MODE_IN_COMMUNICATION = 3;
    public static final int RINGER_MODE_SILENT = 0, RINGER_MODE_VIBRATE = 1, RINGER_MODE_NORMAL = 2;
    public static final int ADJUST_RAISE = 1, ADJUST_LOWER = -1, ADJUST_SAME = 0, ADJUST_MUTE = -100, ADJUST_UNMUTE = 100, ADJUST_TOGGLE_MUTE = 101;
    public static final int FLAG_SHOW_UI = 1, FLAG_PLAY_SOUND = 4, FLAG_VIBRATE = 16;
    public static final int GET_DEVICES_INPUTS = 1, GET_DEVICES_OUTPUTS = 2, GET_DEVICES_ALL = 3;
    public static final int ERROR = -1, AUDIO_SESSION_ID_GENERATE = 0;
    public static final String ACTION_AUDIO_BECOMING_NOISY = "android.media.AUDIO_BECOMING_NOISY", ACTION_HEADSET_PLUG = "android.intent.action.HEADSET_PLUG",
        PROPERTY_OUTPUT_SAMPLE_RATE = "android.media.property.OUTPUT_SAMPLE_RATE", PROPERTY_OUTPUT_FRAMES_PER_BUFFER = "android.media.property.OUTPUT_FRAMES_PER_BUFFER";
    public interface OnAudioFocusChangeListener { void onAudioFocusChange(int focusChange); }
    private static int sSession = 1;
    private final int[] mVol = { 5, 7, 7, 10, 7, 7, 0, 0, 7, 0, 10 };
    public AudioManager() {}
    public int requestAudioFocus(OnAudioFocusChangeListener l, int streamType, int durationHint) { return AUDIOFOCUS_REQUEST_GRANTED; }
    public int requestAudioFocus(AudioFocusRequest r) { return AUDIOFOCUS_REQUEST_GRANTED; }
    public int abandonAudioFocus(OnAudioFocusChangeListener l) { return AUDIOFOCUS_REQUEST_GRANTED; }
    public int abandonAudioFocusRequest(AudioFocusRequest r) { return AUDIOFOCUS_REQUEST_GRANTED; }
    public int getStreamVolume(int s) { return s >= 0 && s < mVol.length ? mVol[s] : 0; }
    public int getStreamMaxVolume(int s) { return s == STREAM_MUSIC || s == STREAM_ACCESSIBILITY ? 15 : 7; }
    public int getStreamMinVolume(int s) { return 0; }
    public void setStreamVolume(int s, int v, int flags) { if (s >= 0 && s < mVol.length) mVol[s] = Math.max(0, Math.min(getStreamMaxVolume(s), v)); }
    public void adjustStreamVolume(int s, int dir, int flags) { if (dir == ADJUST_RAISE || dir == ADJUST_LOWER) setStreamVolume(s, getStreamVolume(s) + dir, flags); }
    public void adjustVolume(int dir, int flags) { adjustStreamVolume(STREAM_MUSIC, dir, flags); }
    public void adjustSuggestedStreamVolume(int dir, int s, int flags) { adjustStreamVolume(s == USE_DEFAULT_STREAM_TYPE ? STREAM_MUSIC : s, dir, flags); }
    public boolean isStreamMute(int s) { return false; }
    public int getRingerMode() { return RINGER_MODE_NORMAL; }
    public void setRingerMode(int m) {}
    public int getMode() { return MODE_NORMAL; }
    public void setMode(int m) {}
    public boolean isMusicActive() { return false; }
    public boolean isSpeakerphoneOn() { return true; }
    public void setSpeakerphoneOn(boolean on) {}
    public boolean isBluetoothA2dpOn() { return false; }
    public boolean isBluetoothScoOn() { return false; }
    public boolean isWiredHeadsetOn() { return false; }
    public boolean isMicrophoneMute() { return false; }
    public void setMicrophoneMute(boolean m) {}
    public boolean isVolumeFixed() { return false; }
    public int generateAudioSessionId() { return ++sSession; }
    public String getParameters(String keys) { return ""; }
    public void setParameters(String kv) {}
    public String getProperty(String key) { return PROPERTY_OUTPUT_SAMPLE_RATE.equals(key) ? "48000" : PROPERTY_OUTPUT_FRAMES_PER_BUFFER.equals(key) ? "256" : null; }
    public AudioDeviceInfo[] getDevices(int flags) { return (flags & GET_DEVICES_OUTPUTS) != 0 ? new AudioDeviceInfo[] { new AudioDeviceInfo(AudioDeviceInfo.TYPE_BUILTIN_SPEAKER) } : new AudioDeviceInfo[0]; }
    public void registerAudioDeviceCallback(AudioDeviceCallback cb, android.os.Handler h) {}
    public void unregisterAudioDeviceCallback(AudioDeviceCallback cb) {}
    /** a keyboard's key sound: the iPhone keyboard click (the person's keyboard clicks setting decides) */
    public void playSoundEffect(int effect) { if (lab.droid.Ime.active() && effect >= 0 && effect <= 8) lab.droid.Ime.click(); }
    public void playSoundEffect(int effect, float volume) { playSoundEffect(effect); }
    public void loadSoundEffects() {}
    public void unloadSoundEffects() {}
    public void registerMediaButtonEventReceiver(android.content.ComponentName c) {}
    public void unregisterMediaButtonEventReceiver(android.content.ComponentName c) {}
    public void dispatchMediaKeyEvent(android.view.KeyEvent e) {}
    public boolean isOffloadedPlaybackSupported(AudioFormat f, AudioAttributes a) { return false; }
    public static boolean isOffloadedPlaybackSupported(AudioFormat f, AudioAttributes a, int x) { return false; }
    private static final Spatializer sSpatializer = new Spatializer();
    public Spatializer getSpatializer() { return sSpatializer; }
}
