package lab.droid.headless;

import java.lang.reflect.Method;
import java.util.List;

/** For the bench: a Compose screen's layout nodes (what places each piece and where it ended up), read by reflection
 *  from an AndroidComposeView. Works where the app keeps Compose's names; an obfuscated app gets nothing. */
final class ComposeDump {
    static void dump(Object composeView, StringBuilder b, int depth) {
        try {
            Object root = composeView.getClass().getMethod("getRoot").invoke(composeView);
            Class<?> ln = root.getClass();
            Method kids = ln.getMethod("getChildren$ui"), coords = ln.getMethod("getCoordinates"), policy = ln.getMethod("getMeasurePolicy");
            Method pos = Class.forName("androidx.compose.ui.layout.LayoutCoordinatesKt", true, ln.getClassLoader()).getMethod("positionInRoot", Class.forName("androidx.compose.ui.layout.LayoutCoordinates", true, ln.getClassLoader()));
            Method w = ln.getMethod("getWidth"), h = ln.getMethod("getHeight"), placed = ln.getMethod("isPlaced");
            int[] lines = { 0 };
            walk(root, b, depth, kids, coords, policy, pos, w, h, placed, lines);
        } catch (Throwable t) { /* not Compose, or its names are obfuscated */ }
    }
    private static void walk(Object n, StringBuilder b, int depth, Method kids, Method coords, Method policy, Method pos, Method w, Method h, Method placed, int[] lines) throws Exception {
        if (lines[0]++ > 400 || depth > 60) return;
        long p = (Long) pos.invoke(null, coords.invoke(n));
        float x = Float.intBitsToFloat((int) (p >>> 32)), y = Float.intBitsToFloat((int) p);
        for (int i = 0; i < depth; i++) b.append("  ");
        String pol = policy.invoke(n).getClass().getName(); pol = pol.substring(pol.lastIndexOf('.') + 1);
        b.append("compose ").append(pol).append(" [").append(Math.round(x)).append(',').append(Math.round(y)).append(' ')
         .append(w.invoke(n)).append('x').append(h.invoke(n)).append(']').append((Boolean) placed.invoke(n) ? "" : " (not placed)").append('\n');
        for (Object k : (List<?>) kids.invoke(n)) walk(k, b, depth + 1, kids, coords, policy, pos, w, h, placed, lines);
    }
}
