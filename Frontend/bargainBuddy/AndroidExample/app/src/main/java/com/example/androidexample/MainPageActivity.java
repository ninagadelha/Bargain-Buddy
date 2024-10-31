package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
//saftey

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
//testgit
//coms-3090-027.class.las.iastate.edu our server

public class MainPageActivity extends AppCompatActivity {

    EditText userName, userPassword;
    TextView signinBtn, signupBtn, homeBtn;
    String username, password;
    boolean isNULL;

    private static final String URL_GET_LOGIN = "http://coms-3090-027.class.las.iastate.edu:8080/users/login/json";
    //private static final String URL_GET_LOGIN = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/users/login";

    private static final String URL_CONFIRM_RETAILER = "http://coms-3090-027.class.las.iastate.edu:8080/";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mainpage);

        isNULL = true;

        userName = findViewById(R.id.usernametext);
        userPassword = findViewById(R.id.passwordtext);
        signinBtn = findViewById(R.id.login);
        signupBtn = findViewById(R.id.signup);
        homeBtn = findViewById(R.id.returnHome);

        signinBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                username = userName.getText().toString().trim();
                password = userPassword.getText().toString().trim();
                if (TextUtils.isEmpty(username)) {
                    userName.setError("Please enter your username");
                    userName.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(password)) {
                    userPassword.setError("Please enter your password");
                    userPassword.requestFocus();
                    return;
                }

                makeJsonObjReq(username, password);
//                if (!isNULL){
//                    Toast.makeText(getApplicationContext(), "Signing up", Toast.LENGTH_LONG).show();
//                    SignIn();
//                }
//                else{
//                    Toast.makeText(getApplicationContext(), "You are on the naughty list", Toast.LENGTH_LONG).show();
//                }
               // ConfirmDelete();


            }
        });

        signupBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainPageActivity.this, NewUserActivity.class);
                startActivity(intent);
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainPageActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });

    }

    private void SignIn() {
        Toast.makeText(getApplicationContext(), "Customer sign in", Toast.LENGTH_LONG).show();
        Intent intent = new Intent(MainPageActivity.this, OptionsActivity.class);
        startActivity(intent);
    }

    private void SignInRetailer(){
        Toast.makeText(getApplicationContext(), "Retailer sign in", Toast.LENGTH_LONG).show();
        Intent intent1 = new Intent(MainPageActivity.this, RetailerOptionsActivity.class);
        startActivity(intent1);
    }



   /* private void makeJsonObjReq() {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                URL_GET_LOGIN,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            // Parse JSON object data
                            String name = response.getString("status");
                            int debug = 1;

                           // msgResponse.setText(name.toString());


                            // Populate text views with the parsed data
                            *//*tvName.setText(name);
                            tvEmail.setText(email);
                            tvPhone.setText(phone);*//*

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                    }
                }
        ) {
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }
*/
    private void makeJsonObjReq(String name, String pass) {
        final String URL = URL_GET_LOGIN + "?username=" + name + "&password=" + pass;
        Toast.makeText(getApplicationContext(), URL, Toast.LENGTH_LONG).show();
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                URL,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        //Toast.makeText(getApplicationContext(), "blah", Toast.LENGTH_LONG).show();


                        String name = "";
                        int type = -1;
                        try {
                            // Parse JSON object data
                           //String name = response.getString("status");

                            name = response.getString("message");

                            /* String passphrase = response.getString("password");
                            msgResponse.setText(username );*/
                            // Populate text views with the parsed data
                            /*tvName.setText(name);
                            tvEmail.setText(email);
                            tvPhone.setText(phone);*/

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                        if (name.equals("failure")) {
                            Toast.makeText(getApplicationContext(), "invalid username and password", Toast.LENGTH_LONG).show();
                        }
                        else {
                            Toast.makeText(getApplicationContext(), "Correct", Toast.LENGTH_LONG).show();
                            try {
                                type = response.getInt("type");
                            } catch (JSONException e) {
                                throw new RuntimeException(e);
                            }
                            if (type == 2) {
                                SignInRetailer();
                            }
                            if (type == 1) {
                                SignIn();
                            }
                        }
//                            JSONObject item = null;
//                                item = response.getJSONObject(String.valueOf(i));
//                            int type = 0;
//                                type = item.getInt("type");
//                            if (type == 2) {
//                                SignInRetailer();
//                            }
//                            if (type == 1) {
//                                SignIn();
//                            }

                        int debug = 1;
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                    }
                }
        ) {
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
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
      // Toast.makeText(getApplicationContext(), "blah ", Toast.LENGTH_LONG).show();
    }
}





/*

    private void makeJsonObjReq() {
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET,
                URL_GET_LOGIN,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());
                        try {
                            // Parse JSON object data
                            String name = response.getString("status");
                            //String email = response.getString("email");
                            //String phone = response.getString("phone");

                            // Populate text views with the parsed data
                            // tvName.setText(na
                            //tvEmail.setText(email);
                            //tvPhone.setText(phone);

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Volley Error", error.toString());
                    }
                }
        ),
        {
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
    };

    };
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);



    }
*/



