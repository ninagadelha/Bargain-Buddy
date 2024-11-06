package com.example.androidexample;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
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

public class NotificationsActivity extends AppCompatActivity {
    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";
    TextView homeBtn;

    ListView listView;
    ArrayAdapter<String> adapter1;
    ArrayList<String> notiList = new ArrayList<>();
    ArrayList<JSONObject> items = new ArrayList<>();
    ArrayList<JSONObject> notifications = new ArrayList<>();
    SparseBooleanArray clickedPositions = new SparseBooleanArray();
    boolean isRead = false;

    private Context context;
    //private List<YourItemType> items;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        homeBtn = findViewById(R.id.returnHome);

        listView = findViewById(R.id.notifList);
        adapter1 = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, notiList);
        listView.setAdapter(adapter1);

        GET_notificationsList(4);



        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                clickedPositions.put(position, !clickedPositions.get(position));

                if(clickedPositions.get(position)){
                    view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));
                }
                else{
                    view.setBackgroundColor(Color.TRANSPARENT);
                }

                JSONObject noti = notifications.get(position);
                try {
                    makePUTrequest(noti.getInt("id"));
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }

//                boolean isRead;
//                try {
//                    isRead = noti.getBoolean("read");
//                } catch (JSONException e) {
//                    throw new RuntimeException(e);
//                }
//                    if (isRead) {
//                        view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));
//                    } else {
//                        view.setBackgroundColor(Color.TRANSPARENT);
//                    }

//                GET_notificationsList(4);
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(NotificationsActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });

    }

    private void GET_notificationsList(int userId) {
        ArrayList<String> notiList = new ArrayList<>();
        final String URL = URL_JSON_ARRAY + "notification" + "?userId=" + 4;        //change

        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("GET Response", response.toString());
                        try {
                            listView = findViewById(R.id.notifList);
                            adapter1 = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, notiList);

                            for (int i = 0; i < response.length(); i++) {
                                JSONObject item = response.getJSONObject(i);
                                String notification = item.getString("message");       //change
                                isRead = item.getBoolean("read");
                                isRead = Boolean.valueOf(item.getBoolean("read"));
                                notiList.add(notification);
                                notifications.add(item);
//                                if(item.getBoolean("read")) {
//                                    listView.getChildAt(i).setBackgroundColor(ContextCompat.getColor(listView.getContext(), R.color.Primary));
//                                }
//                                listView.setBackgroundColor(ContextCompat.getColor(listView.getContext(), R.color.Primary));
//                                clickedPositions.put(i, !clickedPositions.get(i));
//                                if(clickedPositions.get(i)){
//                                    view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));
//                                }
//                                else{
//                                    view.setBackgroundColor(Color.TRANSPARENT);
//                                }
                            }
//                            listView.getChildAt(0).setBackgroundColor();
                            listView.setAdapter(adapter1);
//                            for(int i = 0; i < notifications.size(); i++) {
//                                if(notifications.get(i).getBoolean("read")) {
////                                    listView.getItemAtPosition(i)
////                                    listView.getItemAtPosition(i).
//                                    adapter1.getView(i, listView.getChildAt(i), listView).setBackgroundColor(Color.RED);
//                                }
//                            }
//                            for (int i = 0; i < notifications.size(); i++) {
//                                if (notifications.get(i).getBoolean("read")) {
//                                    // Access the child view for the given position
//                                    View itemView = listView.getChildAt(i - listView.getFirstVisiblePosition());
//
//                                    if (itemView != null) {
//                                        // Set the background color of the item view
//                                        itemView.setBackgroundColor(Color.RED);
//                                    }
//                                }
//                            }
//                            listView.setAdapter(adapter1);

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

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
    }

    private void makePUTrequest(int id) {

        ArrayList<Integer> UserUD =  new ArrayList<>();
        ArrayList<String> UserWishlist = new ArrayList<>();
        final String URL = URL_JSON_ARRAY + "notifications" + "?id=" + id;

        JSONObject jsonObject = new JSONObject();
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.PUT,
                URL,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("GET Response", response.toString());
//                        responceBox.setText(response.toString());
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

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }
}