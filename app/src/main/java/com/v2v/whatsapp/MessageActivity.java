package com.v2v.whatsapp;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import java.util.ArrayList;

public class MessageActivity extends Activity {

    private TextView chatTitle;
    private EditText messageInput;
    private Button sendButton;
    private ListView messageList;
    private ArrayList<String> messages;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.message_activity);

        chatTitle = findViewById(R.id.chat_title);
        messageInput = findViewById(R.id.message_input);
        sendButton = findViewById(R.id.send_button);
        messageList = findViewById(R.id.message_list);

        String name = getIntent().getStringExtra("name");
        chatTitle.setText(name);

        messages = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, messages);
        messageList.setAdapter(adapter);

        sendButton.setOnClickListener(v -> {
            String msg = messageInput.getText().toString().trim();
            if (!msg.isEmpty()) {
                messages.add("You: " + msg);
                adapter.notifyDataSetChanged();
                messageInput.setText("");
            }
        });
    }
}
