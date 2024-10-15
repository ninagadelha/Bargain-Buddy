package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request.Method;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONException;
import org.json.JSONObject;


public class SavedUserActivity extends AppCompatActivity {

    EditText updatedUserEmail, UserPassword, updatedUsername, updatedBirthday, usertype, updatedPassword;
    TextView homeBtn, msgResponse, savedEmail, savedUsername, savedPassword, savedCustStatus, savedDOB;
    String email, usernameReg, password, custType, birthdayReg;
    int userID;

    //private static final String URL_EDIT = "http://coms-3090-027.class.las.iastate.edu:8080/edit";
    private static final String URL_EDIT = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/edit";



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.saved_info);

        savedEmail = findViewById(R.id.emailtext);
        savedUsername = findViewById(R.id.usernametext);
        savedPassword = findViewById(R.id.passwordtext);
        savedCustStatus = findViewById(R.id.custText);
        savedDOB = findViewById(R.id.DOBtext);

        String sEmail = getIntent().getStringExtra("email is");
        savedEmail.setText(sEmail);

        String sUsername = getIntent().getStringExtra("username is");
        savedUsername.setText(sUsername);

        String sPass = getIntent().getStringExtra("password is");
        savedPassword.setText(sPass);

        String sCust = getIntent().getStringExtra("customer status is");
        savedCustStatus.setText(sCust);

        String DOB = getIntent().getStringExtra("DOB");
        savedDOB.setText(DOB);

     /*   updatedUserEmail = findViewById(R.id.emailtext);
        UserPassword = findViewById(R.id.passwordtext);
       // updatedPassword = findViewById(R.id.passwordtext);
        updatedUsername = findViewById(R.id.usernametext);
        updatedBirthday = findViewById(R.id.DOBtext);
        usertype = findViewById(R.id.typetext);*/
        homeBtn = findViewById(R.id.returnHome);
        userID = 3;






       homeBtn.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            Intent intent = new Intent(SavedUserActivity.this, OptionsActivity.class);
            startActivity(intent);
        }
    });

    /*private void sendJsonObjReq( int id,  String field, String replacement, String pass) {
        final String URL = URL_EDIT + "?id=" + userID + "&field=" + email +"&replacement=" + updatedUserEmail + "&password=" + password;
        JSONObject jsonObject = new JSONObject();
        try {
            //input your API parameters
            jsonObject.put("email", email);

           *//* jsonObject.put("user", "this_is_pwd");
            jsonObject.put("ifActive", true);*//*
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Method.POST,
                URL_EDIT, jsonObject,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("", response.toString());
                        msgResponse.setText(response.toString());
                    }
                }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                VolleyLog.d("", "Error: " + error.getMessage());
            }
        });

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);

 */   }
}