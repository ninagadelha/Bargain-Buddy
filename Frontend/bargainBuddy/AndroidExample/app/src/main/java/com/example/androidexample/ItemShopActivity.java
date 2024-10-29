package com.example.androidexample;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
//saftey
//testing

public class ItemShopActivity extends AppCompatActivity {

    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";
    private TextView homeBTN, msgResponce2, tempBTN, getListBTN;//allItems
    ListView listView;
    EditText input1;

    ArrayAdapter<String> adapter;
    ArrayList<String> categoryList = new ArrayList<>();
    ArrayList<JSONObject> items = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_itemshop);

        input1 = findViewById(R.id.input1);
        listView = findViewById(R.id.listview1);
        adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, categoryList);
        listView.setAdapter(adapter);
        homeBTN = findViewById(R.id.returnHomeBTN);
        getListBTN = findViewById(R.id.getWishlist1);
        makeGETrequest();

        getListBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeGETrequest(input1.getText().toString());
            }
        });

        homeBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(ItemShopActivity.this, MainPageActivity.class);
                startActivity(intent1);
            }
        });

    }

    Toast t;
    private void makeToast(String s){
        if(t != null) t.cancel();
        t = Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT);
        t.show();
    }

    private void makeGETrequest() {

        ArrayList<Integer> UserUD =  new ArrayList<>();
        final String URL = URL_JSON_ARRAY + "allItems";

        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("GET Response", response.toString());
                        try {
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject item = response.getJSONObject(i);
                                int Userid = item.getInt("userId");
                                String itemName = item.getString("item"); // Adjust the key as per your JSON structure

                                categoryList.add(itemName);
                                adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, categoryList);
                                listView.setAdapter(adapter);

                            }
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

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
        ConfirmList();
    }

    private void makeGETrequest(String category) {

        ArrayList<String> UserWishlist = new ArrayList<>();
        final String URL = URL_JSON_ARRAY + "items/category" + "?category=" + category;

        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("GET Response", response.toString());
                        try {
                            adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, UserWishlist);

                            for (int i = 0; i < response.length(); i++) {
                                JSONObject item = response.getJSONObject(i);
                                String itemName = item.getString("item"); // Adjust the key as per your JSON structure

                                UserWishlist.add(itemName);
                                items.add(item);

                            }
                            listView.setAdapter(adapter);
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
                Map<String, String> params = new HashMap<>();
//                params.put("param1", "value1");
//                params.put("param2", "value2");
                return params;
            }
        };

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
        ConfirmList();
    }

    private void ConfirmList() {
        Toast.makeText(getApplicationContext(), "Displaying items per category", Toast.LENGTH_LONG).show();
    }
}