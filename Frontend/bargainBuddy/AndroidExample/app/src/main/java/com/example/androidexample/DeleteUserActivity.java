package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;

import com.android.volley.toolbox.JsonObjectRequest;

import org.json.JSONObject;

import com.android.volley.toolbox.Volley;
//saftey

public class DeleteUserActivity extends AppCompatActivity {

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

                Intent intent5 = new Intent(DeleteUserActivity.this, MainPageActivity.class);
                startActivity(intent5);

                //deleteData(idKey);
                deleteData(username, password);
            }
        });

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(DeleteUserActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });
    }

    public void deleteData(String usernameUser, String passwordUser) {
        String URL_DEL_USER = "http://coms-3090-027.class.las.iastate.edu:8080/users/deleteUser" + "?name=" + usernameUser + "&password=" + passwordUser;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, URL_DEL_USER, null,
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

}


