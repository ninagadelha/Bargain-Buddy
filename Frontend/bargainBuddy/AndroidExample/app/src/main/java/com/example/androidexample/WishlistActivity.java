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
import com.android.volley.toolbox.JsonObjectRequest;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class WishlistActivity extends AppCompatActivity {

    private TextView homeBTN, msgResponce2, tempBTN;
    private static final String URL_PUT_CREATE_USER = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/put";

    ListView listView;
    ArrayList<String> items;
    ArrayAdapter<String> adapter;

    EditText input;
    ImageView enter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wishlist);

        input = findViewById(R.id.input);
        enter = findViewById(R.id.add);
        listView = findViewById(R.id.listview);

        items = new ArrayList<>();
        items.add("Rice");
        items.add("Bread");
        items.add("Milk");
        items.add("Eggs");
        items.add("Ham");

        adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, items);
        listView.setAdapter(adapter);


//        tempBTN = findViewById(R.id.testBTN);
        homeBTN = findViewById(R.id.returnHomeBTN);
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
                String name = items.get(i);
                makeToast(name);
            }
        });

        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long l) {
                makeToast("Removed: " + items.get(i));
                removeItem(i);
                return false;
            }
        });

        enter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = input.getText().toString();
                if(text == null || text.length() == 0){
                   makeToast("Enter an item");
                }
                else{
                    addItem(text);
                    input.setText("");
                    makeToast("Added: " + text);
                }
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
        items.remove(remover);
        listView.setAdapter(adapter);
    }

    public void addItem(String item){
        items.add(item);
        listView.setAdapter(adapter);
    }

    Toast t;
    private void makeToast(String s){
        if(t != null) t.cancel();
        t = Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT);
        t.show();
    }

    private void sendJsonObjReq() {
        JSONObject jsonObject = new JSONObject();
        try {

            //input your API parameters
            jsonObject.put("name", "nina");
            jsonObject.put("emailId", "ngadelha@iastate.edu");
            jsonObject.put("ifActive", true);

        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.PUT,
                URL_PUT_CREATE_USER, jsonObject,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("", response.toString());
                        msgResponce2.setText(response.toString());
                    }
                }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                VolleyLog.d("", "Error: " + error.getMessage());
            }
        });

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
        UpdateWishList();
    }

    private void UpdateWishList() {
        Toast.makeText(getApplicationContext(), "Updating Wishlist", Toast.LENGTH_LONG).show();
    }
}

