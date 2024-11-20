package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import org.java_websocket.handshake.ServerHandshake;

public class ConvoTypeActivity extends AppCompatActivity implements WebSocketListener {

    TextView msgFriends, joinGroup, homeBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_convotype);

        msgFriends = findViewById(R.id.newChat);
        joinGroup = findViewById(R.id.convo1);
        homeBtn = findViewById(R.id.returnHome);

        msgFriends.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //String serverUrl = "ws://10.0.2.2:8080/chat/2/" + "you";
                String serverUrl = "ws://coms-3090-027.class.las.iastate.edu:8080/chatRoom/" + "1";

                WebSocketManager1.getInstance().connectWebSocket(serverUrl);     //URL
                WebSocketManager1.getInstance().setWebSocketListener((WebSocketListener) ConvoTypeActivity.this);

                Intent intent = new Intent(ConvoTypeActivity.this, MessageFriendActivity.class);
                startActivity(intent);
            }
        });

        joinGroup.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ConvoTypeActivity.this,GroupListActivity.class);
                startActivity(intent);
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ConvoTypeActivity.this, HomepageActivity.class);
                startActivity(intent);
            }
        });

    }

    @Override
    public void onWebSocketMessage(String message) {}

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {}

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {}

    @Override
    public void onWebSocketError(Exception ex) {}
}
