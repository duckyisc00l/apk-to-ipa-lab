package android.graphics;

public class NinePatch {
    private final Bitmap mBitmap;
    public NinePatch(Bitmap b, byte[] chunk) { mBitmap = b; }
    public NinePatch(Bitmap b, byte[] chunk, String name) { mBitmap = b; }
    public static boolean isNinePatchChunk(byte[] chunk) { return chunk != null && chunk.length > 0; }
    public Bitmap getBitmap() { return mBitmap; }
    public void draw(Canvas c, RectF dst) { c.drawBitmap(mBitmap, null, dst, null); }
    public void draw(Canvas c, Rect dst) { c.drawBitmap(mBitmap, null, dst, null); }
    public int getWidth() { return mBitmap.getWidth(); }
    public int getHeight() { return mBitmap.getHeight(); }
}
