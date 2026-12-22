package lab.homecheck;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.main);
        findViewById(R.id.bump).setOnClickListener(new View.OnClickListener() { public void onClick(View v) { Store.add(MainActivity.this); show(); } });
    }
    @Override protected void onResume() { super.onResume(); show(); }
    void show() {
        ((TextView) findViewById(R.id.status)).setText("Count: " + Store.count(this));
        String s = Store.shared(this);
        ((TextView) findViewById(R.id.shared)).setText(s.isEmpty() ? "Nothing shared yet" : "Shared: " + s);
    }
}
