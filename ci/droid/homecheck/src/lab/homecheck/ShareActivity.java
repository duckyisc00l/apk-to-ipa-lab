package lab.homecheck;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

/** "Save to Home Check" in the share sheet: shows what was shared and keeps it when Save is tapped. */
public class ShareActivity extends Activity {
    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.share);
        Intent i = getIntent();
        final CharSequence t = i == null ? null : i.getCharSequenceExtra(Intent.EXTRA_TEXT);
        ((TextView) findViewById(R.id.got)).setText(t == null ? "Nothing shared" : "Got: " + t);
        findViewById(R.id.save).setOnClickListener(new View.OnClickListener() { public void onClick(View v) {
            if (t != null) Store.share(ShareActivity.this, t.toString());
            setResult(RESULT_OK);
            finish();
        } });
    }
}
