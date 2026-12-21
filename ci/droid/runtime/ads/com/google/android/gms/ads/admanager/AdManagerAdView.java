package com.google.android.gms.ads.admanager;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.gms.ads.*;
import lab.droid.gms.Ads;

/** Google Ad Manager's banner, shown by Google's iPhone ads kit (see BaseAdView): the first of its sizes is used */
public final class AdManagerAdView extends BaseAdView {
    private AdSize[] sizes; private AppEventListener events; private boolean manual;
    public AdManagerAdView(Context c) { super(c); }
    public AdManagerAdView(Context c, AttributeSet a) { super(c, a); }
    public AdManagerAdView(Context c, AttributeSet a, int style) { super(c, a, style); }
    public AdSize[] getAdSizes() { return sizes != null ? sizes : getAdSize() == null ? null : new AdSize[] { getAdSize() }; }
    public void setAdSizes(AdSize... s) {
        sizes = s; if (s != null && s.length > 0) setAdSize(s[0]);
        if (s != null && s.length > 1) Ads.flag("Ad Manager banner: several sizes asked for, the first is used on iPhone");
    }
    public AppEventListener getAppEventListener() { return events; }
    public void setAppEventListener(AppEventListener l) { events = l; if (l != null) Ads.flag("Ad Manager app events aren't passed on yet"); }
    public void loadAd(AdManagerAdRequest r) { super.loadAd(r); }
    public void setManualImpressionsEnabled(boolean on) { manual = on; }
    public void recordManualImpression() {}
    public VideoController getVideoController() { return super.getVideoController(); }
}
