package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RetailerHomepageActivity extends AppCompatActivity {

    FrameLayout shopBtn, homeBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_retailerhomepage);

        homeBtn = findViewById(R.id.homepage_BTN);
        shopBtn = findViewById(R.id.checkshop_BTN);

        shopBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(RetailerHomepageActivity.this, RetailerShopActivity.class);
                startActivity(intent);
            }
        });


        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent2 = new Intent(RetailerHomepageActivity.this, SigninActivity.class);
                startActivity(intent2);

            }
        });

    }
}

