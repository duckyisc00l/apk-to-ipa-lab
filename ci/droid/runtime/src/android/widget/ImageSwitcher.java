package android.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;

public class ImageSwitcher extends ViewSwitcher {
    public ImageSwitcher(Context c) { super(c); }
    public ImageSwitcher(Context c, AttributeSet a) { super(c, a); }
    public void setImageResource(int id) { ImageView v = (ImageView) getNextView(); if (v != null) v.setImageResource(id); showNext(); }
    public void setImageURI(Uri uri) { ImageView v = (ImageView) getNextView(); if (v != null) v.setImageURI(uri); showNext(); }
    public void setImageDrawable(Drawable d) { ImageView v = (ImageView) getNextView(); if (v != null) v.setImageDrawable(d); showNext(); }
    @Override public CharSequence getAccessibilityClassName() { return ImageSwitcher.class.getName(); }
}
