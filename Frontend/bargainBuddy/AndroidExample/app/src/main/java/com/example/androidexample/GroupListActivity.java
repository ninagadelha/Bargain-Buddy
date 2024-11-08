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
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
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

//            convertView.setOnClickListener(new View.OnClickListener() {
//                @Override
//                public void onClick(View view) {
//                    try {
//                        boolean newReadStatus = !getGroups.getBoolean("read");
//                        getGroups.put("read", newReadStatus);
//
//                        notifyDataSetChanged();
//
//                        if (context instanceof GroupListActivity) {
//                            ((GroupListActivity) context).updateButtonStates();
//                        }
//
//                    } catch (JSONException e) {
//                        e.printStackTrace();
//                    }
//                }
//            });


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
                    updateIsJoined(groupsList.getInt("id"), position);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        foodBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                makePOSTrequest("You joined: Food Group");
                String serverUrl = "ws://10.0.2.2:8080/chat/1/" + "nina";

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

    void updateIsJoined(int id, final int position) {
        final String URL = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/put";
        JSONObject jsonObject = new JSONObject();

        try {
            JSONObject group = groups.get(position);
            boolean newReadStatus = !group.getBoolean("read");

            Log.d("PUT Request", "Sending data: " + jsonObject.toString());

            jsonObject.put("id", id);
            jsonObject.put("read", newReadStatus);

        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.PUT,
                URL,
                jsonObject,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            Log.d("PUT Response", response.toString()); // Log response

                            // Update the local list based on response (optional)
                            groups.get(position).put("read", !groups.get(position).getBoolean("read"));
                            adapter1.notifyDataSetChanged();

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("PUT Error", error.toString());
                        // Add user feedback (e.g., Toast)
                        Toast.makeText(GroupListActivity.this, "Failed to update status", Toast.LENGTH_SHORT).show();
                    }
                }) {

            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Content-Type", "application/json");
                // Optional: Add Authorization header if necessary
                // headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                return headers;
            }
        };

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }

    private void makePOSTrequest(String noti) {
        final String URL = URL_JSON_ARRAY + "items";            //change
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

    @Override
    public void onWebSocketMessage(String message) {}

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {}

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {}

    @Override
    public void onWebSocketError(Exception ex) {}
}
