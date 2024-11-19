package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import org.java_websocket.handshake.ServerHandshake;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;

//testing

/**
 * OptionsActivity is the 'hub' for our app. After a customer logs in, they are taken to
 * this page in order to choose their next action. This pages lists them almost every
 * option they have access to. Once entering an activity and completing said task, there is
 * usually an option to take the user back here. This can be thought of as the homepage
 * @author Nina Gadelha
 */
public class OptionsActivity extends AppCompatActivity implements WebSocketListener {

    /**
     * All TextView buttons are only used to take a user from this page to another.
     * No HTTP requests/web-sockets are implemented on this page
     */
//    TextView messagesBtn, shopBtn, homeBtn, signOut, postBtn,
//             wishListBtn, editAcct, purchase, notifi, viewMyFriends;

    FrameLayout BTN_store, BTN_friends, BTN_wishlist, BTN_message,
            BTN_orders, BTN_feed, BTN_signout_T, BTN_account_T,
            BTN_homepage_t, BTB_noti_t;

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

        BTN_store = findViewById(R.id.storeBTN);
        BTN_friends = findViewById(R.id.friendsBTN);
        BTN_wishlist = findViewById(R.id.wishlistBTN);
        BTN_message = findViewById(R.id.messageBTN);
        BTN_orders = findViewById(R.id.ordersBTN);
        BTN_feed = findViewById(R.id.feedBTN);
        BTN_signout_T = findViewById(R.id.signoutBTN_t);
        BTN_account_T = findViewById(R.id.accountBTN_t);
        BTN_homepage_t = findViewById(R.id.homepageBTN_t);
        BTB_noti_t = findViewById(R.id.notiBTN_t);


//        purchase = findViewById(R.id.purchase);
//        messagesBtn = findViewById(R.id.messages);
//        shopBtn = findViewById(R.id.shop);
//        homeBtn = findViewById(R.id.returnHome);
//        editAcct = findViewById(R.id.editAcc);
//        notifi = findViewById(R.id.Notifications);
//        signOut = findViewById(R.id.signOut);
//        postBtn = findViewById(R.id.Posting);
//        viewMyFriendsBtn = findViewById(R.id.Friends);
//        wishListBtn = findViewById(R.id.wishList);

        BTN_store.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, RetailerShopActivity.class);
                startActivity(intent);
            }
        });

        BTN_friends.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });

        BTN_wishlist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, WishlistActivity.class);
                startActivity(intent);
            }
        });

        BTN_message.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, ConvoTypeActivity.class);
                startActivity(intent);
            }
        });

        BTN_orders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });

        BTN_feed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, PostActivity.class);
                startActivity(intent);
            }
        });

        BTN_signout_T.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });

        BTN_account_T.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, EditUserActivity.class);
                startActivity(intent);
            }
        });

        BTN_homepage_t.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, OptionsActivity.class);
                startActivity(intent);
            }
        });

        BTB_noti_t.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, NotificationsActivity.class);
                startActivity(intent);
            }
        });


//        postBtn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                String serverUrl = "ws://10.0.2.2:8080/chat/2/" + "you";
//                //String serverUrl = "ws://coms-3090-027.class.las.iastate.edu:8080/chatRoom/" + "1";
////                WebSocketManager5.getInstance().connectWebSocket(serverUrl);     //URL
////                WebSocketManager5.getInstance().setWebSocketListener((WebSocketListener) OptionsActivity.this);
//                Intent intent = new Intent(OptionsActivity.this, PostActivity.class);
//                startActivity(intent);
//            }
//        });
//
////        viewMyFriendsBtn.setOnClickListener(new View.OnClickListener() {
////            @Override
////            public void onClick(View view) {
////                makeJsonObjReq(currUserId);
////
////            }
////        });

    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {

    }

    @Override
    public void onWebSocketMessage(String message) {

    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {

    }

    @Override
    public void onWebSocketError(Exception ex) {

    }

    Toast t;
    private void makeToast(String s){
        if(t != null) t.cancel();
        t = Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT);
        t.show();
    }

}
