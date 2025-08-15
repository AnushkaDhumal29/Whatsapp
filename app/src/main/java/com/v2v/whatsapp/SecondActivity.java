package com.v2v.whatsapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {
    Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.second_activity);

        button = findViewById(R.id.btn);
        button.setOnClickListener((v->{
            startActivity(new Intent(SecondActivity.this,ThirdActivity.class));
            finish();
        }));
    }
}
