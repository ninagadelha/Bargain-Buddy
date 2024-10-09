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
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class RequestInfoActivity extends AppCompatActivity {

    TextView requestInfo, deleteAcc, welcomemsg, responceBox, homeBtn;

    private static final String URL_JSON_OBJECT = "https://jsonplaceholder.typicode.com/users/1";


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
                makeJsonObjReq();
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

//        loginButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                /* when login button is pressed, use intent to switch to Login Activity */
//                Intent intent = new Intent(SignupActivity.this, ChattingActivity.class);
//                startActivity(intent);  // go to LoginActivity
//            }
//        });
//
//        /* click listener on signup button pressed */
//        signupButton.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                /* grab strings from user inputs */
//                String username = usernameEditText.getText().toString();
//                String password = passwordEditText.getText().toString();
//                String confirm = confirmEditText.getText().toString();
//
//                if(!password.equals(confirm)) {
//                    Toast.makeText(getApplicationContext(), "Password don't match", Toast.LENGTH_LONG).show();
//                }
//                else if(password.length() <= 5 && confirm.length() <= 5){
//                    Toast.makeText(getApplicationContext(), "Please enter a stronger password",Toast.LENGTH_LONG).show();
//                }
//                else if(password.equals(username)){
//                    Toast.makeText(getApplicationContext(), "Your username and password should not be the same",Toast.LENGTH_LONG).show();
//                }
//                else if (password.equals(confirm)){
//                    Toast.makeText(getApplicationContext(), "Signing up", Toast.LENGTH_LONG).show();
//                    Intent intent = new Intent(SignupActivity.this, MainPageActivity.class);
//                    intent.putExtra("USERNAME", username);  // key-value to pass to the MainActivity
//                    intent.putExtra("PASSWORD", password);  // key-value to pass to the MainActivity
//                    startActivity(intent);  // go to MainActivity with the key-value data
//                }
//
//            }
//        });


        private void makeJsonObjReq () {
            JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                    Request.Method.GET,
                    URL_JSON_OBJECT,
                    null, // Pass null as the request body since it's a GET request
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            Log.d("Volley Response", response.toString());
                            responceBox.setText(response.toString());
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
