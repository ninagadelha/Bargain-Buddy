package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import java.util.HashMap;
import java.util.Map;

import com.android.volley.AuthFailureError;
import com.android.volley.Request.Method;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

// this is a test
public class NewUserActivity extends AppCompatActivity {

    EditText userEmail, userPassword, username, birthday, usertype;
    TextView registerBTN, msgResponse;
    String email, usernameReg, password, custType, birthdayReg;

                                                            //http://coms-3090-027.class.las.iastate.edu:8080/
    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";
    //private static final String URL_POST_CREATE_USER = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/post";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_newuser);

        userEmail = findViewById(R.id.emailtext);
        userPassword = findViewById(R.id.passwordtext);
        username = findViewById(R.id.usernametext);
        birthday = findViewById(R.id.DOBtext);
        usertype = findViewById(R.id.typetext);
        registerBTN = findViewById(R.id.buttonRegister);
        msgResponse = findViewById(R.id.reqResponce);



        registerBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                custType = usertype.getText().toString().trim(); // Get text and trim
                int typeCust = 0; // Initialize an integer variable
                try {
                    typeCust = Integer.parseInt(custType);
                } catch (NumberFormatException e) {
                    Toast.makeText(getApplicationContext(), "Error", Toast.LENGTH_LONG).show();
                }
                //birthdayReg = birthday.getText().toString().trim();
//                int type2 = 0; // Initialize an integer variable
//                try {
//                    type2 = Integer.parseInt(birthdayReg);
//                } catch (NumberFormatException e) {
//                    // Handle the case where the input is not a valid integer
//                    // For example, you could show a Toast or set an error on the EditText
//                    Toast.makeText(getApplicationContext(), "Error2", Toast.LENGTH_LONG).show();
//                }

                email = userEmail.getText().toString().trim();
                password = userPassword.getText().toString().trim();
                usernameReg = username.getText().toString().trim();
                birthdayReg = birthday.getText().toString().trim();
                //birthdayReg = birthday.getText()..trim();
                //custType = usertype.getText().toString().trim();
                if (TextUtils.isEmpty(email)) {
                    userEmail.setError("Please enter your email");
                    userEmail.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(usernameReg)) {
                    username.setError("Please enter your username");
                    username.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(password)) {
                    userPassword.setError("Please enter your password");
                    userPassword.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(custType)) {
                    usertype.setError("Please enter your type");
                    usertype.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(birthdayReg)) {
                    birthday.setError("Please enter your birthday");
                    birthday.requestFocus();
                    return;
                }

                //String location = "testing";

                makePOSTrequest(usernameReg, password, typeCust, email, birthdayReg);
                //sendJsonObjReq();
                //ConfirmSignup();

                Intent intent = new Intent(NewUserActivity.this, RequestInfoActivity.class);
                startActivity(intent);
            }
        });

    }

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
//        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Method.POST,
//                URL_POST_CREATE_USER, jsonObject,
//                new Response.Listener<JSONObject>() {
//
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        Log.d("", response.toString());
//                        msgResponse.setText(response.toString());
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
//        ConfirmSignup();
//    }

    private void makePOSTrequest(String name, String password, int type, String email, String DOB) {
        final String URL = URL_JSON_ARRAY + "createUser";
        JSONObject jsonObject = new JSONObject();
        try {
            // Input your API parameters
            jsonObject.put("name", name);
            jsonObject.put("password", password);
            //jsonObject.put("location", location);
            jsonObject.put("type", type);
            jsonObject.put("email", email);
            jsonObject.put("dob", DOB);

        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.POST,
                URL,
                //URL_JSON_ARRAY,
                jsonObject,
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

        ConfirmSignup();

    }

    private void ConfirmSignup() {
        Toast.makeText(getApplicationContext(), "Creating new Account", Toast.LENGTH_LONG).show();
    }

}