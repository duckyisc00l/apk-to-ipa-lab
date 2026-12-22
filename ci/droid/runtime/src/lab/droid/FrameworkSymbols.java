package lab.droid;

import java.util.HashMap;
import java.util.Map;

/**
 * The named values of Android's own attributes ("end|bottom", "vertical", "centerCrop", "actionDone"...). An app's
 * resources carry the names of its own attrs' values, never the framework's, so library code that reads
 * android:layout_gravity or android:orientation through obtainStyledAttributes(...).getInt() (CoordinatorLayout,
 * Material components, every custom view) needs this table to see what the layout says.
 */
final class FrameworkSymbols {
    private FrameworkSymbols() {}
    private static final Map<String, Map<String, Integer>> T = new HashMap<String, Map<String, Integer>>();
    private static void def(String attrs, Object... kv) {
        Map<String, Integer> m = new HashMap<String, Integer>();
        for (int i = 0; i < kv.length; i += 2) m.put((String) kv[i], (Integer) kv[i + 1]);
        for (String a : attrs.split(",")) T.put(a, m);
    }
    static {
        def("orientation", "horizontal", 0, "vertical", 1);
        def("visibility", "visible", 0, "invisible", 1, "gone", 2);
        def("ellipsize", "none", 0, "start", 1, "middle", 2, "end", 3, "marquee", 4);
        def("scaleType", "matrix", 0, "fitXY", 1, "fitStart", 2, "fitCenter", 3, "fitEnd", 4, "center", 5, "centerCrop", 6, "centerInside", 7);
        def("textStyle", "normal", 0, "bold", 1, "italic", 2);
        def("typeface", "normal", 0, "sans", 1, "serif", 2, "monospace", 3);
        def("layoutDirection", "ltr", 0, "rtl", 1, "inherit", 2, "locale", 3);
        def("textDirection", "inherit", 0, "firstStrong", 1, "anyRtl", 2, "ltr", 3, "rtl", 4, "locale", 5, "firstStrongLtr", 6, "firstStrongRtl", 7);
        def("textAlignment", "inherit", 0, "gravity", 1, "textStart", 2, "textEnd", 3, "center", 4, "viewStart", 5, "viewEnd", 6);
        def("showDividers", "none", 0, "beginning", 1, "middle", 2, "end", 4);
        def("importantForAccessibility", "auto", 0, "yes", 1, "no", 2, "noHideDescendants", 4);
        def("scrollbars", "none", 0, "horizontal", 0x100, "vertical", 0x200);
        def("overScrollMode", "always", 0, "ifContentScrolls", 1, "never", 2);
        def("descendantFocusability", "beforeDescendants", 0x20000, "afterDescendants", 0x40000, "blocksDescendants", 0x60000);
        def("tileMode,tileModeX,tileModeY", "disabled", -1, "clamp", 0, "repeat", 1, "mirror", 2);
        def("choiceMode", "none", 0, "singleChoice", 1, "multipleChoice", 2, "multipleChoiceModal", 3);
        def("layout_width,layout_height,width,height,dropDownWidth,dropDownHeight", "match_parent", -1, "fill_parent", -1, "wrap_content", -2);
        def("tintMode,backgroundTintMode,foregroundTintMode,drawableTintMode,buttonTintMode,thumbTintMode,trackTintMode",
            "src_over", 3, "src_in", 5, "src_atop", 9, "multiply", 14, "screen", 15, "add", 16);
        def("shape", "rectangle", 0, "oval", 1, "line", 2, "ring", 3);
        def("focusable", "auto", 0x10, "true", 1, "false", 0);
        def("breakStrategy", "simple", 0, "high_quality", 1, "balanced", 2);
        def("hyphenationFrequency", "none", 0, "normal", 1, "full", 2);
        def("autoSizeTextType", "none", 0, "uniform", 1);
        // animators and vectors (Compose's animated vectors read these with getInt: Kvaesitso's path morphs, Dec 22)
        def("valueType", "floatType", 0, "intType", 1, "pathType", 2, "colorType", 3);
        def("repeatMode", "restart", 1, "reverse", 2);
        def("repeatCount", "infinite", -1);
        def("ordering", "together", 0, "sequentially", 1);
        def("fillType", "nonZero", 0, "evenOdd", 1);
        def("strokeLineCap", "butt", 0, "round", 1, "square", 2);
        def("strokeLineJoin", "miter", 0, "round", 1, "bevel", 2);
        def("imeOptions", "normal", 0, "actionUnspecified", 0, "actionNone", 1, "actionGo", 2, "actionSearch", 3, "actionSend", 4,
            "actionNext", 5, "actionDone", 6, "actionPrevious", 7, "flagNoPersonalizedLearning", 0x1000000, "flagNoFullscreen", 0x2000000,
            "flagNavigatePrevious", 0x4000000, "flagNavigateNext", 0x8000000, "flagNoExtractUi", 0x10000000,
            "flagNoAccessoryAction", 0x20000000, "flagNoEnterAction", 0x40000000, "flagForceAscii", 0x80000000);
        def("inputType", "none", 0, "text", 1, "textCapCharacters", 0x1001, "textCapWords", 0x2001, "textCapSentences", 0x4001,
            "textAutoCorrect", 0x8001, "textAutoComplete", 0x10001, "textMultiLine", 0x20001, "textImeMultiLine", 0x40001,
            "textNoSuggestions", 0x80001, "textUri", 0x11, "textEmailAddress", 0x21, "textEmailSubject", 0x31, "textShortMessage", 0x41,
            "textLongMessage", 0x51, "textPersonName", 0x61, "textPostalAddress", 0x71, "textPassword", 0x81, "textVisiblePassword", 0x91,
            "textWebEditText", 0xa1, "textFilter", 0xb1, "textPhonetic", 0xc1, "textWebEmailAddress", 0xd1, "textWebPassword", 0xe1,
            "number", 2, "numberSigned", 0x1002, "numberDecimal", 0x2002, "numberPassword", 0x12, "phone", 3,
            "datetime", 4, "date", 0x14, "time", 0x24);
    }
    /** "end|bottom" for android:layout_gravity -> 0x800055; null when the attribute or a name is unknown */
    static Integer get(String attr, String s) {
        if (attr == null) return null;
        if (attr.equals("gravity") || attr.equals("layout_gravity") || attr.equals("foregroundGravity") || attr.endsWith("Gravity")) {
            int g = android.view.Gravity.lab$parse(s, -1);
            return g <= 0 && !s.trim().equals("no_gravity") ? null : g;
        }
        Map<String, Integer> m = T.get(attr);
        if (m == null) return null;
        int r = 0; boolean any = false;
        for (String part : s.split("\\|")) { Integer v = m.get(part.trim()); if (v != null) { r |= v; any = true; } }
        return any ? r : null;
    }
}
