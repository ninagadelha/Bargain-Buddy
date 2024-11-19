package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class AllUsers extends AppCompatActivity {
    private static final String URL_GET_ALL_USERS = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/users";
    TextView homeBtn, addFriends, eachFriendTextView, userone, usertwo, userthree, userfour;
    ArrayAdapter<String> adapter;
    static ArrayList<String> friendsList = new ArrayList<>();
    static ArrayList<String> listOfUsers = FriendsActivity.userList;
    ListView listViewFriends;
    public static String friendName;

    public static int pageNum = FriendsActivity.page;

    //String textForEachFriend = OptionsActivity.friendAcctName;
    String friendId = MainPageActivity.usersID;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.all_users);


        // Initialize views
        homeBtn = findViewById(R.id.returnHome);
        userone = findViewById(R.id.user1);
        usertwo = findViewById(R.id.user2);
        userthree = findViewById(R.id.user3);
        userfour = findViewById(R.id.user4);
        /*addFriends = findViewById(R.id.addFriend);
        eachFriendTextView = findViewById(R.id.eachFriend);
        eachFriendTextView.setText(textForEachFriend);
        listViewFriends = findViewById(R.id.listViewFriends);*/
        userone.setText(listOfUsers.get(0));
        usertwo.setText(listOfUsers.get(1));
        userthree.setText(listOfUsers.get(2));
        userfour.setText(listOfUsers.get(3));


        userone.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                FriendsActivity.page = 2;
                friendName = userone.getText().toString();

                Intent intent = new Intent(AllUsers.this, FriendsActivity.class);
                intent.putExtra("newFriend", friendName);
                startActivity(intent);
            }
        });

        usertwo.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                FriendsActivity.page = 2;
                friendName = usertwo.getText().toString();

                Intent intent = new Intent(AllUsers.this, FriendsActivity.class);
                intent.putExtra("newFriend", friendName);
                startActivity(intent);
            }
        });

        userthree.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                FriendsActivity.page = 2;
                friendName = userthree.getText().toString();

                Intent intent = new Intent(AllUsers.this, FriendsActivity.class);
                intent.putExtra("newFriend", friendName);
                startActivity(intent);
            }
        });


        userfour.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                FriendsActivity.page = 2;
                friendName = userfour.getText().toString();

                Intent intent = new Intent(AllUsers.this, FriendsActivity.class);
                intent.putExtra("newFriend", friendName);
                startActivity(intent);
            }
        });


        Log.d("AllUsers", "Friend ID: " + friendName);

        /*LinearLayout container = findViewById(R.id.container);
        TextView[] textViews = new TextView[4]; // Create an array of 5 TextViews

        for (int i = 0; i < textViews.length ; i++) {
            textViews[i] = new TextView(this);
            textViews[i].setText(listOfUsers.get(i));
            textViews[i].setLayoutParams(new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT));
            container.addView(textViews[i]);
        }*/

        // Set text for eachFriend TextView
     /*   if (textForEachFriend != null && !textForEachFriend.isEmpty()) {
            eachFriendTextView.setText(textForEachFriend);
            eachFriendTextView.setVisibility(View.VISIBLE);
        } else {
            eachFriendTextView.setVisibility(View.GONE);
            Log.d("FriendsActivity", "No friend name available");
        }
*/
        // Set up ListView adapter
        /*adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, friendsList);
        listViewFriends.setAdapter(adapter);*/

        // Set click listener for home button
        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(AllUsers.this, OptionsActivity.class);
                startActivity(intent);
            }
        });

        // Set click listener for add friend button


        // Log for debugging
        //Log.d("FriendsActivity", "Friend Name: " + textForEachFriend);
        Log.d("FriendsActivity", "Friend ID: " + friendId);
    }

    /*private void getAllUsers() {
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, URL_GET_ALL_USERS, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {

                        for (int i = 0; i < response.length(); i++) {
                            try {
                                JSONObject userObject = response.getJSONObject(i);
                                String userName = userObject.getString("username"); // Adjust this based on your API response
                                listOfUsers.add(userName);
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                        updateFriendsList(listOfUsers);
                        Toast.makeText(AllUsers.this, "Users loaded", Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("FriendsActivity", "Error: " + error.toString());
                        Toast.makeText(AllUsers.this, "Error loading users", Toast.LENGTH_SHORT).show();
                    }
                });

        // Add the request to the RequestQueue
        VolleySingleton.getInstance(this).addToRequestQueue(jsonArrayRequest);
    }*/
    // Method to update friends list (call this when you get new data)
   /* private void updateFriendsList(ArrayList<String> newFriendsList) {
        friendsList.clear();
        friendsList.addAll(newFriendsList);
        adapter.notifyDataSetChanged();
    }*/
}




