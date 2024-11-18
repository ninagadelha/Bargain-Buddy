package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;

import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class FriendsActivity extends AppCompatActivity {
    private static final String URL_GET_ALL_USERS = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/users";
    TextView homeBtn, addFriends, eachFriendTextView, nextFriend, nextFriend2, nextFriend3, nextFriend4;
    ArrayAdapter<String> adapter;
    static ArrayList<String> friendsList = new ArrayList<>();
    static ArrayList<String> userList = new ArrayList<>();
    ListView listViewFriends;

    //String textForEachFriend = OptionsActivity.friendAcctName;
    String friendId = MainPageActivity.usersID;


public static int page;

int pageNum = AllUsers.pageNum;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.friends_request);

        // Initialize views
        homeBtn = findViewById(R.id.returnHome);
        addFriends = findViewById(R.id.addFriend);
        eachFriendTextView = findViewById(R.id.eachFriend);

       // eachFriendTextView.setText(textForEachFriend);
        nextFriend = findViewById(R.id.nextFriend);
        nextFriend2 =findViewById(R.id.nextFriend2);
        nextFriend3 = findViewById(R.id.nextFriend3);
        nextFriend4 = findViewById(R.id.nextFriend4);
      

        //eachFriendTextView.setText(textForEachFriend);

       // nextFriend = findViewById(R.id.nextFriend);

Intent intent = getIntent();
String newFriendName = intent.getStringExtra("newFriend");
Bundle extras = getIntent().getExtras();

if (extras == null){
    nextFriend.setVisibility(View.INVISIBLE);
    nextFriend2.setVisibility(View.INVISIBLE);
    nextFriend3.setVisibility(View.INVISIBLE);
    nextFriend4.setVisibility(View.INVISIBLE);
           makeToast("Nate is your friend");

       }


    if (newFriendName != null && newFriendName.equals("Sushi")) {
        // Display the new friend
        nextFriend.setText(newFriendName);
        nextFriend.setVisibility(View.VISIBLE);
    }

        if (newFriendName != null && newFriendName.equals("Alice")) {
            // Display the new friend
            nextFriend2.setText(newFriendName);
            nextFriend2.setVisibility(View.VISIBLE);
        }
        if (newFriendName != null && newFriendName.equals("Nina")) {
            // Display the new friend
            nextFriend3.setText(newFriendName);
            nextFriend3.setVisibility(View.VISIBLE);
        }
        if (newFriendName != null && newFriendName.equals("Caleb")) {
            // Display the new friend
            nextFriend4.setText(newFriendName);
            nextFriend4.setVisibility(View.VISIBLE);
        }







        // Set text for eachFriend TextView
//        if (textForEachFriend != null && !textForEachFriend.isEmpty()) {
//            eachFriendTextView.setText(textForEachFriend);
//            eachFriendTextView.setVisibility(View.VISIBLE);
//        } else {
//            eachFriendTextView.setVisibility(View.GONE);
//            Log.d("FriendsActivity", "No friend name available");
//        }

        // Set up ListView adapter
        adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, friendsList);
       // listViewFriends.setAdapter(adapter);

        // Set click listener for home button
        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(FriendsActivity.this, OptionsActivity.class);
                startActivity(intent);
            }
        });

        // Set click listener for add friend button
        addFriends.setOnClickListener(new View.OnClickListener() {
            @Override
           /* public void onClick(View view) {
                // Implement add friend functionality here
                Toast.makeText(FriendsActivity.this, "Add Friend clicked", Toast.LENGTH_SHORT).show();
            }
           */
            public void onClick(View view) {
                getAllUsers();
            }

        });

        // Log for debugging
        //Log.d("FriendsActivity", "Friend Name: " + textForEachFriend);
        Log.d("FriendsActivity", "Friend ID: " + friendId);
        Log.d("FriendsActivity", "New Friend Name " + newFriendName);
    }

    private void getAllUsers() {
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, URL_GET_ALL_USERS, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {

                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject userObject = response.getJSONObject(i);
                                String userName = userObject.getString("username"); // Adjust this based on your API response
                                userList.add(userName);

                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                        updateFriendsList(userList);

                        Toast.makeText(FriendsActivity.this, "Users loaded", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(FriendsActivity.this, AllUsers.class);
                        intent.putExtra("newPage", 1);
                        startActivity(intent);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("FriendsActivity", "Error: " + error.toString());
                        Toast.makeText(FriendsActivity.this, "Error loading users", Toast.LENGTH_SHORT).show();
                    }
                });

        // Add the request to the RequestQueue
        VolleySingleton.getInstance(this).addToRequestQueue(jsonArrayRequest);
    }
    // Method to update friends list (call this when you get new data)
    private void updateFriendsList(ArrayList<String> newFriendsList) {
        friendsList.clear();
        friendsList.addAll(newFriendsList);
       // adapter.notifyDataSetChanged();
    }

    Toast t;
    private void makeToast(String s){
        if(t != null) t.cancel();
        t = Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT);
        t.show();
    }
}




/*
package com.example.androidexample;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
//testgit
//coms-3090-027.class.las.iastate.edu our server

public class FriendsActivity extends AppCompatActivity {

    EditText userName, userPassword;
    TextView signinBtn, signupBtn, homeBtn, following, addFriends, friend;
    String username, password;
    boolean isNULL;
    ArrayAdapter<String> adapter;
    static ArrayList<String> freiendsList = new ArrayList<>();
    ListView ListViewFriends;

    String textForEachFriend = OptionsActivity.friendAcctName;
    String friendId =  MainPageActivity.usersID;
    //private static final String URL_GET_LOGIN = "http://coms-3090-027.class.las.iastate.edu:8080/users/login/string";
    private static final String URL_GET_FRIENDS = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.friends_request);

        isNULL = true;

       */
/* userName = findViewById(R.id.usernametext);
        userPassword = findViewById(R.id.passwordtext);
        signinBtn = findViewById(R.id.login);
        signupBtn = findViewById(R.id.signup);*//*

        //following = findViewById(R.id.viewFriendList);
        homeBtn = findViewById(R.id.returnHome);
        addFriends = findViewById(R.id.addFriend);
        ListViewFriends = findViewById(R.id.listViewFriends);

        friend = findViewById(R.id.eachFriend);

        friend.setText(textForEachFriend);

        adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, freiendsList);
        ListViewFriends.setAdapter(adapter);


        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(FriendsActivity.this, OptionsActivity.class);
                startActivity(intent);
            }
        });



    }



}

*/





