package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;

import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;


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
        viewMyFriendsBtn = findViewById(R.id.Friends);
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

                String serverUrl = "ws://10.0.2.2:8080/chat/2/" + "you";
                //String serverUrl = "ws://coms-3090-027.class.las.iastate.edu:8080/chatRoom/" + "1";

                WebSocketManager5.getInstance().connectWebSocket(serverUrl);     //URL
                WebSocketManager5.getInstance().setWebSocketListener((WebSocketListener) OptionsActivity.this);

                Intent intent = new Intent(OptionsActivity.this, PostActivity.class);
                startActivity(intent);
            }
        });

        viewMyFriendsBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                makeJsonObjReq(currUserId);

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

    //to make testing things easier and not having to write as much code
    // we made a method for making a toast pop up at the bottom of the screen
    Toast t;
    private void makeToast(String s){
        if(t != null) t.cancel();
        t = Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT);
        t.show();
    }

    private void makeJsonObjReq(String userID) {
        final String URL = URL_GET_FRIENDS  + "?userId=" + currUserId;

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET, URL, null,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        makeToast("Here");
                        String responseMSG = "";
                       /* String responseMSG2 ="";
                        String responseMSG3 = "";*/
                        String responseMSG4 = "";

                        int type = -1;

                        try {
                            if (response.has("name") ) {
                                // Failed login

                                friendAcctName = (response.getString("name"));

                                    Intent intent = new Intent(OptionsActivity.this, FriendsActivity.class);
                                    startActivity(intent);


                            }
                            else{
                                makeToast("no friends rn :(");
                            }
                            /*else if (response.has("username") && response.has("password")) {
                                // Successful login
                                String responseMSG2 = response.getString("username");
                                String responseMSG3 = response.getString("password");

                                if (responseMSG2.equals("John") && responseMSG3.equals("WACKY")) {
                                    SignIn();
                                }
                            }*/
                           /* responseMSG = response.getString("id");
                            responseMSG2 = response.getString("username");
                            responseMSG3 = response.getString("password");
                            responseMSG4 = response.getString("message");*/

                            Log.d("Response", "ID: " + responseMSG);
                            /*Log.d("Response", "Username: " + responseMSG2);
                            Log.d("Response", "Password: " + responseMSG3);*/
                            Log.d("Response", "message: " + responseMSG4);
                            makeToast("Here");

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                    }
                }

        ) {

            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
//                params.put("param1", "value1");
//                params.put("param2", "value2");
                return params;
            }
        };

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }



    /*private void makeStringReqWithBody(JSONObject jsonBody) {
        final String mRequestBody = jsonBody.toString();

        StringRequest stringRequest = new StringRequest(
                Request.Method.POST,
                URL_STRING_REQ,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // Handle the successful response here
                        Log.d("Volley Response", response);
                        msgResponse.setText(response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle any errors that occur during the request
                        Log.e("Volley Error", error.toString());
                        msgResponse.setText(error.toString());
                    }
                }
        ) {

            @Override
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override
            public byte[] getBody() throws AuthFailureError {
                try {
                    return mRequestBody == null ? null : mRequestBody.getBytes("utf-8");
                } catch (UnsupportedEncodingException uee) {
                    VolleyLog.d("Unsupported Encoding while trying to get the bytes of %s using %s", mRequestBody, "utf-8");
                    return null;
                }
            }

            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
//                params.put("param1", "value1");
//                params.put("param2", "value2");
                return params;
            }
        };

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(stringRequest);
    }*/



}
