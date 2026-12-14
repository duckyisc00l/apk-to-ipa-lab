package lab.droid;

/** A background the native side can draw: colour, rounded corners, border, or an image. */
public final class Bg {
    public int color;            // argb, 0 = none
    public float radius;         // px
    public float strokeWidth;    // px
    public int strokeColor;
    public String image;         // file path under the bundle, or null
    public int tint;             // argb the image is drawn in (SRC_IN, its own alpha kept), 0 = as is
    public boolean oval;
    public Bg() {}
    public Bg(int color) { this.color = color; }
}
