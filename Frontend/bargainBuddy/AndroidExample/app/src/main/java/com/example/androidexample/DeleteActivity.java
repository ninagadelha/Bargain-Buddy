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

import androidx.appcompat.app.AppCompatActivity;

public class DeleteActivity extends AppCompatActivity {

    private static final String URL_DEL_USER = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/wishlist";
    //https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io
    //http://coms-3090-027.class.las.iastate.edu:8080/users/deleteUser

    EditText userEmail, userPassword;
    TextView delBTN, homeBtn, delRes;
    String email, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete);

        userEmail = findViewById(R.id.emailtext);
        userPassword = findViewById(R.id.passwordtext);
        delBTN = findViewById(R.id.confirmDelete);
        homeBtn = findViewById(R.id.returnHome);
        delRes = findViewById(R.id.DelResp);

        delBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                email = userEmail.getText().toString().trim();
                password = userPassword.getText().toString().trim();
                if (TextUtils.isEmpty(email)) {
                    userEmail.setError("Please enter your email");
                    userEmail.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(password)) {
                    userPassword.setError("Please enter your password");
                    userPassword.requestFocus();
                    return;
                }
                Intent intent5 = new Intent(DeleteActivity.this, MainPageActivity.class);
                startActivity(intent5);
                DelJsonObjReq();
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

    private void DelJsonObjReq() {
        JSONObject jsonObjectDel = new JSONObject();

        //input your API parameters
        jsonObjectDel.remove("John");
        jsonObjectDel.remove("WACKY");
        jsonObjectDel.remove("john@media.com");

        JsonObjectRequest jsonObjReq1 = new JsonObjectRequest(Request.Method.DELETE,
                URL_DEL_USER, jsonObjectDel,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("", response.toString());
                        delRes.setText(response.toString());
                    }
                }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                VolleyLog.d("", "Error: " + error.getMessage());
            }
        });

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq1);

        Intent intent = new Intent(DeleteActivity.this, OptionsActivity.class);
        startActivity(intent);

    }

}