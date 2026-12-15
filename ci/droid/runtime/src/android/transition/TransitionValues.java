package android.transition;

import android.view.View;
import java.util.HashMap;
import java.util.Map;

public class TransitionValues {
    public final Map<String, Object> values = new HashMap<String, Object>();
    public View view;
    public TransitionValues() {}
    public TransitionValues(View v) { view = v; }
    @Override public boolean equals(Object o) { return o instanceof TransitionValues && view == ((TransitionValues) o).view && values.equals(((TransitionValues) o).values); }
    @Override public int hashCode() { return 31 * (view == null ? 0 : view.hashCode()) + values.hashCode(); }
}
