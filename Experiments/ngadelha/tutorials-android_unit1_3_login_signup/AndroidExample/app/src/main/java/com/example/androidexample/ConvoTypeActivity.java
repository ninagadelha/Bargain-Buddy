package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ConvoTypeActivity extends AppCompatActivity {


    TextView chatOne, newChat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_convotype);

        chatOne = findViewById(R.id.convo1);
        newChat = findViewById(R.id.newChat);

        chatOne.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ConvoTypeActivity.this, ConvoTypeActivity.class);
                startActivity(intent);
            }
        });

        newChat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ConvoTypeActivity.this, ConvoTypeActivity.class);
                startActivity(intent);
            }
        });

    }
}