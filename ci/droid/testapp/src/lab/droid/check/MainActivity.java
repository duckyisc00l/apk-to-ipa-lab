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
        soundCheck();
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
        findViewById(R.id.open_gl).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startActivity(new Intent(MainActivity.this, GlActivity.class)); }
        });
        findViewById(R.id.open_typing).setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startActivity(new Intent(MainActivity.this, TypingActivity.class)); }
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

    /** a short, quiet tone through AudioTrack, then a WAV file through MediaPlayer; the log lines show both reached the speaker */
    private void soundCheck() {
        new Thread("sound check") { public void run() {
            try {
                int rate = 44100, n = rate / 4;
                android.media.AudioTrack t = new android.media.AudioTrack(android.media.AudioManager.STREAM_MUSIC, rate, android.media.AudioFormat.CHANNEL_OUT_MONO,
                    android.media.AudioFormat.ENCODING_PCM_16BIT, android.media.AudioTrack.getMinBufferSize(rate, android.media.AudioFormat.CHANNEL_OUT_MONO, android.media.AudioFormat.ENCODING_PCM_16BIT), android.media.AudioTrack.MODE_STREAM);
                t.setVolume(0.05f);
                t.play();
                short[] tone = new short[n];
                for (int i = 0; i < n; i++) tone[i] = (short) (Math.sin(2 * Math.PI * 440 * i / rate) * 12000);
                t.write(tone, 0, n);
                Thread.sleep(400);
                android.util.Log.i("LabCheck", "audiotrack played " + t.getPlaybackHeadPosition() + " of " + n + " frames");
                t.stop(); t.release();
                // the same tone as a WAV file, for MediaPlayer
                java.io.File wav = new java.io.File(getCacheDir(), "tone.wav");
                java.io.DataOutputStream o = new java.io.DataOutputStream(new java.io.FileOutputStream(wav));
                java.nio.ByteBuffer h = java.nio.ByteBuffer.allocate(44 + n * 2).order(java.nio.ByteOrder.LITTLE_ENDIAN);
                h.put("RIFF".getBytes()).putInt(36 + n * 2).put("WAVEfmt ".getBytes()).putInt(16).putShort((short) 1).putShort((short) 1).putInt(rate).putInt(rate * 2).putShort((short) 2).putShort((short) 16).put("data".getBytes()).putInt(n * 2);
                for (short v : tone) h.putShort(v);
                o.write(h.array()); o.close();
                final android.media.MediaPlayer mp = new android.media.MediaPlayer();
                mp.setDataSource(wav.getAbsolutePath());
                mp.setVolume(0.05f, 0.05f);
                mp.setOnPreparedListener(new android.media.MediaPlayer.OnPreparedListener() { public void onPrepared(android.media.MediaPlayer m) { android.util.Log.i("LabCheck", "mediaplayer ready, duration " + m.getDuration() + " ms"); m.start(); } });
                mp.setOnCompletionListener(new android.media.MediaPlayer.OnCompletionListener() { public void onCompletion(android.media.MediaPlayer m) { android.util.Log.i("LabCheck", "mediaplayer finished"); m.release(); } });
                runOnUiThread(new Runnable() { public void run() { mp.prepareAsync(); } });
                codecCheck();
            } catch (Throwable e) { android.util.Log.e("LabCheck", "sound check failed: " + e); }
        }}.start();
    }

    /** an MP3 decoded frame by frame through MediaCodec, as ExoPlayer-based players do */
    private void codecCheck() throws Exception {
        java.io.InputStream in = getResources().openRawResource(R.raw.tone);
        java.io.ByteArrayOutputStream bo = new java.io.ByteArrayOutputStream(); byte[] buf = new byte[4096]; int n;
        while ((n = in.read(buf)) > 0) bo.write(buf, 0, n);
        in.close();
        byte[] mp3 = bo.toByteArray();
        android.media.MediaCodec c = android.media.MediaCodec.createDecoderByType("audio/mpeg");
        c.configure(android.media.MediaFormat.createAudioFormat("audio/mpeg", 44100, 1), null, null, 0);
        c.start();
        android.media.MediaCodec.BufferInfo info = new android.media.MediaCodec.BufferInfo();
        int pos = 0, frames = 0, samples = 0, peak = 0; boolean eos = false, done = false;
        int[] rates = { 44100, 48000, 32000 };
        while (!done) {
            if (!eos) {
                int i = c.dequeueInputBuffer(10000);
                if (i >= 0) {
                    int len = 0;
                    if (pos + 4 <= mp3.length && (mp3[pos] & 0xff) == 0xff && (mp3[pos + 1] & 0xe0) == 0xe0) {
                        int br = new int[] { 0, 32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 0 }[(mp3[pos + 2] >> 4) & 15];
                        len = 144000 * br / rates[(mp3[pos + 2] >> 2) & 3] + ((mp3[pos + 2] >> 1) & 1);
                    }
                    if (len <= 0 || pos + len > mp3.length) { c.queueInputBuffer(i, 0, 0, 0, android.media.MediaCodec.BUFFER_FLAG_END_OF_STREAM); eos = true; }
                    else { java.nio.ByteBuffer b = c.getInputBuffer(i); b.put(mp3, pos, len); c.queueInputBuffer(i, 0, len, frames * 26122L, 0); pos += len; frames++; }
                }
            }
            int o = c.dequeueOutputBuffer(info, 10000);
            if (o >= 0) {
                java.nio.ShortBuffer sb = c.getOutputBuffer(o).order(java.nio.ByteOrder.nativeOrder()).asShortBuffer();
                for (int k = 0; k < info.size / 2; k++) peak = Math.max(peak, Math.abs(sb.get(k)));
                samples += info.size / 2;
                if ((info.flags & android.media.MediaCodec.BUFFER_FLAG_END_OF_STREAM) != 0) done = true;
                c.releaseOutputBuffer(o, false);
            } else if (o == android.media.MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) android.util.Log.i("LabCheck", "mediacodec output " + c.getOutputFormat());
            else if (eos && o == android.media.MediaCodec.INFO_TRY_AGAIN_LATER) done = true;
        }
        c.stop(); c.release();
        android.util.Log.i("LabCheck", "mediacodec decoded " + frames + " mp3 frames to " + samples + " samples, peak " + peak);
    }
}
