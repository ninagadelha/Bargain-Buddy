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

import org.json.JSONException;
import org.json.JSONObject;
import com.android.volley.toolbox.JsonObjectRequest;

import java.util.HashMap;
import java.util.Map;

public class MainPageActivity extends AppCompatActivity {

    //private static final String URL_GET_LOGIN = "http://coms-3090-027.class.las.iastate.edu:8080/";
    EditText userName, userPassword;
    TextView signinBtn, signupBtn, homeBtn;
    public static String username, password, email, usersID;
    boolean isNULL;


    //private static final String URL_GET_LOGIN = "http://coms-3090-027.class.las.iastate.edu:8080/users/login/string";
    private static final String URL_GET_LOGIN = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/users/login/json";



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mainpage);

        userName = findViewById(R.id.usernametext);
        userPassword = findViewById(R.id.passwordtext);
        signinBtn = findViewById(R.id.login);
        signupBtn = findViewById(R.id.signup);
        homeBtn = findViewById(R.id.returnHome);

        isNULL = true;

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

                //makeJsonObjReq(username, password);
                SignIn();
                //SignInRetailer();;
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
    Toast t;
    private void makeToast(String s){
        if(t != null) t.cancel();
        t = Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT);
        t.show();
    }
    private void makeJsonObjReq(String name, String pass) {
        final String URL = URL_GET_LOGIN  + "?username=" + name + "&password=" + pass;

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                Request.Method.GET, URL, null,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("Volley Response", response.toString());

                        String responseMSG = "";
                       /* String responseMSG2 ="";
                        String responseMSG3 = "";*/
                        String responseMSG4 = "";


                        int type = -1;

                        try {
                            usersID = response.getString("id");
                            if (response.has("message") && response.getString("message").equals("failure")) {
                                // Failed login
                                Toast.makeText(getApplicationContext(), "Invalid username and/or password", Toast.LENGTH_LONG).show();
                            }
                            else if (response.has("username") && response.has("password")) {
                                // Successful login
                                String responseMSG2 = response.getString("username");
                                String responseMSG3 = response.getString("password");

                                if (responseMSG2.equals("John") && responseMSG3.equals("WACKY")) {
                                    SignIn();
                                }
                            }
                           /* responseMSG = response.getString("id");
                            responseMSG2 = response.getString("username");
                            responseMSG3 = response.getString("password");
                            responseMSG4 = response.getString("message");*/

                            Log.d("Response", "ID: " + responseMSG);
                            /*Log.d("Response", "Username: " + responseMSG2);
                            Log.d("Response", "Password: " + responseMSG3);*/
                            Log.d("Response", "message: " + responseMSG4);
                            makeToast("Here");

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

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }


}

//end (currently) executable code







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



