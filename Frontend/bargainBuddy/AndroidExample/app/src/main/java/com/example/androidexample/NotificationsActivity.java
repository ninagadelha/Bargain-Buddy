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
import com.android.volley.toolbox.JsonObjectRequest;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


class NotificationAdapter extends ArrayAdapter<JSONObject> {
    private Context context;
    private ArrayList<JSONObject> notifications;

    public NotificationAdapter(Context context, ArrayList<JSONObject> notifications) {
        super(context, android.R.layout.simple_list_item_1, notifications);
        this.context = context;
        this.notifications = notifications;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(android.R.layout.simple_list_item_1, parent, false);
        }

        JSONObject notification = notifications.get(position);
        TextView textView = convertView.findViewById(android.R.id.text1);

        try {
            String message = notification.getString("message");
            textView.setText(message);

            boolean isRead = notification.getBoolean("read");
            if (!isRead) {
                convertView.setBackgroundColor(ContextCompat.getColor(context, R.color.Primary));
            } else {
                convertView.setBackgroundColor(Color.TRANSPARENT);
            }

        } catch (JSONException e) {
            e.printStackTrace();
        }

        return convertView;
    }
}

public class NotificationsActivity extends AppCompatActivity {
    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";

    TextView homeBtn;
    ListView listView;
    NotificationAdapter adapter1;
    ArrayList<JSONObject> notifications = new ArrayList<>();
    ArrayList<String> notiList = new ArrayList<>();

    SparseBooleanArray clickedPositions = new SparseBooleanArray();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notifications);

        homeBtn = findViewById(R.id.returnHome);
        listView = findViewById(R.id.notifList);

        adapter1 = new NotificationAdapter(getApplicationContext(), notifications);
        listView.setAdapter(adapter1);

        GET_notificationsList(5);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));

//                clickedPositions.put(position, !clickedPositions.get(position));
//
//                if (clickedPositions.get(position)) {
//                    view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));
//                } else {
//                    view.setBackgroundColor(Color.TRANSPARENT);
//                }
                JSONObject noti = notifications.get(position);
                try {
                    makePUTrequest(noti.getInt("id"), position);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });

//        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
//                clickedPositions.put(position, !clickedPositions.get(position));
//
//                if (clickedPositions.get(position)) {
//                    view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));
//                } else {
//                    view.setBackgroundColor(Color.TRANSPARENT);
//                }
//
//                JSONObject noti = notifications.get(position);
//                try {
//                    makePUTrequest(noti.getInt("id"));
//                } catch (JSONException e) {
//                    throw new RuntimeException(e);
//                }
//            }
//        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(NotificationsActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });
    }

    private void GET_notificationsList(int userId) {
        final String URL = URL_JSON_ARRAY + "notification" + "?userId=" + userId;

        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        try {
                            listView = findViewById(R.id.notifList);

                            for (int i = 0; i < response.length(); i++) {
                                JSONObject item = response.getJSONObject(i);
                                String notification = item.getString("message");
                                notiList.add(notification);
                                notifications.add(item);
                            }
                            listView.setAdapter(adapter1);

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

//    private void makePUTrequest(int id) {
//        final String URL = URL_JSON_ARRAY + "notifications" + "?id=" + id;
//
//        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
//                Request.Method.PUT,
//                URL,
//                null,
//                new Response.Listener<JSONObject>() {
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        Log.d("PUT Response", response.toString());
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


    private void makePUTrequest(int id, final int position) {
        final String URL = URL_JSON_ARRAY + "notifications" + "?id=" + id;

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.PUT,
                URL,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("PUT Response", response.toString());

                        try {
                            notifications.get(position).put("read", true);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        adapter1.notifyDataSetChanged();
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
}
