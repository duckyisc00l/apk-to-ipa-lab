package lab.droid.check;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class PickActivity extends Activity {
    @Override protected void onCreate(Bundle saved) {
        super.onCreate(saved);
        final String[] fruits = getResources().getStringArray(R.array.fruits);
        ListView list = new ListView(this);
        list.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, fruits));
        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> p, View v, int pos, long id) {
                setResult(RESULT_OK, new Intent().putExtra("fruit", fruits[pos]));
                finish();
            }
        });
        setContentView(list);
        if (getActionBar() != null) getActionBar().setDisplayHomeAsUpEnabled(true);
    }
}
