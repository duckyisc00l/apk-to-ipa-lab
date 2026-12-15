package android.media.audiofx;

import java.util.UUID;
import lab.droid.AudioFx;
import lab.droid.Droid;

/** Android's audio effects (equalizer, bass boost, virtualizer, loudness enhancer). Their settings are kept and read back,
 *  and while an effect is switched on it changes the sound of AudioTrack playback on its audio session (ExoPlayer, games,
 *  most music players; session 0 means everything the app plays): see lab.droid.AudioFx. MediaPlayer playback (AVPlayer
 *  on the iPhone) is not changed yet. */
public class AudioEffect {
    public static final int SUCCESS = 0, ERROR = -1, ALREADY_EXISTS = -2, ERROR_NO_INIT = -3, ERROR_BAD_VALUE = -4, ERROR_INVALID_OPERATION = -5,
        ERROR_NO_MEMORY = -6, ERROR_DEAD_OBJECT = -7;
    public static final int CONTENT_TYPE_MUSIC = 0, CONTENT_TYPE_MOVIE = 1, CONTENT_TYPE_GAME = 2, CONTENT_TYPE_VOICE = 3;
    public static final String ACTION_OPEN_AUDIO_EFFECT_CONTROL_SESSION = "android.media.action.OPEN_AUDIO_EFFECT_CONTROL_SESSION",
        ACTION_CLOSE_AUDIO_EFFECT_CONTROL_SESSION = "android.media.action.CLOSE_AUDIO_EFFECT_CONTROL_SESSION",
        ACTION_DISPLAY_AUDIO_EFFECT_CONTROL_PANEL = "android.media.action.DISPLAY_AUDIO_EFFECT_CONTROL_PANEL",
        EXTRA_AUDIO_SESSION = "android.media.extra.AUDIO_SESSION", EXTRA_PACKAGE_NAME = "android.media.extra.PACKAGE_NAME",
        EXTRA_CONTENT_TYPE = "android.media.extra.CONTENT_TYPE";
    public static final String EFFECT_INSERT = "Insert", EFFECT_AUXILIARY = "Auxiliary", EFFECT_PRE_PROCESSING = "Pre Processing", EFFECT_POST_PROCESSING = "Post Processing";
    public static final UUID EFFECT_TYPE_ENV_REVERB = UUID.fromString("c2e5d5f0-94bd-4763-9cac-4e234d06839e"),
        EFFECT_TYPE_PRESET_REVERB = UUID.fromString("47382d60-ddd8-11db-bf3a-0002a5d5c51b"),
        EFFECT_TYPE_EQUALIZER = UUID.fromString("0bed4300-ddd6-11db-8f34-0002a5d5c51b"),
        EFFECT_TYPE_BASS_BOOST = UUID.fromString("0634f220-ddd4-11db-a0fc-0002a5d5c51b"),
        EFFECT_TYPE_VIRTUALIZER = UUID.fromString("37cc2c00-dddd-11db-8577-0002a5d5c51b"),
        EFFECT_TYPE_LOUDNESS_ENHANCER = UUID.fromString("fe3199be-aed0-413f-87bb-11260eb63cf1"),
        EFFECT_TYPE_AEC = UUID.fromString("7b491460-8d4d-11e0-bd61-0002a5d5c51b"),
        EFFECT_TYPE_AGC = UUID.fromString("0a8abfe0-654c-11e0-ba26-0002a5d5c51b"),
        EFFECT_TYPE_NS = UUID.fromString("58b4b260-8e06-11e0-aa8e-0002a5d5c51b"),
        EFFECT_TYPE_DYNAMICS_PROCESSING = UUID.fromString("7261676f-6d75-7369-6364-28e2fd3ac39e");

    public static class Descriptor {
        public UUID type, uuid; public String connectMode, name, implementor;
        public Descriptor() { }
        public Descriptor(String type, String uuid, String connectMode, String name, String implementor) {
            this.type = UUID.fromString(type); this.uuid = UUID.fromString(uuid); this.connectMode = connectMode; this.name = name; this.implementor = implementor;
        }
    }
    public interface OnEnableStatusChangeListener { void onEnableStatusChange(AudioEffect effect, boolean enabled); }
    public interface OnControlStatusChangeListener { void onControlStatusChange(AudioEffect effect, boolean controlGranted); }

    private static int sNextId = 1;
    private static boolean sSaid;
    private final Descriptor mDesc;
    private final int mId;
    private boolean mEnabled, mReleased;
    private OnEnableStatusChangeListener mEnableL;
    /** what the sound filters read; null for effects that don't change the sound */
    final AudioFx.Params mFx;

    AudioEffect(UUID type, String name) { this(type, name, 0, -1); }
    AudioEffect(UUID type, String name, int audioSession, int kind) {
        mDesc = new Descriptor(); mDesc.type = type; mDesc.uuid = type; mDesc.connectMode = EFFECT_INSERT; mDesc.name = name; mDesc.implementor = "Android-lite";
        mFx = kind >= 0 ? AudioFx.add(audioSession, kind) : null;
        synchronized (AudioEffect.class) {
            mId = sNextId++;
            if (!sSaid) { sSaid = true; Droid.missing("audio effects (" + name + "): AudioTrack sound is filtered; MediaPlayer (AVPlayer) sound is not changed yet"); }
        }
    }
    /** the subclasses call this after changing a setting, so playing tracks pick it up on their next block */
    void fxChanged() { AudioFx.changed(); }
    public static Descriptor[] queryEffects() {
        return new Descriptor[] { d(EFFECT_TYPE_EQUALIZER, "Equalizer"), d(EFFECT_TYPE_BASS_BOOST, "Bass Boost"), d(EFFECT_TYPE_VIRTUALIZER, "Virtualizer"),
            d(EFFECT_TYPE_LOUDNESS_ENHANCER, "Loudness Enhancer") };
    }
    private static Descriptor d(UUID t, String n) { Descriptor x = new Descriptor(); x.type = t; x.uuid = t; x.connectMode = EFFECT_INSERT; x.name = n; x.implementor = "Android-lite"; return x; }
    public static boolean isEffectTypeAvailable(UUID type) { for (Descriptor x : queryEffects()) if (x.type.equals(type)) return true; return false; }
    public Descriptor getDescriptor() { check(); return mDesc; }
    public int setEnabled(boolean enabled) {
        check(); boolean ch = mEnabled != enabled; mEnabled = enabled;
        if (mFx != null && ch) { mFx.enabled = enabled; AudioFx.changed(); }
        if (ch && mEnableL != null) mEnableL.onEnableStatusChange(this, enabled);
        return SUCCESS;
    }
    public boolean getEnabled() { check(); return mEnabled; }
    public int getId() { check(); return mId; }
    public boolean hasControl() { check(); return true; }
    public void release() { if (!mReleased && mFx != null) { mFx.enabled = false; AudioFx.remove(mFx); } mReleased = true; }
    public void setEnableStatusListener(OnEnableStatusChangeListener l) { mEnableL = l; }
    public void setControlStatusListener(OnControlStatusChangeListener l) { }
    /** as on Android: a released effect throws on use */
    void check() { if (mReleased) throw new IllegalStateException("AudioEffect has been released"); }
}
