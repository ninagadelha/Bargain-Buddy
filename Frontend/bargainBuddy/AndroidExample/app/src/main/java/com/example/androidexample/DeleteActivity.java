package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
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

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import androidx.appcompat.app.AppCompatActivity;
//saftey

public class DeleteActivity extends AppCompatActivity {

    EditText usersname, userPassword;
    TextView delBTN, homeBtn, delRes;
    String username, password;
    //String idKey, nameKey, passwordKey, typeKey, locationKey, emailKey, activeKey, dobKey;
    String idKey;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete);

        usersname = findViewById(R.id.username);
        userPassword = findViewById(R.id.passwordtext);
        delBTN = findViewById(R.id.confirmDelete);
        homeBtn = findViewById(R.id.returnHome);
        delRes = findViewById(R.id.DelResp);

        delBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                username = usersname.getText().toString().trim();
                password = userPassword.getText().toString().trim();
                if (TextUtils.isEmpty(username)) {
                    usersname.setError("Please enter your username");
                    usersname.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(password)) {
                    userPassword.setError("Please enter your password");
                    userPassword.requestFocus();
                    return;
                }

                Intent intent5 = new Intent(DeleteActivity.this, MainPageActivity.class);
                startActivity(intent5);

                //deleteData(idKey);
                deleteData(username, password);
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DeleteActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });
    }

    public void deleteData(String usernameUser, String passwordUser) {
        String url = "http://coms-3090-027.class.las.iastate.edu:8080/users/deleteUser" + "?name=" + usernameUser + "&password=" + passwordUser;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        DisplayMessage();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        error.printStackTrace();
                    }
                });

        Volley.newRequestQueue(this).add(jsonObjectRequest);
        DisplayMessage();
    }

    private void DisplayMessage() {
        Toast.makeText(getApplicationContext(), "Account Deleted", Toast.LENGTH_LONG).show();
    }

//    public void deleteData(String uniqueId) {
//        String url = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/delete?id=" + idKey; // Replace with your API endpoint
//                    //http://coms-3090-027.class.las.iastate.edu:8080/users/deleteUser
//
//        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, url, null,
//                new Response.Listener<JSONObject>() {
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        DisplayMessage();
//                    }
//                },
//                new Response.ErrorListener() {
//                    @Override
//                    public void onErrorResponse(VolleyError error) {
//                        // Handle error
//                        error.printStackTrace();
//                    }
//                });
//
//        // Add the request to the RequestQueue.
//        Volley.newRequestQueue(this).add(jsonObjectRequest);
//    }
//
//    private void DisplayMessage() {
//        Toast.makeText(getApplicationContext(), "Account Deleted", Toast.LENGTH_LONG).show();
//    }
}


