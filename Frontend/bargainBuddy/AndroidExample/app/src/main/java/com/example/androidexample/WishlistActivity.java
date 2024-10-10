package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;

public class WishlistActivity extends AppCompatActivity {

    private TextView homeBTN, msgResponce2, tempBTN;
    private static final String URL_PUT_CREATE_USER = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/put";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wishlist);            // link to Login activity XML

        homeBTN = findViewById(R.id.returnHomeBTN);
        msgResponce2 = findViewById(R.id.responce);
        tempBTN =findViewById(R.id.testBTN);

        /* click listener on login button pressed */
        homeBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendJsonObjReq();
//                    Intent intent1 = new Intent(WishlistActivity.this, MainPageActivity.class);
//                    startActivity(intent1);
                }
        });

        tempBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //sendJsonObjReq();
            }
        });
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

