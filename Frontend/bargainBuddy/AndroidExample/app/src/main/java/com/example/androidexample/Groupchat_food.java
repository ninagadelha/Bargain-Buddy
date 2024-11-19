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

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;

import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class Groupchat_food extends AppCompatActivity implements WebSocketListener {

    private Button sendBtn;
    private EditText msgEdt;
    private TextView msgTv, homeBtn;

    private RecyclerView messageRecyclerView;
    private MessageAdapter messageAdapter;
    private List<String> messageList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_foodchat);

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
                Intent intent = new Intent(Groupchat_food.this, HomepageActivity.class);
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
                    WebSocketManager2.getInstance().sendMessage(message);
                    msgEdt.setText("");

                    String sentTXTnoti = "You have sent a message";
                    makePOSTrequest(sentTXTnoti);

                } catch (Exception e) {
                    Log.d("ExceptionSendMessage:", e.getMessage());
                }
            }
        });

        WebSocketManager2.getInstance().setWebSocketListener(Groupchat_food.this);

        sendBtn.setOnClickListener(v -> {
            try {
                WebSocketManager2.getInstance().sendMessage(msgEdt.getText().toString());
                msgEdt.setText("");
            } catch (Exception e) {
                Log.d("ExceptionSendMessage:", e.getMessage());
            }

            String sentTXTnoti = "You have sent a message";
            makePOSTrequest(sentTXTnoti);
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


    private void makePOSTrequest(String noti) {
        final String testURL = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/post";
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("message", noti);

        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.POST,
                testURL, jsonObject,            //URL
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("POST Response", response.toString());
                    }
                }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                VolleyLog.d("", "Error: " + error.getMessage());
            }
        });

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }
}