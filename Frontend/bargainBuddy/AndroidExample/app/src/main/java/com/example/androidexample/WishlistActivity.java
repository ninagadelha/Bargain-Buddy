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

public class WishlistActivity extends AppCompatActivity {

    private TextView homeBTN, msgResponce2, tempBTN, getListBTN;
    //private static final String URL_PUT_CREATE_USER = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/put";
    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";    //allItems
    //http://coms-3090-027.class.las.iastate.edu:8080/items

    ListView listView;
    ArrayList<String> items;
    ArrayAdapter<String> adapter;
    ArrayList<String> UserWishlist = new ArrayList<>();

    EditText input1;
    ImageView enter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wishlist);

        input1 = findViewById(R.id.input1);
        enter = findViewById(R.id.add1);
        listView = findViewById(R.id.listview1);

//        items = new ArrayList<>();
//        items.add("Rice");
//        items.add("Bread");
//        items.add("Milk");
//        items.add("Eggs");
//        items.add("Ham");

//        adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, items);
//        listView.setAdapter(adapter);

//        tempBTN = findViewById(R.id.testBTN);
        homeBTN = findViewById(R.id.returnHomeBTN);
        getListBTN = findViewById(R.id.getWishlist1);
        //msgResponce2 = findViewById(R.id.responce);

//        tempBTN.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                sendJsonObjReq();
//            }
//        });

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String name = UserWishlist.get(i);
                makeToast(name);
            }
        });

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                makeToast("Removed: " + UserWishlist.get(i));
                removeItem(i);
                return false;
            }
        });

        enter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = input1.getText().toString();
                if(text == null || text.length() == 0){
                   makeToast("Enter an item");
                }
                else{
                    addItem(text);
                    input1.setText("");
                    makeToast("Added: " + text);
                }
            }
        });

        getListBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeGETrequest(4);
            }
        });

        homeBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    Intent intent1 = new Intent(WishlistActivity.this, MainPageActivity.class);
                    startActivity(intent1);
                }
        });

    }

    public void removeItem(int remover){
        UserWishlist.remove(remover);
        listView.setAdapter(adapter);
    }

    public void addItem(String item){
        UserWishlist.add(item);
        listView.setAdapter(adapter);
    }

    Toast t;
    private void makeToast(String s){
        if(t != null) t.cancel();
        t = Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT);
        t.show();
    }


    private void makeGETrequest() {

        ArrayList<Integer> UserUD =  new ArrayList<>();
        //ArrayList<String> UserWishlist = new ArrayList<>();
        //ArrayList<Integer> itemPrices = new ArrayList<>();
//        int user = 4;
//        final String URL = URL_JSON_ARRAY + "?userId=" + user;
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
                                //int itemPrice = item.getInt("price"); // Adjust the key as per your JSON structure

                                UserWishlist.add(itemName);
                                adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, UserWishlist);
                                listView.setAdapter(adapter);

                                //itemPrices.add(itemPrice);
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

    private void makeGETrequest(int userId) {

        ArrayList<Integer> UserUD =  new ArrayList<>();
        ArrayList<String> UserWishlist = new ArrayList<>();
        //ArrayList<Integer> itemPrices = new ArrayList<>();
//        int user = 4;
        final String URL = URL_JSON_ARRAY + "items?userId=" + userId;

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
                                //int itemPrice = item.getInt("price"); // Adjust the key as per your JSON structure

                                UserWishlist.add(itemName);
                                adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, UserWishlist);
                                listView.setAdapter(adapter);

                                //itemPrices.add(itemPrice);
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

    private void ConfirmList() {
        Toast.makeText(getApplicationContext(), "Getting Wishlist", Toast.LENGTH_LONG).show();
    }






//    public void deleteData() {
//        final String URL = URL_JSON_ARRAY + "items/" + itemId;
//
//        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, URL, null,
//                new Response.Listener<JSONObject>() {
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        DisplayMessage();
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        // Handle error
//                        error.printStackTrace();
//                    }
//                });
//
//        // Add the request to the RequestQueue.
//        Volley.newRequestQueue(this).add(jsonObjectRequest);
//    }
//
//    private void DisplayMessage() {
//        Toast.makeText(getApplicationContext(), "Account Deleted", Toast.LENGTH_LONG).show();
//    }














//    private void sendJsonObjReq() {
//        JSONObject jsonObject = new JSONObject();
//        try {
//
//            //input your API parameters
//            jsonObject.put("name", "nina");
//            jsonObject.put("emailId", "ngadelha@iastate.edu");
//            jsonObject.put("ifActive", true);
//
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//
//        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.PUT,
//                URL_PUT_CREATE_USER, jsonObject,
//                new Response.Listener<JSONObject>() {
//
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        Log.d("", response.toString());
//                        msgResponce2.setText(response.toString());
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
//        UpdateWishList();
//    }
//
//    private void UpdateWishList() {
//        Toast.makeText(getApplicationContext(), "Updating Wishlist", Toast.LENGTH_LONG).show();
//    }
}

