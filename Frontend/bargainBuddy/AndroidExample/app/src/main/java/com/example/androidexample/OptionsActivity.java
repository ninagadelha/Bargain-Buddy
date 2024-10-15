package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
//saftey

public class OptionsActivity extends AppCompatActivity {

    TextView messagesBtn, shopBtn, homeBtn, wishListBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_optionspage);

        messagesBtn = findViewById(R.id.messages);
        shopBtn = findViewById(R.id.shop);
        homeBtn = findViewById(R.id.returnHome);
        wishListBtn = findViewById(R.id.wishList);


        shopBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent3 = new Intent(OptionsActivity.this, ItemShopActivity.class);
                startActivity(intent3);
            }
        });

        messagesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent2 = new Intent(OptionsActivity.this, ConvoTypeActivity.class);
                startActivity(intent2);
            }
        });

        wishListBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent3 = new Intent(OptionsActivity.this, WishlistActivity.class);
                startActivity(intent3);
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });

    }

}