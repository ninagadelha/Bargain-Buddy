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

    int id;

    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";
    private TextView homeBTN, getListBTN;//allItems

    EditText itemToAdd;
    ImageView addItemToShop;


    static ListAdapterView adapter;
    ArrayList<String> categoryList = new ArrayList<>();
    ArrayList<JSONObject> items = new ArrayList<>();
    static ArrayList<String> itemShopList;
    static ListView listView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_itemshop);

        homeBTN = findViewById(R.id.returnHomeBTN);
        getListBTN = findViewById(R.id.getItemStock);
        itemToAdd = findViewById(R.id.addNewItem);
        addItemToShop = findViewById(R.id.BTNaddItem);

        listView = findViewById(R.id.listview1);
        itemShopList = new ArrayList<>();
        itemShopList.add("apple: 2");
        itemShopList.add("banana: 3");
        itemShopList.add("strawberry: 1");
        itemShopList.add("pear: 5");
        itemShopList.add("blueberry: 2");
        adapter = new ListAdapterView(getApplicationContext(), itemShopList);
        listView.setAdapter(adapter);
        //makeGETrequest();

        addItemToShop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = itemToAdd.getText().toString();
                if(text == null || text.length() == 0){
                    makeToast("Enter an item");
                }
                else{
                    makePOSTrequest(text);
                    //addItem(text);
                    itemToAdd.setText("");
                    makeToast("Added: " + text);
                }
            }
        });

        getListBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //makeGETrequest(addNewItem.getText().toString());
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

    public static void addItem(String item){
        itemShopList.add(item);
        listView.setAdapter(adapter);
    }

    public static void removeItem(String item){
        itemShopList.remove(item);
        listView.setAdapter(adapter);
    }

//    public static void removeItem(int remover) throws JSONException {
//        JSONObject item = items.get(remover);
//        if(item == null)
//            return;
//        makeDELETErequest(item.getInt("id"));       //maybe change??
//        itemShopList.remove(remover);
//        items.remove(remover);
//        listView.setAdapter(adapter);
//    }

    private void makePOSTrequest(String name) {
        final String URL = URL_JSON_ARRAY + "items";            //CHANGE TO RETAILER INV. URL
        JSONObject jsonObject = new JSONObject();
        try {

            //input your API parameters
            jsonObject.put("userId", 4);
            jsonObject.put("item", name);
            jsonObject.put("price", 0);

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

    public void makeDELETErequest(int itemId) {
        final String URL = URL_JSON_ARRAY + "items/" + itemId;      //change
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, URL, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("", response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error
                        error.printStackTrace();
                    }
                });

        // Add the request to the RequestQueue.
        Volley.newRequestQueue(this).add(jsonObjectRequest);
    }

    private void makePUTrequest(String listname) {
//        int id = 0;
//        final String URL = URL_JSON_ARRAY + "wishlist/" + "?userId=" + 4;
        JSONObject jsonObject = new JSONObject();
//        try {
//
//            //input your API parameters
//            jsonObject.put("userId", 4);
//            jsonObject.put("item", id);
//            jsonObject.put("price", 0);
//
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.GET,
                URL_JSON_ARRAY + "wishlist" + "?userId=" + 4, null,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            id = response.getInt("id");
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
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

        //input your API parameters
        try{
            jsonObject.put("userId", 4);
            jsonObject.put("listName", listname);
            jsonObject.put("total", 0);

        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjReq1 = new JsonObjectRequest(Request.Method.PUT,
                URL_JSON_ARRAY + "wishlist/" + id, jsonObject,       //change
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
//                        try {
//                            //id = response.getInt("userId");
//                        } catch (JSONException e) {
//                            throw new RuntimeException(e);
//                        }
                        Log.d("", response.toString());
                        //msgResponce2.setText(response.toString());
                    }
                }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                VolleyLog.d("", "Error: " + error.getMessage());
            }
        });
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq1);
    }




//    private void makeGETrequest() {
//
//        ArrayList<Integer> UserUD =  new ArrayList<>();
//        final String URL = URL_JSON_ARRAY + "allItems";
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
//                            for (int i = 0; i < response.length(); i++) {
//                                JSONObject item = response.getJSONObject(i);
//                                int Userid = item.getInt("userId");
//                                String itemName = item.getString("item"); // Adjust the key as per your JSON structure
//
//                                categoryList.add(itemName);
//                                adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, categoryList);
//                                listView.setAdapter(adapter);
//
//                            }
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
//        // Adding request to request queue
//        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
//        ConfirmList();
//    }
//
//    private void makeGETrequest(String category) {
//
//        ArrayList<String> UserWishlist = new ArrayList<>();
//        final String URL = URL_JSON_ARRAY + "items/category" + "?category=" + category;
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
//                            adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, UserWishlist);
//
//                            for (int i = 0; i < response.length(); i++) {
//                                JSONObject item = response.getJSONObject(i);
//                                String itemName = item.getString("item"); // Adjust the key as per your JSON structure
//
//                                UserWishlist.add(itemName);
//                                items.add(item);
//
//                            }
//                            listView.setAdapter(adapter);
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
//                Map<String, String> params = new HashMap<>();
////                params.put("param1", "value1");
////                params.put("param2", "value2");
//                return params;
//            }
//        };
//
//        // Adding request to request queue
//        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
//        ConfirmList();
//    }
//
//    private void ConfirmList() {
//        Toast.makeText(getApplicationContext(), "Updating store items and stock", Toast.LENGTH_LONG).show();
//    }
}