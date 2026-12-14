package android.content.pm;

public class PackageItemInfo {
    public String name, packageName, nonLocalizedLabel_;
    public int labelRes, icon, logo, banner;
    public android.os.Bundle metaData;
    public CharSequence nonLocalizedLabel;
    public CharSequence loadLabel(PackageManager pm) { return nonLocalizedLabel != null ? nonLocalizedLabel : packageName; }
    public android.graphics.drawable.Drawable loadIcon(PackageManager pm) { return new android.graphics.drawable.ColorDrawable(0); }
    /** the XML resource a <meta-data android:resource="@xml/..."> names (FileProvider's paths, searchables, ...) */
    public android.content.res.XmlResourceParser loadXmlMetaData(PackageManager pm, String name) {
        if (metaData == null) return null;
        int id = metaData.getInt(name); if (id == 0) return null;
        try { return lab.droid.Droid.app != null ? lab.droid.Droid.app.getResources().getXml(id) : android.content.res.Resources.getSystem().getXml(id); }
        catch (RuntimeException e) { return null; }
    }
}
