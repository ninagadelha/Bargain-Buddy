package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import android.util.Log;
import android.widget.Button;
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONArray;
import org.json.JSONObject;
import java.util.HashMap;
import java.util.Map;


public class RequestInfoActivity extends AppCompatActivity {

    TextView requestInfo, deleteAcc, welcomemsg, responceBox, homeBtn;
    private static final String URL_JSON_ARRAY = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/wishlist";
    //https://jsonplaceholder.typicode.com/users
    //private static final String URL_JSON_OBJECT = "http://coms-3090-027.class.las.iastate.edu:8080/users";
    //private static final String URL_STRING_REQ = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/fruit";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_requestinfo);

        requestInfo = findViewById(R.id.buttonRequestInfo);
        deleteAcc = findViewById(R.id.deleteAccount);
        welcomemsg = findViewById(R.id.welcomeMessage);
        responceBox = findViewById(R.id.ObjResponse);
        homeBtn = findViewById(R.id.returnHome);

        requestInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                makeJsonArrayReq();
                //makeJsonObjReq();
                //makeStringReq();
            }
        });

        deleteAcc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent4 = new Intent(RequestInfoActivity.this, DeleteActivity.class);
                startActivity(intent4);
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(RequestInfoActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });
    }

    private void makeJsonArrayReq() {
        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL_JSON_ARRAY,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("Volley Response", response.toString());
                        responceBox.setText(response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                    }
                }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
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

//    private void makeStringReq() {
//
//        StringRequest stringRequest = new StringRequest(
//                Request.Method.GET,
//                URL_STRING_REQ,
//                new Response.Listener<String>() {
//                    @Override
//                    public void onResponse(String response) {
//                        // Handle the successful response here
//                        Log.d("Volley Response", response);
//                        responceBox.setText(response.toString());
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        // Handle any errors that occur during the request
//                        Log.e("Volley Error", error.toString());
//                    }
//                }
//        ) {
//            @Override
//            public Map<String, String> getHeaders() {
//                Map<String, String> headers = new HashMap<>();
////                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
////                headers.put("Content-Type", "application/json");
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
//        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(stringRequest);

        }
    }
