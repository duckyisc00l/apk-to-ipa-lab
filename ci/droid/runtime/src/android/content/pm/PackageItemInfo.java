package android.content.pm;

public class PackageItemInfo {
    public String name, packageName, nonLocalizedLabel_;
    public int labelRes, icon, logo, banner;
    public android.os.Bundle metaData;
    public CharSequence nonLocalizedLabel;
    public CharSequence loadLabel(PackageManager pm) { return nonLocalizedLabel != null ? nonLocalizedLabel : packageName; }
    public android.graphics.drawable.Drawable loadIcon(PackageManager pm) { return new android.graphics.drawable.ColorDrawable(0); }
    /** the XML file a meta-data entry names with android:resource (FileProvider's paths, searchable configs, widget info) */
    public android.content.res.XmlResourceParser loadXmlMetaData(PackageManager pm, String name) {
        if (metaData == null) return null;
        int id = metaData.getInt(name, 0);
        if (id == 0) return null;
        try { return lab.droid.Droid.app.getResources().getXml(id); } catch (RuntimeException e) { return null; }
    }
}
