package android.content.pm;

public class ServiceInfo extends ComponentInfo {
    public static final int FOREGROUND_SERVICE_TYPE_DATA_SYNC = 1, FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK = 2, FOREGROUND_SERVICE_TYPE_LOCATION = 8, FOREGROUND_SERVICE_TYPE_SPECIAL_USE = 0x40000000;
    public String permission;
    public int flags;
}
