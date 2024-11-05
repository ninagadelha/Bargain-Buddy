package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class FindGroupActivity extends AppCompatActivity {

    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";

    boolean isJoined = false;
    String groupName;

    ListView listView;
    TextView homeBtn;

    ArrayAdapter<String> adapter;
    ArrayList<String> groupList = new ArrayList<>();
    ArrayList<JSONObject> items = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_findgroup);

        homeBtn = findViewById(R.id.returnHome);
        listView = findViewById(R.id.groupOptions);

//        groupList.add("food");
//        groupList.add("clothes");
//        groupList.add("drinks");
//        groupList.add("furniture");
//        groupList.add("toys and games");

        adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, groupList);
        listView.setAdapter(adapter);

        GET_listofchats();       //to display list of group chats auto

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String name = groupList.get(i);
                GET_chatpermission();       //to join group
                makeToast("Requested to join the: " + name + " group chat");
            }
        });

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                String name = groupList.get(i);
                if(isJoined){
                    makeToast("Joining the: " + name + " group chat");
                    makePOSTrequest();      //make request to post a noti to noti-table?????
                    //use toast/websocket to display noti?????
                    if(name.equals("food")){
                        Intent intent = new Intent(FindGroupActivity.this, NotificationsActivity.class);
                        startActivity(intent);
                    }
//                    if(name.equals("clothes")){
//                        Intent intent = new Intent(FindGroupActivity.this, ClothesChatActivity.class);
//                        startActivity(intent);
//                    }
                    //^^^^^^^^^^^^^^continue w all groups
                }
                else{
                    makeToast("You must request to join this chat");
                }
                return false;
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(FindGroupActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });
    }

    private void GET_listofchats (){
//        ArrayList<Integer> UserUD = new ArrayList<>();
//        ArrayList<String> UserWishlist = new ArrayList<>();
        final String URL = URL_JSON_ARRAY + "items?userId=";        //CHANGE

        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("GET Response", response.toString());
                        try {
                            adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, groupList);

                            for (int i = 0; i < response.length(); i++) {
                                JSONObject item = response.getJSONObject(i);
                                //int Userid = item.getInt("userId");
                                groupName = item.getString("item");       //Change

                                groupList.add(groupName);
                                items.add(item);
                            }
                            listView.setAdapter(adapter);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        //responceBox.setText(response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("GET Error", error.toString());
                    }
                }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                headers.put("Content-Type", "application/json");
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

    }

    private void GET_chatpermission() {
        final String URL = URL_JSON_ARRAY  + "items?userId=";//CHANGE
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                URL,
                null,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());

                        String responceMSG = "";

                        try {
                            responceMSG = response.getString("message");

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        if (responceMSG.equals("failure")) {
                            Toast.makeText(getApplicationContext(), "Unable to join group", Toast.LENGTH_LONG).show();
                        }
                        else {
                            Toast.makeText(getApplicationContext(), "Joined group", Toast.LENGTH_LONG).show();
                            boolean b = isJoined;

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

    private void makePOSTrequest() {
        final String URL = URL_JSON_ARRAY + "items";            //CHANGE TO noti table url
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("Joined group: ", groupName);
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.POST,
                URL, jsonObject,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("", response.toString());
                        //msgResponce2.setText(response.toString());
                    }
                }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                VolleyLog.d("", "Error: " + error.getMessage());
            }
        });

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }

    Toast t;
    private void makeToast(String s){
        if(t != null) t.cancel();
        t = Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT);
        t.show();
    }
}