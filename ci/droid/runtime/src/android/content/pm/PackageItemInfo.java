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
    /** this app's own icon (its components use it too unless they name their own); other apps don't exist on the phone */
    public android.graphics.drawable.Drawable loadIcon(PackageManager pm) {
        if (lab.droid.Droid.res == null || (packageName != null && !lab.droid.Droid.res.pkg.equals(packageName))) return new android.graphics.drawable.ColorDrawable(0);
        if (icon != 0 && this instanceof ComponentInfo) {
            try { android.graphics.drawable.Drawable d = lab.droid.Droid.app.getResources().getDrawable(icon, null); if (d != null) return d; } catch (RuntimeException e) {}
        }
        return PackageManager.lab$appIcon();
    }
    public android.graphics.drawable.Drawable loadUnbadgedIcon(PackageManager pm) { return loadIcon(pm); }
    /** the XML resource a <meta-data android:resource="@xml/..."> names (FileProvider's paths, searchables, ...) */
    public android.content.res.XmlResourceParser loadXmlMetaData(PackageManager pm, String name) {
        if (metaData == null) return null;
        int id = metaData.getInt(name); if (id == 0) return null;
        try { return lab.droid.Droid.app != null ? lab.droid.Droid.app.getResources().getXml(id) : android.content.res.Resources.getSystem().getXml(id); }
        catch (RuntimeException e) { return null; }
    }
}
