package com.v2v.whatsapp;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import java.util.List;

public class CallItemAdapter extends BaseAdapter {

    Context context;
    List<CallItem> callList;

    public CallItemAdapter(Context context, List<CallItem> callList) {
        this.context = context;
        this.callList = callList;
    }

    @Override
    public int getCount() {
        return callList.size();
    }

    @Override
    public Object getItem(int i) {
        return callList.get(i);
    }

    @Override
    public long getItemId(int i) {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup parent) {
        if (view == null)
            view = LayoutInflater.from(context).inflate(R.layout.call_list, parent, false);

        TextView name = view.findViewById(R.id.caller_name);
        TextView time = view.findViewById(R.id.call_time);
        ImageView icon = view.findViewById(R.id.call_icon);

        CallItem item = callList.get(i);

        name.setText(item.name);
        time.setText(item.time);
        icon.setImageResource(item.icon);

        return view;
    }
}
