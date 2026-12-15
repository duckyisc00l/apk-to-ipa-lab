package android.media;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import java.util.List;

/**
 * Context.MEDIA_ROUTER_SERVICE: where audio and video go. An iPhone app plays on the phone itself (AirPlay is picked
 * by the person in Control Center, not by the app), so there is one system route, the phone, always selected. Apps'
 * own routes (a Cast receiver an app adds with addUserRoute) are kept and can be selected, as on Android, so cast
 * buttons, the AndroidX media router and "play on" menus all work with the phone as the only system choice.
 */
public class MediaRouter {
    public static final int ROUTE_TYPE_LIVE_AUDIO = 1, ROUTE_TYPE_LIVE_VIDEO = 2, ROUTE_TYPE_USER = 0x800000;
    public static final int CALLBACK_FLAG_PERFORM_ACTIVE_SCAN = 1, CALLBACK_FLAG_UNFILTERED_EVENTS = 2;

    private final Context mContext;
    private final RouteCategory mSystemCategory;
    private final RouteInfo mDefault;
    private final List<RouteCategory> mCategories = new ArrayList<RouteCategory>();
    private final List<RouteInfo> mRoutes = new ArrayList<RouteInfo>();
    private final List<Object[]> mCallbacks = new ArrayList<Object[]>();   // {Callback, types}
    private RouteInfo mSelectedAudio, mSelectedVideo;

    public MediaRouter(Context ctx) {
        mContext = ctx;
        mSystemCategory = new RouteCategory("System", ROUTE_TYPE_LIVE_AUDIO | ROUTE_TYPE_LIVE_VIDEO, false);
        mSystemCategory.mIsSystem = true; mSystemCategory.mRouter = this;
        mDefault = new RouteInfo(mSystemCategory);
        mDefault.mName = "Phone";
        mDefault.mSupportedTypes = ROUTE_TYPE_LIVE_AUDIO | ROUTE_TYPE_LIVE_VIDEO;
        mDefault.mDeviceType = RouteInfo.DEVICE_TYPE_SPEAKER;
        mDefault.mPlaybackType = RouteInfo.PLAYBACK_TYPE_LOCAL;
        mDefault.mVolumeHandling = RouteInfo.PLAYBACK_VOLUME_VARIABLE;
        mDefault.mPlaybackStream = AudioManager.STREAM_MUSIC;
        mDefault.mRouter = this;
        mCategories.add(mSystemCategory);
        mRoutes.add(mDefault);
        mSelectedAudio = mSelectedVideo = mDefault;
    }

    AudioManager lab$audio() { Object a = mContext == null ? null : mContext.getSystemService(Context.AUDIO_SERVICE); return a instanceof AudioManager ? (AudioManager) a : null; }

    public RouteInfo getDefaultRoute() { return mDefault; }
    public RouteInfo getSelectedRoute(int type) {
        if ((type & ROUTE_TYPE_USER) != 0 && mSelectedAudio != null && (mSelectedAudio.mSupportedTypes & type) != 0) return mSelectedAudio;
        if ((type & ROUTE_TYPE_LIVE_VIDEO) != 0 && (type & ROUTE_TYPE_LIVE_AUDIO) == 0) return mSelectedVideo;
        return mSelectedAudio != null ? mSelectedAudio : mDefault;
    }
    public void addCallback(int types, Callback cb) { addCallback(types, cb, 0); }
    public void addCallback(int types, Callback cb, int flags) {
        for (Object[] e : mCallbacks) if (e[0] == cb) { e[1] = (Integer) e[1] | types; return; }
        mCallbacks.add(new Object[] { cb, types });
    }
    public void removeCallback(Callback cb) { for (int i = mCallbacks.size() - 1; i >= 0; i--) if (mCallbacks.get(i)[0] == cb) mCallbacks.remove(i); }
    private List<Callback> callbacks(int types) {
        List<Callback> l = new ArrayList<Callback>();
        for (Object[] e : mCallbacks) if (((Integer) e[1] & types) != 0) l.add((Callback) e[0]);
        return l;
    }
    public void selectRoute(int types, RouteInfo route) {
        if (route == null) route = mDefault;
        RouteInfo old = getSelectedRoute(types);
        if (old == route) return;
        if (old != null) for (Callback cb : callbacks(old.mSupportedTypes & types)) cb.onRouteUnselected(this, types, old);
        if ((types & (ROUTE_TYPE_LIVE_AUDIO | ROUTE_TYPE_USER)) != 0) mSelectedAudio = route;
        if ((types & ROUTE_TYPE_LIVE_VIDEO) != 0) mSelectedVideo = route;
        for (Callback cb : callbacks(route.mSupportedTypes & types)) cb.onRouteSelected(this, types, route);
    }
    public void addUserRoute(UserRouteInfo info) {
        if (info == null || mRoutes.contains(info)) return;
        info.mRouter = this;
        if (info.mCategory != null && !mCategories.contains(info.mCategory)) mCategories.add(info.mCategory);
        mRoutes.add(info);
        for (Callback cb : callbacks(info.mSupportedTypes)) cb.onRouteAdded(this, info);
    }
    public void removeUserRoute(UserRouteInfo info) {
        if (info == null || !mRoutes.remove(info)) return;
        if (mSelectedAudio == info) selectRoute(ROUTE_TYPE_LIVE_AUDIO | ROUTE_TYPE_USER, mDefault);
        if (mSelectedVideo == info) mSelectedVideo = mDefault;
        for (Callback cb : callbacks(info.mSupportedTypes)) cb.onRouteRemoved(this, info);
    }
    public void clearUserRoutes() {
        for (RouteInfo r : new ArrayList<RouteInfo>(mRoutes)) if (r instanceof UserRouteInfo) removeUserRoute((UserRouteInfo) r);
    }
    public int getCategoryCount() { return mCategories.size(); }
    public RouteCategory getCategoryAt(int i) { return mCategories.get(i); }
    public int getRouteCount() { return mRoutes.size(); }
    public RouteInfo getRouteAt(int i) { return mRoutes.get(i); }
    public UserRouteInfo createUserRoute(RouteCategory category) { UserRouteInfo u = new UserRouteInfo(category); u.mRouter = this; return u; }
    public RouteCategory createRouteCategory(CharSequence name, boolean groupable) { RouteCategory c = new RouteCategory(name, ROUTE_TYPE_USER, groupable); c.mRouter = this; return c; }
    public RouteCategory createRouteCategory(int nameResId, boolean groupable) { return createRouteCategory(mContext.getText(nameResId), groupable); }

    void lab$changed(RouteInfo r) { for (Callback cb : callbacks(r.mSupportedTypes)) cb.onRouteChanged(this, r); }
    void lab$volume(RouteInfo r) { for (Callback cb : callbacks(r.mSupportedTypes)) cb.onRouteVolumeChanged(this, r); }

    public static class RouteInfo {
        public static final int PLAYBACK_TYPE_LOCAL = 0, PLAYBACK_TYPE_REMOTE = 1;
        public static final int PLAYBACK_VOLUME_FIXED = 0, PLAYBACK_VOLUME_VARIABLE = 1;
        public static final int DEVICE_TYPE_UNKNOWN = 0, DEVICE_TYPE_TV = 1, DEVICE_TYPE_SPEAKER = 2, DEVICE_TYPE_BLUETOOTH = 3;
        MediaRouter mRouter;
        final RouteCategory mCategory;
        CharSequence mName, mDescription, mStatus;
        int mSupportedTypes, mDeviceType, mPlaybackType = PLAYBACK_TYPE_LOCAL, mPlaybackStream = AudioManager.STREAM_MUSIC;
        int mVolume = 15, mVolumeMax = 15, mVolumeHandling = PLAYBACK_VOLUME_FIXED;
        Drawable mIcon;
        Object mTag;
        RouteGroup mGroup;
        boolean mEnabled = true;
        RouteInfo(RouteCategory c) { mCategory = c; if (c != null) mSupportedTypes = c.mTypes; }
        private boolean isPhone() { return mRouter != null && this == mRouter.mDefault; }
        public CharSequence getName() { return mName; }
        public CharSequence getName(Context c) { return mName; }
        public CharSequence getDescription() { return mDescription; }
        public CharSequence getStatus() { return mStatus; }
        public int getSupportedTypes() { return mSupportedTypes; }
        public int getDeviceType() { return mDeviceType; }
        public RouteGroup getGroup() { return mGroup; }
        public RouteCategory getCategory() { return mCategory; }
        public Drawable getIconDrawable() { return mIcon; }
        public void setTag(Object tag) { mTag = tag; if (mRouter != null) mRouter.lab$changed(this); }
        public Object getTag() { return mTag; }
        public int getPlaybackType() { return mPlaybackType; }
        public int getPlaybackStream() { return mPlaybackStream; }
        public int getVolume() {
            if (isPhone()) { AudioManager a = mRouter.lab$audio(); if (a != null) return a.getStreamVolume(mPlaybackStream); }
            return mVolume;
        }
        public int getVolumeMax() {
            if (isPhone()) { AudioManager a = mRouter.lab$audio(); if (a != null) return a.getStreamMaxVolume(mPlaybackStream); }
            return mVolumeMax;
        }
        public int getVolumeHandling() { return mVolumeHandling; }
        public void requestSetVolume(int volume) {
            if (isPhone()) { AudioManager a = mRouter.lab$audio(); if (a != null) { a.setStreamVolume(mPlaybackStream, volume, 0); mRouter.lab$volume(this); } }
        }
        public void requestUpdateVolume(int direction) { if (isPhone()) requestSetVolume(getVolume() + direction); }
        public android.view.Display getPresentationDisplay() { return null; }
        public boolean isEnabled() { return mEnabled; }
        public boolean isConnecting() { return false; }
        public String toString() { return getClass().getSimpleName() + "{ name=" + mName + ", types=" + mSupportedTypes + " }"; }
    }

    public static class UserRouteInfo extends RouteInfo {
        VolumeCallback mVolumeCallback;
        UserRouteInfo(RouteCategory c) { super(c); mDeviceType = DEVICE_TYPE_UNKNOWN; }
        private void changed() { if (mRouter != null && mRouter.mRoutes.contains(this)) mRouter.lab$changed(this); }
        public void setName(CharSequence name) { mName = name; changed(); }
        public void setName(int resId) { setName(mRouter == null || mRouter.mContext == null ? null : mRouter.mContext.getText(resId)); }
        public void setDescription(CharSequence d) { mDescription = d; changed(); }
        public void setStatus(CharSequence s) { mStatus = s; changed(); }
        public void setIconDrawable(Drawable d) { mIcon = d; changed(); }
        public void setIconResource(int resId) { setIconDrawable(mRouter == null || mRouter.mContext == null ? null : mRouter.mContext.getDrawable(resId)); }
        public void setVolumeCallback(VolumeCallback cb) { mVolumeCallback = cb; }
        public void setPlaybackType(int t) { mPlaybackType = t; changed(); }
        public void setVolumeHandling(int h) { mVolumeHandling = h; changed(); }
        public void setVolume(int v) { v = Math.max(0, Math.min(mVolumeMax, v)); if (v != mVolume) { mVolume = v; if (mRouter != null) mRouter.lab$volume(this); } }
        public void requestSetVolume(int v) { if (mVolumeHandling == PLAYBACK_VOLUME_VARIABLE && mVolumeCallback != null) mVolumeCallback.onVolumeSetRequest(this, v); }
        public void requestUpdateVolume(int d) { if (mVolumeHandling == PLAYBACK_VOLUME_VARIABLE && mVolumeCallback != null) mVolumeCallback.onVolumeUpdateRequest(this, d); }
        public void setVolumeMax(int m) { mVolumeMax = m; changed(); }
        public void setPlaybackStream(int s) { mPlaybackStream = s; changed(); }
    }

    public static class RouteGroup extends RouteInfo {
        private final List<RouteInfo> mMembers = new ArrayList<RouteInfo>();
        RouteGroup(RouteCategory c) { super(c); }
        public void addRoute(RouteInfo r) { addRoute(r, mMembers.size()); }
        public void addRoute(RouteInfo r, int at) { mMembers.add(at, r); r.mGroup = this; mSupportedTypes |= r.mSupportedTypes; }
        public void removeRoute(RouteInfo r) { if (mMembers.remove(r)) r.mGroup = null; }
        public void removeRoute(int i) { mMembers.remove(i).mGroup = null; }
        public int getRouteCount() { return mMembers.size(); }
        public RouteInfo getRouteAt(int i) { return mMembers.get(i); }
        public void setIconDrawable(Drawable d) { mIcon = d; }
        public void setIconResource(int resId) {}
        public void requestSetVolume(int v) { for (RouteInfo r : mMembers) r.requestSetVolume(v); }
        public void requestUpdateVolume(int d) { for (RouteInfo r : mMembers) r.requestUpdateVolume(d); }
    }

    public static class RouteCategory {
        final CharSequence mName;
        final int mTypes;
        final boolean mGroupable;
        boolean mIsSystem;
        MediaRouter mRouter;
        RouteCategory(CharSequence name, int types, boolean groupable) { mName = name; mTypes = types; mGroupable = groupable; }
        public CharSequence getName() { return mName; }
        public CharSequence getName(Context c) { return mName; }
        public List<RouteInfo> getRoutes(List<RouteInfo> out) {
            if (out == null) out = new ArrayList<RouteInfo>(); else out.clear();
            if (mRouter != null) for (RouteInfo r : mRouter.mRoutes) if (r.mCategory == this) out.add(r);
            return out;
        }
        public int getSupportedTypes() { return mTypes; }
        public boolean isGroupable() { return mGroupable; }
        public boolean isSystem() { return mIsSystem; }
        public String toString() { return "RouteCategory{ name=" + mName + " types=" + mTypes + " groupable=" + mGroupable + " }"; }
    }

    public static abstract class Callback {
        public abstract void onRouteSelected(MediaRouter router, int type, RouteInfo info);
        public abstract void onRouteUnselected(MediaRouter router, int type, RouteInfo info);
        public abstract void onRouteAdded(MediaRouter router, RouteInfo info);
        public abstract void onRouteRemoved(MediaRouter router, RouteInfo info);
        public abstract void onRouteChanged(MediaRouter router, RouteInfo info);
        public abstract void onRouteGrouped(MediaRouter router, RouteInfo info, RouteGroup group, int index);
        public abstract void onRouteUngrouped(MediaRouter router, RouteInfo info, RouteGroup group);
        public abstract void onRouteVolumeChanged(MediaRouter router, RouteInfo info);
        public void onRoutePresentationDisplayChanged(MediaRouter router, RouteInfo info) {}
    }

    public static class SimpleCallback extends Callback {
        public void onRouteSelected(MediaRouter router, int type, RouteInfo info) {}
        public void onRouteUnselected(MediaRouter router, int type, RouteInfo info) {}
        public void onRouteAdded(MediaRouter router, RouteInfo info) {}
        public void onRouteRemoved(MediaRouter router, RouteInfo info) {}
        public void onRouteChanged(MediaRouter router, RouteInfo info) {}
        public void onRouteGrouped(MediaRouter router, RouteInfo info, RouteGroup group, int index) {}
        public void onRouteUngrouped(MediaRouter router, RouteInfo info, RouteGroup group) {}
        public void onRouteVolumeChanged(MediaRouter router, RouteInfo info) {}
    }

    public static abstract class VolumeCallback {
        public abstract void onVolumeUpdateRequest(RouteInfo info, int direction);
        public abstract void onVolumeSetRequest(RouteInfo info, int volume);
    }
}
