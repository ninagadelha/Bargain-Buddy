package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import org.java_websocket.handshake.ServerHandshake;

import java.util.ArrayList;
import java.util.List;

public class Groupchat_clothes extends AppCompatActivity implements WebSocketListener {

    private Button sendBtn;
    private EditText msgEdt;
    private TextView msgTv, homeBtn;

    private RecyclerView messageRecyclerView;
    private MessageAdapter messageAdapter;
    private List<String> messageList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clotheschat);

        messageRecyclerView = findViewById(R.id.messageRecyclerView);
        msgEdt = findViewById(R.id.msgEdt);
        sendBtn = findViewById(R.id.sendBtn);
        msgTv = findViewById(R.id.tx2);
        homeBtn = findViewById(R.id.returnHome);

        messageList = new ArrayList<>();
        messageAdapter = new MessageAdapter(this, messageList);
        messageRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        messageRecyclerView.setAdapter(messageAdapter);

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(Groupchat_clothes.this, HomepageActivity.class);
                startActivity(intent);
            }
        });

        sendBtn.setOnClickListener(v -> {
            String message = msgEdt.getText().toString();
            if (!message.isEmpty()) {
                messageList.add(message);
                messageAdapter.notifyItemInserted(messageList.size() - 1);
                messageRecyclerView.scrollToPosition(messageList.size() - 1);
                try {
                    WebSocketManager3.getInstance().sendMessage(message);
                    msgEdt.setText("");
                } catch (Exception e) {
                    Log.d("ExceptionSendMessage:", e.getMessage());
                }
            }
        });

        WebSocketManager3.getInstance().setWebSocketListener(Groupchat_clothes.this);

        sendBtn.setOnClickListener(v -> {
            try {
                WebSocketManager3.getInstance().sendMessage(msgEdt.getText().toString());
                msgEdt.setText("");
            } catch (Exception e) {
                Log.d("ExceptionSendMessage:", e.getMessage());
            }
        });
    }

    @Override
    public void onWebSocketMessage(String message) {
        runOnUiThread(() -> {
            messageList.add(message);
            messageAdapter.notifyItemInserted(messageList.size() - 1);
            messageRecyclerView.scrollToPosition(messageList.size() - 1);
        });
    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {
        String closedBy = remote ? "server" : "local";
        runOnUiThread(() -> {
            String s = msgTv.getText().toString();
            msgTv.setText(s + "\n---\nConnection closed by " + closedBy + "\nReason: " + reason);
            //msgTv.setText(s + "\n---\n" + closedBy + " Has left the chat");   //closed by = server, make it user messaging (back end)
        });
    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {}

    @Override
    public void onWebSocketError(Exception ex) {}
}