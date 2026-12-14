package android.view;

public class Surface {
    public static final android.os.Parcelable.Creator<Surface> CREATOR = new android.os.Parcel.lab$Ref<Surface>(Surface.class);
    /** the SurfaceView or TextureView this surface shows in (EGL window surfaces draw there) */
    public android.view.View lab$view;
    /** for translated native code (ANativeWindow_fromSurface): the handle of a GPU layer over the view, or 0 */
    public long lab$nativeLayer() {
        lab.droid.Extras p = lab.droid.Extras.Holder.extras;
        return p == null || lab$view == null ? 0 : p.nativeLayer(lab$view);
    }
    public static final int ROTATION_0 = 0, ROTATION_90 = 1, ROTATION_180 = 2, ROTATION_270 = 3;
    public boolean isValid() { return false; }
    public void release() {}
}
