package com.v2v.whatsapp;

import android.app.ListActivity;
import android.os.Bundle;
import java.util.*;

public class StatusActivity extends ListActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.staus_activity); // <-- Your first XML

        List<StatusItem> statusList = new ArrayList<>();
        statusList.add(new StatusItem("Alice", "10 minutes ago"));
        statusList.add(new StatusItem("Bob", "5 minutes ago"));
        statusList.add(new StatusItem("Charlie", "Just now"));

        StatusAdapter adapter = new StatusAdapter(this, statusList); // Uses second XML
        setListAdapter(adapter);
    }
}
