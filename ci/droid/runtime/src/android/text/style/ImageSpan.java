package android.text.style;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;

public class ImageSpan extends DynamicDrawableSpan {
    private Drawable drawable; private Uri uri; private int resId; private Context context; private String source;
    public ImageSpan(Bitmap b) { this(null, b, ALIGN_BOTTOM); }
    public ImageSpan(Bitmap b, int align) { this(null, b, align); }
    public ImageSpan(Context c, Bitmap b) { this(c, b, ALIGN_BOTTOM); }
    public ImageSpan(Context c, Bitmap b, int align) { super(align); context = c; drawable = c != null ? new BitmapDrawable(c.getResources(), b) : new BitmapDrawable(b);
        if (drawable != null) drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight()); }
    public ImageSpan(Drawable d) { this(d, ALIGN_BOTTOM); }
    public ImageSpan(Drawable d, int align) { super(align); drawable = d; }
    public ImageSpan(Drawable d, String source) { this(d, source, ALIGN_BOTTOM); }
    public ImageSpan(Drawable d, String source, int align) { super(align); drawable = d; this.source = source; }
    public ImageSpan(Context c, Uri u) { this(c, u, ALIGN_BOTTOM); }
    public ImageSpan(Context c, Uri u, int align) { super(align); context = c; uri = u; source = u.toString(); }
    public ImageSpan(Context c, int res) { this(c, res, ALIGN_BOTTOM); }
    public ImageSpan(Context c, int res, int align) { super(align); context = c; resId = res; }
    public Drawable getDrawable() {
        if (drawable != null) return drawable;
        Drawable d = null;
        try {
            if (uri != null) { java.io.InputStream in = context.getContentResolver().openInputStream(uri); Bitmap b = android.graphics.BitmapFactory.decodeStream(in); in.close(); d = new BitmapDrawable(context.getResources(), b); }
            else if (context != null && resId != 0) d = context.getDrawable(resId);
        } catch (Exception e) { android.util.Log.e("ImageSpan", "Failed to load image " + (uri != null ? uri : resId), e); }
        if (d != null) d.setBounds(0, 0, d.getIntrinsicWidth(), d.getIntrinsicHeight());
        return d;
    }
    public String getSource() { return source; }
}
