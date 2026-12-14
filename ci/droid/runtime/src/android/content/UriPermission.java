package android.content;

import android.net.Uri;

public final class UriPermission {
    public static final long INVALID_TIME = Long.MIN_VALUE;
    private final Uri mUri; private final boolean mRead, mWrite; private final long mTime;
    public UriPermission(Uri uri, boolean read, boolean write, long time) { mUri = uri; mRead = read; mWrite = write; mTime = time; }
    public Uri getUri() { return mUri; }
    public boolean isReadPermission() { return mRead; }
    public boolean isWritePermission() { return mWrite; }
    public long getPersistedTime() { return mTime; }
}
