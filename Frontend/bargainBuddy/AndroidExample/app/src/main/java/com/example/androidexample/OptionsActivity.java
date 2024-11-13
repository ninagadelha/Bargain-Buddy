package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

/**
 * OptionsActivity is the 'hub' for our app. After a customer logs in, they are taken to
 * this page in order to choose their next action. This pages lists them almost every
 * option they have access to. Once entering an activity and completing said task, there is
 * usually an option to take the user back here. This can be thought of as the homepage
 * @author Nina Gadelha
 */

public class OptionsActivity extends AppCompatActivity {

    /**
     * All TextView buttons are only used to take a user from this page to another.
     * No HTTP requests/web-sockets are implemented on this page
     */
    TextView messagesBtn, shopBtn, homeBtn, signOut, postBtn,
             wishListBtn, editAcct, purchase, viewMyFriends, notifi;

    /**
     * As OptionsActivity is a 'homepage', not much functionality is happening. The 'onCreate'
     * method is the only method in this class. Its purpose is to display all buttons a user
     * is able to interact with, as soon as the page is opened. This method contains several
     * 'OnClickListeners', in order to redirect the user to the correct page, when they choose
     * a button/option.
     * @param savedInstanceState
     * @return N/A
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_optionspage);
        purchase = findViewById(R.id.purchase);
        messagesBtn = findViewById(R.id.messages);
        shopBtn = findViewById(R.id.shop);
        homeBtn = findViewById(R.id.returnHome);
        editAcct = findViewById(R.id.editAcc);
        notifi = findViewById(R.id.Notifications);
        signOut = findViewById(R.id.signOut);
        postBtn = findViewById(R.id.Posting);
        viewMyFriends = findViewById(R.id.Friends);
        wishListBtn = findViewById(R.id.wishList);

        shopBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent3 = new Intent(OptionsActivity.this, RetailerShopActivity.class);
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

        postBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, PostActivity.class);
                startActivity(intent);

            }
        });

        viewMyFriends.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, NotificationsActivity.class);
                startActivity(intent);
            }
        });

        notifi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, NotificationsActivity.class);
                startActivity(intent);

            }
        });

        purchase.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, PurchaseHistoryActivity.class);
                startActivity(intent);

            }
        });

        editAcct.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, EditUserActivity.class);
                startActivity(intent);
            }
        });

        signOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, MainPageActivity.class);
                startActivity(intent);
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