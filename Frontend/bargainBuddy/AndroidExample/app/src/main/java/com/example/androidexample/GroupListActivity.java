package com.example.androidexample;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;

import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

class GroupListAdapter extends ArrayAdapter<JSONObject> {
    private Context context;
    private ArrayList<JSONObject> groupList;

    public GroupListAdapter(Context context, ArrayList<JSONObject> groupList) {
        super(context, android.R.layout.simple_list_item_1, groupList);
        this.context = context;
        this.groupList = groupList;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(android.R.layout.simple_list_item_1, parent, false);
        }

        JSONObject getGroups = groupList.get(position);
        TextView textView = convertView.findViewById(android.R.id.text1);

        try {
            String message = getGroups.getString("message");
            textView.setText(message);

            boolean isRead = getGroups.getBoolean("read");
            if (!isRead) {
                convertView.setBackgroundColor(ContextCompat.getColor(context, R.color.Primary));
            } else {
                convertView.setBackgroundColor(Color.TRANSPARENT);
            }

            convertView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    try {
                        boolean newReadStatus = !getGroups.getBoolean("read");
                        getGroups.put("read", newReadStatus);

                        notifyDataSetChanged();

                        if (context instanceof GroupListActivity) {
                            ((GroupListActivity) context).updateButtonStates();
                        }

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            });

        } catch (JSONException e) {
            e.printStackTrace();
        }

        return convertView;
    }
}

public class GroupListActivity extends AppCompatActivity implements WebSocketListener {
    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";

    TextView homeBtn, foodBtn, clothesBtn, toysBtn;
    ListView listView;
    GroupListAdapter adapter1;
    ArrayList<JSONObject> groups = new ArrayList<>();
    ArrayList<String> findGroupsList = new ArrayList<>();
    boolean isFoodJoined = false, isClothesJoined = false, isToysJoined = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grouplist);

        homeBtn = findViewById(R.id.returnHome);
        foodBtn = findViewById(R.id.joinFoods);
        clothesBtn = findViewById(R.id.joinClothes);
        toysBtn = findViewById(R.id.joinToys);
        listView = findViewById(R.id.groupsList);

        adapter1 = new GroupListAdapter(GroupListActivity.this, groups);
        listView.setAdapter(adapter1);

        GET_groupsList(4); // Get groups for the user

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));

                JSONObject groupsList = groups.get(position);
                try {
                    makePUTrequest(groupsList.getInt("id"), position); // Make the PUT request
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });

        foodBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String serverUrl = "ws://10.0.2.2:8080/chat/" + "you";

                WebSocketManager2.getInstance().connectWebSocket(serverUrl);     //URL
                WebSocketManager2.getInstance().setWebSocketListener((WebSocketListener) GroupListActivity.this);
                Intent intent = new Intent(GroupListActivity.this, FoodChat.class);
                startActivity(intent);
            }
        });

        clothesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GroupListActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });

        toysBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GroupListActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });


        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GroupListActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });
    }

    private void GET_groupsList(int userId) {
        final String URL = URL_JSON_ARRAY + "notification" + "?userId=" + userId;
        final String testURL = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/get";

        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                testURL,                //URL
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        try {
                            listView = findViewById(R.id.groupsList);

                            for (int i = 0; i < response.length(); i++) {
                                JSONObject item = response.getJSONObject(i);
                                String notification = item.getString("message");
                                findGroupsList.add(notification);
                                groups.add(item);

                                boolean isRead = item.getBoolean("read");

                                if (notification.equals("Food Chat")) {
                                    isFoodJoined = isRead;
                                } else if (notification.equals("Clothes Chat")) {
                                    isClothesJoined = isRead;
                                } else if (notification.equals("Toys Chat")) {
                                    isToysJoined = isRead;
                                }
                            }
                            listView.setAdapter(adapter1);

                            updateButtonStates();

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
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
                return new HashMap<>();
            }
        };

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
    }

    void updateButtonStates() {
        for (JSONObject group : groups) {
            try {
                String message = group.getString("message");
                boolean isRead = group.getBoolean("read");

                if (message.equals("Food Chat")) {
                    isFoodJoined = isRead;
                } else if (message.equals("Clothes Chat")) {
                    isClothesJoined = isRead;
                } else if (message.equals("Toys Chat")) {
                    isToysJoined = isRead;
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        foodBtn.setEnabled(isFoodJoined);
        clothesBtn.setEnabled(isClothesJoined);
        toysBtn.setEnabled(isToysJoined);

        foodBtn.setAlpha(isFoodJoined ? 1f : 0.5f);
        clothesBtn.setAlpha(isClothesJoined ? 1f : 0.5f);
        toysBtn.setAlpha(isToysJoined ? 1f : 0.5f);
    }

    private void makePUTrequest(int id, final int position) {
        final String URL = URL_JSON_ARRAY + "notifications" + "?id=" + id;
        final String testURL = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/put";

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.PUT,
                testURL,            //URL
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("PUT Response", response.toString());

                        try {
                            groups.get(position).put("read", true);  // Mark as read (joined)
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        adapter1.notifyDataSetChanged();

                        updateButtonStates();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("PUT Error", error.toString());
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
                return new HashMap<>();
            }
        };

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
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













//public class GroupListActivity extends AppCompatActivity {
//    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";
//
//    TextView homeBtn, foodBtn, clothesBtn, toysBtn;
//    ListView listView;
//    GroupListAdapter adapter1;
//    ArrayList<JSONObject> groups = new ArrayList<>();
//    ArrayList<String> findGroupsList = new ArrayList<>();
//    int isJoined = 0;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_grouplist);
//
//        homeBtn = findViewById(R.id.returnHome);
//        foodBtn = findViewById(R.id.joinFoods);
//        clothesBtn = findViewById(R.id.joinClothes);
//        toysBtn = findViewById(R.id.joinToys);
//        listView = findViewById(R.id.groupsList);
//
//        adapter1 = new GroupListAdapter(getApplicationContext(), groups);
//        listView.setAdapter(adapter1);
//
//        GET_groupsList(4);
//
//
//        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
//                view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));
//
//                JSONObject groupsList = groups.get(position);
//                try {
//                    makePUTrequest(groupsList.getInt("id"), position);
//                } catch (JSONException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        });
//
////        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
////            @Override
////            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
////                clickedPositions.put(position, !clickedPositions.get(position));
////
////                if (clickedPositions.get(position)) {
////                    view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));
////                } else {
////                    view.setBackgroundColor(Color.TRANSPARENT);
////                }
////
////                JSONObject lists = groups.get(position);
////                try {
////                    makePUTrequest(lists.getInt("id"));
////                } catch (JSONException e) {
////                    throw new RuntimeException(e);
////                }
////            }
////        });
//
//        homeBtn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Intent intent = new Intent(GroupListActivity.this, MainPageActivity.class);
//                startActivity(intent);
//            }
//        });
//    }
//
//    private void GET_groupsList(int userId) {
//        final String URL = URL_JSON_ARRAY + "notification" + "?userId=" + userId;       //change
//
//        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
//                Request.Method.GET,
//                URL,
//                null,
//                new Response.Listener<JSONArray>() {
//                    @Override
//                    public void onResponse(JSONArray response) {
//                        try {
//                            listView = findViewById(R.id.groupsList);
//
//                            for (int i = 0; i < response.length(); i++) {
//                                JSONObject item = response.getJSONObject(i);
//                                String notification = item.getString("message");
//                                findGroupsList.add(notification);
//                                groups.add(item);
//                            }
//                            listView.setAdapter(adapter1);
//
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        Log.e("GET Error", error.toString());
//                    }
//                }) {
//            @Override
//            public Map<String, String> getHeaders() {
//                Map<String, String> headers = new HashMap<>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
//                return headers;
//            }
//
//            @Override
//            protected Map<String, String> getParams() {
//                return new HashMap<>();
//            }
//        };
//
//        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
//    }
//
//    private void makePUTrequest(int id, final int position) {
//        final String URL = URL_JSON_ARRAY + "notifications" + "?id=" + id;      //change
//
//        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
//                Request.Method.PUT,
//                URL,
//                null,
//                new Response.Listener<JSONObject>() {
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        Log.d("PUT Response", response.toString());
//
//                        try {
//                            groups.get(position).put("read", true);
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }
//                        adapter1.notifyDataSetChanged();
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        Log.e("PUT Error", error.toString());
//                    }
//                }) {
//            @Override
//            public Map<String, String> getHeaders() {
//                Map<String, String> headers = new HashMap<>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
//                return headers;
//            }
//
//            @Override
//            protected Map<String, String> getParams() {
//                return new HashMap<>();
//            }
//        };
//
//        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
//    }
//}



















//package com.example.androidexample;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.util.Log;
//import android.view.View;
//import android.widget.AdapterView;
//import android.widget.ArrayAdapter;
//import android.widget.ListView;
//import android.widget.TextView;
//import android.widget.Toast;
//import androidx.appcompat.app.AppCompatActivity;
//import com.android.volley.AuthFailureError;
//import com.android.volley.Request;
//import com.android.volley.Response;
//import com.android.volley.VolleyError;
//import com.android.volley.VolleyLog;
//import com.android.volley.toolbox.JsonArrayRequest;
//import com.android.volley.toolbox.JsonObjectRequest;
//import org.json.JSONArray;
//import org.json.JSONException;
//import org.json.JSONObject;
//import java.util.ArrayList;
//import java.util.HashMap;
//import java.util.Map;
//
//public class FindGroupActivity extends AppCompatActivity {
//
//    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";
//
//    boolean isJoined = false;
//    String groupName;
//
//    ListView listView;
//    TextView homeBtn;
//
//    ArrayAdapter<String> adapter;
//    ArrayList<String> groupList = new ArrayList<>();
//    ArrayList<JSONObject> items = new ArrayList<>();
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_findgroup);
//
//        homeBtn = findViewById(R.id.returnHome);
//        listView = findViewById(R.id.groupOptions);
//
////        groupList.add("food");
////        groupList.add("clothes");
////        groupList.add("drinks");
////        groupList.add("furniture");
////        groupList.add("toys and games");
//
//        adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, groupList);
//        listView.setAdapter(adapter);
//
//        GET_listofchats();       //to display list of group chats auto
//
//        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
//                String name = groupList.get(i);
//                GET_chatpermission();       //to join group
//                makeToast("Requested to join the: " + name + " group chat");
//            }
//        });
//
//        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
//            @Override
//            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
//                String name = groupList.get(i);
//                if(isJoined){
//                    makeToast("Joining the: " + name + " group chat");
//                    makePOSTrequest();      //make request to post a noti to noti-table?????
//                    //use toast/websocket to display noti?????
//                    if(name.equals("food")){
//                        Intent intent = new Intent(FindGroupActivity.this, NotificationsActivity.class);
//                        startActivity(intent);
//                    }
////                    if(name.equals("clothes")){
////                        Intent intent = new Intent(FindGroupActivity.this, ClothesChatActivity.class);
////                        startActivity(intent);
////                    }
//                    //^^^^^^^^^^^^^^continue w all groups
//                }
//                else{
//                    makeToast("You must request to join this chat");
//                }
//                return false;
//            }
//        });
//
//        homeBtn.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                Intent intent = new Intent(FindGroupActivity.this, MainPageActivity.class);
//                startActivity(intent);
//            }
//        });
//    }
//
//    private void GET_listofchats (){
////        ArrayList<Integer> UserUD = new ArrayList<>();
////        ArrayList<String> UserWishlist = new ArrayList<>();
//        final String URL = URL_JSON_ARRAY + "items?userId=";        //CHANGE
//
//        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
//                Request.Method.GET,
//                URL,
//                null, // Pass null as the request body since it's a GET request
//                new Response.Listener<JSONArray>() {
//                    @Override
//                    public void onResponse(JSONArray response) {
//                        Log.d("GET Response", response.toString());
//                        try {
//                            adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, groupList);
//
//                            for (int i = 0; i < response.length(); i++) {
//                                JSONObject item = response.getJSONObject(i);
//                                //int Userid = item.getInt("userId");
//                                groupName = item.getString("item");       //Change
//
//                                groupList.add(groupName);
//                                items.add(item);
//                            }
//                            listView.setAdapter(adapter);
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }
//                        //responceBox.setText(response.toString());
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        Log.e("GET Error", error.toString());
//                    }
//                }) {
//            @Override
//            public Map<String, String> getHeaders() {
//                Map<String, String> headers = new HashMap<>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
//                return headers;
//            }
//
//            @Override
//            protected Map<String, String> getParams() {
//                Map<String, String> params = new HashMap<>();
////                params.put("param1", "value1");
////                params.put("param2", "value2");
//                return params;
//            }
//        };
//
//    }
//
//    private void GET_chatpermission() {
//        final String URL = URL_JSON_ARRAY  + "items?userId=";//CHANGE
//        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
//                Request.Method.GET,
//                URL,
//                null,
//                new Response.Listener<JSONObject>() {
//
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        Log.d("Volley Response", response.toString());
//
//                        String responceMSG = "";
//
//                        try {
//                            responceMSG = response.getString("message");
//
//                        } catch (JSONException e) {
//                            e.printStackTrace();
//                        }
//
//                        if (responceMSG.equals("failure")) {
//                            Toast.makeText(getApplicationContext(), "Unable to join group", Toast.LENGTH_LONG).show();
//                        }
//                        else {
//                            Toast.makeText(getApplicationContext(), "Joined group", Toast.LENGTH_LONG).show();
//                            boolean b = isJoined;
//
//                        }
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        Log.e("Volley Error", error.toString());
//                    }
//                }
//        ) {
//            @Override
//            public Map<String, String> getHeaders() throws AuthFailureError {
//                HashMap<String, String> headers = new HashMap<String, String>();
////                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
////                headers.put("Content-Type", "application/json");
//                return headers;
//            }
//
//            @Override
//            protected Map<String, String> getParams() {
//                Map<String, String> params = new HashMap<String, String>();
////                params.put("param1", "value1");
////                params.put("param2", "value2");
//                return params;
//            }
//        };
//
//        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
//    }
//
//    private void makePOSTrequest() {
//        final String URL = URL_JSON_ARRAY + "items";            //CHANGE TO noti table url
//        JSONObject jsonObject = new JSONObject();
//        try {
//            jsonObject.put("Joined group: ", groupName);
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//
//        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.POST,
//                URL, jsonObject,
//                new Response.Listener<JSONObject>() {
//
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        Log.d("", response.toString());
//                        //msgResponce2.setText(response.toString());
//                    }
//                }, new Response.ErrorListener() {
//
//            @Override
//            public void onErrorResponse(VolleyError error) {
//                VolleyLog.d("", "Error: " + error.getMessage());
//            }
//        });
//
//        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
//    }
//
//    Toast t;
//    private void makeToast(String s){
//        if(t != null) t.cancel();
//        t = Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT);
//        t.show();
//    }
//}