package com.example.androidexample;


import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;


public class RetailerOptionsActivity extends AppCompatActivity {

    TextView homeBtn, statsBtn, availBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_retaileroptionspage);

        homeBtn = findViewById(R.id.returnHome);
        statsBtn = findViewById(R.id.statistics);
        availBtn = findViewById(R.id.MyShop);

        availBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(RetailerOptionsActivity.this, RetailerShopActivity.class);
                startActivity(intent);
            }
        });

        statsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(RetailerOptionsActivity.this, MainPageActivity.class);
                startActivity(intent1);
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent2 = new Intent(RetailerOptionsActivity.this, MainPageActivity.class);
                startActivity(intent2);

            }
        });

    }
}

