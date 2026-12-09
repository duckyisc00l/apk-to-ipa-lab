package android.content.pm;

public class PackageItemInfo {
    public String name, packageName, nonLocalizedLabel_;
    public int labelRes, icon, logo, banner;
    public android.os.Bundle metaData;
    public CharSequence nonLocalizedLabel;
    public CharSequence loadLabel(PackageManager pm) { return nonLocalizedLabel != null ? nonLocalizedLabel : packageName; }
    public android.graphics.drawable.Drawable loadIcon(PackageManager pm) { return new android.graphics.drawable.ColorDrawable(0); }
}
