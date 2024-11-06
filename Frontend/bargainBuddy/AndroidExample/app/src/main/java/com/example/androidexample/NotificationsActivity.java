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
import com.android.volley.toolbox.JsonArrayRequest;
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
    SparseBooleanArray clickedPositions = new SparseBooleanArray();
    Boolean isRead = false;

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

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                //String name = notiList.get(i);
                clickedPositions.put(position, !clickedPositions.get(position));

                if(clickedPositions.get(position)){
                    view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));
                }
//                if(isRead){
//                    view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));
//                }
                else{
                    view.setBackgroundColor(Color.TRANSPARENT);
                }
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(NotificationsActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });

        GET_notificationsList();
    }

    private void GET_notificationsList() {
        ArrayList<String> notiList = new ArrayList<>();
        final String URL = URL_JSON_ARRAY + "items?userId=";        //change

        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("GET Response", response.toString());
                        try {
                            adapter1 = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, notiList);

                            for (int i = 0; i < response.length(); i++) {
                                JSONObject item = response.getJSONObject(i);
                                String notification = item.getString("TODO");       //change
                                isRead = Boolean.valueOf(item.getString("TODO"));
                                notiList.add(notification);
                                items.add(item);
                            }
                            listView.setAdapter(adapter1);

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
}