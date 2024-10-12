package com.example.androidexample;




import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;



public class OptionsActivity extends AppCompatActivity {


    private static final String URL_POST = "coms-3090-027.class.las.iastate.edu:8080/users/login";

    TextView messagesBtn, shopBtn, homeBtn, signOut, postBtn, tvResponse, wishListBtn;
    EditText  postField;
    String postMessage;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_optionspage);

        messagesBtn = findViewById(R.id.messages);
        shopBtn = findViewById(R.id.shop);
        homeBtn = findViewById(R.id.returnHome);

        signOut = findViewById(R.id.signOut);
        postBtn = findViewById(R.id.Posting);
        postField = findViewById(R.id.postMessage);

        wishListBtn = findViewById(R.id.wishList);


        shopBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent3 = new Intent(OptionsActivity.this, ConvoTypeActivity.class);
                startActivity(intent3);
            }
        });


        messagesBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent2 = new Intent(OptionsActivity.this, ConvoTypeActivity.class);
                startActivity(intent2);
            }
        });

        wishListBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent3 = new Intent(OptionsActivity.this, WishlistActivity.class);
                startActivity(intent3);
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });

        signOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OptionsActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });



        postBtn.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                postMessage = postField.getText().toString().trim();
                if (TextUtils.isEmpty(postMessage)) {
                    postField.setError("Please write something to your community");
                    postField.requestFocus();
                    return;
                }
              else {

                    Intent intent = new Intent(OptionsActivity.this, OptionsActivity.class);
                    startActivity(intent);
                }

            }
        });


    }

    private void postRequest() {

        // Convert input to JSONObject
        JSONObject postBody = null;
        try{
            // etRequest should contain a JSON object string as your POST body
            // similar to what you would have in POSTMAN-body field
            // and the fields should match with the object structure of @RequestBody on sb
            postBody = new JSONObject(postField.getText().toString());
        } catch (Exception e){
            e.printStackTrace();
        }

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.POST,
                URL_POST,
                postBody,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        tvResponse.setText(response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        tvResponse.setText(error.getMessage());
                    }
                }
        ){
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                HashMap<String, String> headers = new HashMap<String, String>();
                //                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                //                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                //                params.put("param1", "value1");
                //                params.put("param2", "value2");
                return params;
            }
        };

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(request);
    }

}