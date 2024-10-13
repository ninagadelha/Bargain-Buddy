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

    private static final String URL_POST = "http://coms-3090-027.class.las.iastate.edu:8080/post/create";
   // private static final String URL_POST = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/post/create";

    TextView messagesBtn, shopBtn, homeBtn, signOut, postBtn, tvResponse, wishListBtn;
    EditText postField;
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
        tvResponse = findViewById(R.id.tvResponse);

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
                } else {

                    postRequest(postMessage, 3, 1);
                }

            }
        });


    }


    /*private void makeStringReqWithBody(JSONObject jsonBody) {
        final String mRequestBody = jsonBody.toString();

        StringRequest stringRequest = new StringRequest(
                Request.Method.POST,
                URL_STRING_REQ,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // Handle the successful response here
                        Log.d("Volley Response", response);
                        msgResponse.setText(response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle any errors that occur during the request
                        Log.e("Volley Error", error.toString());
                        msgResponse.setText(error.toString());
                    }
                }
        ) {

            @Override
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override
            public byte[] getBody() throws AuthFailureError {
                try {
                    return mRequestBody == null ? null : mRequestBody.getBytes("utf-8");
                } catch (UnsupportedEncodingException uee) {
                    VolleyLog.d("Unsupported Encoding while trying to get the bytes of %s using %s", mRequestBody, "utf-8");
                    return null;
                }
            }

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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(stringRequest);
    }*/


    private void postRequest(String caption, int authorID, int retailerID) {
        final String URL = URL_POST + "?caption=" + caption + "&authorId=" + authorID + "&retailerId=" + retailerID;
        Toast.makeText(getApplicationContext(), URL, Toast.LENGTH_LONG).show();
        // Convert input to JSONObject
        {
            JSONObject jsonObject = new JSONObject();
            try {

                //input your API parameters
                jsonObject.put("caption", caption);
               /* jsonObject.put("emailId", "ngadelha@iastate.edu");
                jsonObject.put("ifActive", true);
*/
            } catch (JSONException e) {
                e.printStackTrace();
            }

            JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.POST,
                    URL_POST, jsonObject,
                    new Response.Listener<JSONObject>() {

                        @Override
                        public void onResponse(JSONObject response) {
                            Log.d("", response.toString());
                            tvResponse.setText(caption);
                        }
                    }, new Response.ErrorListener() {

                @Override
                public void onErrorResponse(VolleyError error) {
                    VolleyLog.d("", "Error: " + error.getMessage());
                }
            });

            VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);

        }
    }
}

