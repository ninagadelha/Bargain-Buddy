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

/**
 * This class is for the adapter used on the notifications list. This class is mainly to setup
 * the listView and ensure it has the functionalities the adapter allows it to have. Here, we also
 * establish the 'isRead' boolean, which is used to determine the color of the notification. If
 * a notification is read, the background color of the column view will be transparent. If is has
 * not been read, the background will display as green. A user can change the color/variable by
 * clicking on a notification.
 */
class NotificationAdapter extends ArrayAdapter<JSONObject> {
    private Context context;
    private ArrayList<JSONObject> notifications;

    /**
     * This constructor simply sets variables equal to eachother
     * @param context
     * @param notifications
     */
    public NotificationAdapter(Context context, ArrayList<JSONObject> notifications) {
        super(context, android.R.layout.simple_list_item_1, notifications);
        this.context = context;
        this.notifications = notifications;
    }

    /**
     * This methods also aids in allowing the listView to function with complex actions. It
     * mainly uses the listview to determine what notification has been interacted with, in order
     * to changes the color/read status.
     * @param position
     * @param convertView
     * @param parent
     * @return convertView
     */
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

/**
 * This Class is where the logic for notifications is used. It sets all buttons/views to display
 * and function correctly on open. It also contains requests needed in order to manipulate the
 * notifications listView when certain actions have been completed.
 */
public class NotificationsActivity extends AppCompatActivity {

    /**
     * Basic homepage URL for our server, specified more clearly in requests
     */
    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";

    /**
     * This is the button a user can interact with if they wish to return to the homepage
     */
    TextView homeBtn;

    /**
     * This is the listview where notifications will be displayed
     */
    ListView listView;

    /**
     * This is the adapter used with the listView in order to obtain more completx functionality
     */
    NotificationAdapter adapter1;

    /**
     * This is the JSN Obj used to format/edit info from the backend (used during requests)
     */
    ArrayList<JSONObject> notifications = new ArrayList<>();

    /**
     * This is used to obtain the notifications (each a String) that will make up the
     * notifications table
     */
    ArrayList<String> notiList = new ArrayList<>();

    /**
     * This is the basic OnCreate method. It is used to setup buttons with their OnClickListeners
     * as well as calls the GET request on open. This will allow the notifications list to be
     * displayed without the user having to prompt for it. It also calls the PUT request to update
     * the 'isRead' and therefore, color of the listView item background.
     * @param savedInstanceState
     */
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

                JSONObject noti = notifications.get(position);
                try {
                    makePUTrequest(noti.getInt("id"), position);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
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
    }

    /**
     * This GET request is used to obtain the notifications list on open. Using a JSN Array,
     * we take all the 'messages' and load them into our listview/adapter.
     * @param userId
     */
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

    /**
     * This PUT request is used to update the 'read' variable (in backend table). When a user
     * clicks on an item, it sends the PUT request to update that item's 'read' value to be true.
     * Once the 'read' value is true, the color of the notification changes (in class above).
     * @param id
     * @param position
     */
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
