package com.v2v.whatsapp;
import android.content.Context;
import android.view.*;
import android.widget.*;
import java.util.List;

public class StatusAdapter extends BaseAdapter {

    Context context;
    List<StatusItem> statusList;

    public StatusAdapter(Context context, List<StatusItem> statusList) {
        this.context = context;
        this.statusList = statusList;
    }

    @Override
    public int getCount() {
        return statusList.size();
    }

    @Override
    public Object getItem(int position) {
        return statusList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        View view = LayoutInflater.from(context).inflate(R.layout.status_item, parent, false);

        TextView name = view.findViewById(R.id.name);
        TextView time = view.findViewById(R.id.time);

        StatusItem item = statusList.get(position);

        name.setText(item.getName());
        time.setText(item.getTime());

        return view;
    }
}
