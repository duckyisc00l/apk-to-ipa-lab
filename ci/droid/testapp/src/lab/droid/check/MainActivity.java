package lab.droid.check;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.*;

public class MainActivity extends Activity {
    private int count;
    private TextView countView, greeting, seekValue, picked;
    private SharedPreferences prefs;

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        setContentView(R.layout.activity_main);
        prefs = getSharedPreferences("lab", MODE_PRIVATE);
        count = prefs.getInt("count", 0);
        // XAPK builds carry OBB game data; the log line shows whether the app can see it
        java.io.File obb = getObbDir(); String[] obbFiles = obb == null ? null : obb.list();
        android.util.Log.i("LabCheck", "obb dir " + obb + ": " + (obbFiles == null ? "none" : java.util.Arrays.toString(obbFiles)));
        countView = (TextView) findViewById(R.id.count);
        greeting = (TextView) findViewById(R.id.greeting);
        seekValue = (TextView) findViewById(R.id.seek_value);
        picked = (TextView) findViewById(R.id.picked);
        showCount();

        findViewById(R.id.reset).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { confirmReset(); }
        });
        final EditText name = (EditText) findViewById(R.id.name);
        findViewById(R.id.greet).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                String n = name.getText().toString().trim();
                if (n.isEmpty()) { Toast.makeText(MainActivity.this, "Type a name first", Toast.LENGTH_SHORT).show(); return; }
                greeting.setText("Hi " + n + "!");
                Toast.makeText(MainActivity.this, "Hello, " + n, Toast.LENGTH_SHORT).show();
            }
        });
        ((CheckBox) findViewById(R.id.dark)).setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton b, boolean on) {
                findViewById(R.id.card).setBackgroundColor(on ? 0xFF263238 : 0xFFF1F8E9);
                countView.setTextColor(on ? 0xFFFFFFFF : 0xDE000000);
            }
        });
        ((RadioGroup) findViewById(R.id.sizes)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            public void onCheckedChanged(RadioGroup g, int id) {
                countView.setTextSize(id == R.id.size_s ? 14 : id == R.id.size_l ? 28 : 20);
            }
        });
        ((SeekBar) findViewById(R.id.seek)).setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar s, int p, boolean user) { seekValue.setText(String.valueOf(p)); }
            public void onStartTrackingTouch(SeekBar s) {}
            public void onStopTrackingTouch(SeekBar s) {}
        });
        findViewById(R.id.open_list).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startActivityForResult(new Intent(MainActivity.this, PickActivity.class), 7); }
        });
        findViewById(R.id.open_notes).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startActivity(new Intent(MainActivity.this, NotesActivity.class)); }
        });
        findViewById(R.id.open_draw).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startActivity(new Intent(MainActivity.this, DrawActivity.class)); }
        });
    }

    /** android:onClick in the layout */
    public void addOne(View v) { count++; save(); showCount(); }

    void showCount() { countView.setText(getString(R.string.count, count)); }
    void save() { prefs.edit().putInt("count", count).apply(); }

    void confirmReset() {
        new AlertDialog.Builder(this).setTitle(R.string.reset).setMessage(R.string.reset_q)
            .setPositiveButton(android.R.string.ok, new DialogInterface.OnClickListener() {
                public void onClick(DialogInterface d, int w) { count = 0; save(); showCount(); }
            })
            .setNegativeButton(android.R.string.cancel, null).show();
    }

    @Override protected void onActivityResult(int req, int res, Intent data) {
        if (req == 7 && res == RESULT_OK && data != null) picked.setText(getString(R.string.picked, data.getStringExtra("fruit")));
    }

    @Override public boolean onCreateOptionsMenu(Menu menu) { getMenuInflater().inflate(R.menu.main, menu); return true; }
    @Override public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.menu_about) { new AlertDialog.Builder(this).setTitle(R.string.about).setMessage("Lab Check " + getPackageName()).setPositiveButton(android.R.string.ok, null).show(); return true; }
        if (item.getItemId() == R.id.menu_reset) { confirmReset(); return true; }
        return super.onOptionsItemSelected(item);
    }
}
