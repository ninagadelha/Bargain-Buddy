package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

//saftey
public class ConvoTypeActivity extends AppCompatActivity {


    TextView msgFriends, joinGroup, homeBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_convotype);

        msgFriends = findViewById(R.id.convo1);
        joinGroup = findViewById(R.id.newChat);
        homeBtn = findViewById(R.id.returnHome);

        msgFriends.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ConvoTypeActivity.this, FindGroupActivity.class);
                startActivity(intent);
            }
        });

        joinGroup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ConvoTypeActivity.this,MessagingActivity.class);
                startActivity(intent);
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ConvoTypeActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });

    }
}