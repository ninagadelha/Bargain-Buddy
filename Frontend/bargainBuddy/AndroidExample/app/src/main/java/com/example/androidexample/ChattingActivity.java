package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class ChattingActivity extends AppCompatActivity {

    private TextView homeBTN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatting);            // link to Login activity XML

        /* initialize UI elements */
        homeBTN = findViewById(R.id.returnHomeBTN);

        /* click listener on login button pressed */
        homeBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    Intent intent1 = new Intent(ChattingActivity.this, MainPageActivity.class);
                    startActivity(intent1);
                }
        });
    }
}