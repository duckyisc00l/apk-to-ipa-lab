package android.content.pm;

public class PackageItemInfo {
    public String name, packageName, nonLocalizedLabel_;
    public int labelRes, icon, logo, banner;
    public android.os.Bundle metaData;
    public CharSequence nonLocalizedLabel;
    /** as Android: the plain label, else the label resource, else (a component) its app's label, else the name */
    public CharSequence loadLabel(PackageManager pm) {
        if (nonLocalizedLabel != null) return nonLocalizedLabel;
        if (labelRes != 0 && lab.droid.Droid.res != null) {
            CharSequence t = null;
            try { t = lab.droid.Droid.app != null ? lab.droid.Droid.app.getResources().getText(labelRes) : lab.droid.Droid.res.string(labelRes); } catch (RuntimeException e) {}
            if (t != null) return t;
        }
        if (this instanceof ComponentInfo && ((ComponentInfo) this).applicationInfo != null) return ((ComponentInfo) this).applicationInfo.loadLabel(pm);
        return name != null ? name : packageName;
    }
    public android.graphics.drawable.Drawable loadIcon(PackageManager pm) { return new android.graphics.drawable.ColorDrawable(0); }
    /** the XML resource a <meta-data android:resource="@xml/..."> names (FileProvider's paths, searchables, ...) */
    public android.content.res.XmlResourceParser loadXmlMetaData(PackageManager pm, String name) {
        if (metaData == null) return null;
        int id = metaData.getInt(name); if (id == 0) return null;
        try { return lab.droid.Droid.app != null ? lab.droid.Droid.app.getResources().getXml(id) : android.content.res.Resources.getSystem().getXml(id); }
        catch (RuntimeException e) { return null; }
    }
}
