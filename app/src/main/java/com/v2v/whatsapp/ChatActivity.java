package com.v2v.whatsapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import java.util.ArrayList;

public class ChatActivity extends Activity {

    ListView chatListView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.chat_activity); // Fourth XML layout

        chatListView = findViewById(R.id.chatListView);

        ArrayList<ChatItem> chatList = new ArrayList<>();
        chatList.add(new ChatItem("John", "Hey there!", "10:30 AM"));
        chatList.add(new ChatItem("Alice", "Let's meet", "9:45 AM"));
        chatList.add(new ChatItem("Bob", "Good Morning", "11:05 AM"));
        chatList.add(new ChatItem("Jiya", "Congratulations", "8:35 AM"));
        chatList.add(new ChatItem("charlie", "Let's meet", "9:45 AM"));

        ChatItemAdapter adapter = new ChatItemAdapter(this, chatList);
        chatListView.setAdapter(adapter);

        // Navigate to MessageActivity on chat item click
        chatListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                ChatItem clickedItem = chatList.get(position);
                Intent intent = new Intent(ChatActivity.this, MessageActivity.class);
                intent.putExtra("name", clickedItem.getName());
                startActivity(intent);
            }
        });

        findViewById(R.id.status_tab).setOnClickListener(v -> {
            startActivity(new Intent(ChatActivity.this, StatusActivity.class));
        });

        findViewById(R.id.community_tab).setOnClickListener(v -> {
            startActivity(new Intent(ChatActivity.this, CommunityActivity.class));
        });

        findViewById(R.id.call_tab).setOnClickListener(v -> {
            startActivity(new Intent(ChatActivity.this, CallActivity.class));
        });
    }
}
