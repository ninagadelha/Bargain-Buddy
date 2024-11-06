package com.example.androidexample;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

import org.java_websocket.handshake.ServerHandshake;

public class ws2Activity extends AppCompatActivity implements WebSocketListener {

    private Button sendBtn;
    private EditText msgEdt;
    private TextView msgTv;

    private RecyclerView messageRecyclerView;
    private MessageAdapter messageAdapter;
    private List<String> messageList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ws2);

        // Initialize UI elements
        messageRecyclerView = findViewById(R.id.messageRecyclerView);
        msgEdt = findViewById(R.id.msgEdt);
        sendBtn = findViewById(R.id.sendBtn);
        msgTv = findViewById(R.id.tx1); // Initialize msgTv to avoid NullPointerException

        // Setup RecyclerView
        messageList = new ArrayList<>();
        messageAdapter = new MessageAdapter(this, messageList);
        messageRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        messageRecyclerView.setAdapter(messageAdapter);

        // Send button listener for adding messages to the chat
        sendBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = msgEdt.getText().toString();
                if (!message.isEmpty()) {
                    // Add the message to the list and update RecyclerView
                    messageList.add("You: " + message);
                    messageAdapter.notifyItemInserted(messageList.size() - 1);
                    messageRecyclerView.scrollToPosition(messageList.size() - 1);

                    // Clear the EditText after sending
                    msgEdt.setText("");
                }
            }
        });

        // Set up WebSocket connection and listener
        WebSocketManager.getInstance().setWebSocketListener(ws2Activity.this);

        // Send button listener for sending messages through WebSocket
        sendBtn.setOnClickListener(v -> {
            try {
                WebSocketManager.getInstance().sendMessage(msgEdt.getText().toString());
            } catch (Exception e) {
                Log.d("ExceptionSendMessage:", e.getMessage());
            }
        });
    }

    @Override
    public void onWebSocketMessage(String message) {
        runOnUiThread(() -> {
            // Display received WebSocket message
            String s = msgTv.getText().toString();
            msgTv.setText(s + "\n" + message);
        });
    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {
        String closedBy = remote ? "server" : "local";
        runOnUiThread(() -> {
            String s = msgTv.getText().toString();
            msgTv.setText(s + "\n---\nConnection closed by " + closedBy + "\nReason: " + reason);
        });
    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {}

    @Override
    public void onWebSocketError(Exception ex) {}
}