package lab.droid.check;

import android.app.Activity;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

/** Notes kept in SQLite: SQLiteOpenHelper, insert, rawQuery, a SimpleCursorAdapter list, delete on long press. */
public class NotesActivity extends Activity {
    static class Db extends SQLiteOpenHelper {
        Db(Context c) { super(c, "notes.db", null, 2); }
        @Override public void onCreate(SQLiteDatabase db) {
            db.execSQL("CREATE TABLE notes (_id INTEGER PRIMARY KEY AUTOINCREMENT, text TEXT NOT NULL, stars INTEGER DEFAULT 0)");
            ContentValues v = new ContentValues(); v.put("text", "First note from SQLite"); v.put("stars", 3); db.insert("notes", null, v);
        }
        @Override public void onUpgrade(SQLiteDatabase db, int from, int to) { db.execSQL("DROP TABLE IF EXISTS notes"); onCreate(db); }
    }
    Db db; SimpleCursorAdapter adapter; TextView count;

    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        setTitle("Notes");
        db = new Db(this);
        LinearLayout root = new LinearLayout(this); root.setOrientation(LinearLayout.VERTICAL);
        int p = (int) (16 * getResources().getDisplayMetrics().density); root.setPadding(p, p, p, p);
        final EditText input = new EditText(this); input.setHint("New note"); root.addView(input);
        Button add = new Button(this); add.setText("Add note"); root.addView(add);
        count = new TextView(this); root.addView(count);
        // Android's SQLite has REGEXP (the runtime adds it to the iPhone's and the bench's SQLite)
        TextView rx = new TextView(this); root.addView(rx);
        String r;
        try { Cursor c = db.getReadableDatabase().rawQuery("SELECT text REGEXP '^Fir.t' FROM notes ORDER BY _id LIMIT 1", null); r = c.moveToFirst() ? String.valueOf(c.getInt(0)) : "no row"; c.close(); }
        catch (RuntimeException e) { r = "error " + e.getMessage(); }
        rx.setText("REGEXP: " + r);
        ListView list = new ListView(this); root.addView(list, new LinearLayout.LayoutParams(-1, 0, 1));
        adapter = new SimpleCursorAdapter(this, android.R.layout.simple_list_item_2, query(), new String[] { "text", "stars" }, new int[] { android.R.id.text1, android.R.id.text2 }, 0);
        adapter.setViewBinder(new SimpleCursorAdapter.ViewBinder() {
            public boolean setViewValue(View v, Cursor c, int col) {
                if (c.getColumnName(col).equals("stars")) { ((TextView) v).setText("Stars: " + c.getInt(col)); return true; }
                return false;
            }
        });
        list.setAdapter(adapter);
        add.setOnClickListener(new View.OnClickListener() { public void onClick(View v) {
            String t = input.getText().toString().trim(); if (t.isEmpty()) return;
            ContentValues cv = new ContentValues(); cv.put("text", t); cv.put("stars", t.length() % 5);
            SQLiteDatabase w = db.getWritableDatabase();
            w.beginTransaction();
            try { w.insertOrThrow("notes", null, cv); w.setTransactionSuccessful(); } finally { w.endTransaction(); }
            input.setText(""); refresh();
        }});
        list.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() { public boolean onItemLongClick(AdapterView<?> a, View v, int pos, long id) {
            db.getWritableDatabase().delete("notes", "_id = ?", new String[] { String.valueOf(id) }); refresh(); return true;
        }});
        setContentView(root);
        refresh();
    }
    Cursor query() { return db.getReadableDatabase().rawQuery("SELECT _id, text, stars FROM notes ORDER BY _id", null); }
    void refresh() {
        adapter.changeCursor(query());
        long n = android.database.DatabaseUtils.queryNumEntries(db.getReadableDatabase(), "notes");
        count.setText(n + (n == 1 ? " note" : " notes") + ", version " + db.getReadableDatabase().getVersion());
    }
    @Override protected void onDestroy() { adapter.changeCursor(null); db.close(); super.onDestroy(); }
}
