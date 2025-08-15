package com.v2v.whatsapp;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ListView;

import java.util.ArrayList;

public class CallActivity extends Activity {

    ListView callListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.call_activity);

        callListView = findViewById(R.id.call_list);

        // Dummy call data
        ArrayList<CallItem> callList = new ArrayList<>();
        callList.add(new CallItem("John", "Yesterday, 6:15 PM", R.drawable.call));
        callList.add(new CallItem("David", "Just now", R.drawable.call));

        CallItemAdapter adapter = new CallItemAdapter(this, callList);
        callListView.setAdapter(adapter);
    }
}
