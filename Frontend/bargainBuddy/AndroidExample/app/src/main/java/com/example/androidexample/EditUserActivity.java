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


public class EditUserActivity extends AppCompatActivity {

    EditText updatedUserEmail, UserPassword, updatedUsername, updatedBirthday, usertype, updatedPassword;
    TextView save, msgResponse, returnHome;
    String email, usernameReg, password, custType, birthdayReg;
    int userID;


    private static final String URL_EDIT_USER = "http://coms-3090-027.class.las.iastate.edu:8080/edit";
    //private static final String URL_EDIT = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/edit";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        Bundle extras = getIntent().getExtras();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edituser);

        updatedUserEmail = findViewById(R.id.emailtext);
        UserPassword = findViewById(R.id.passwordtext);
       // updatedPassword = findViewById(R.id.passwordtext);
        updatedUsername = findViewById(R.id.usernametext);
        updatedBirthday = findViewById(R.id.DOBtext);
        usertype = findViewById(R.id.typetext);
        save = findViewById(R.id.buttonSave);
        returnHome = findViewById(R.id.returnHome);
        userID = 3;



        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
              /*  for (int i = 0; i< 5; i++){
                    if

                }*/
                email = updatedUserEmail.getText().toString().trim();
                password = UserPassword.getText().toString().trim();
                usernameReg = updatedUsername.getText().toString().trim();
                birthdayReg = updatedBirthday.getText().toString().trim();
                custType = usertype.getText().toString().trim();
                if (TextUtils.isEmpty(email)) {
                    updatedUserEmail.setError("Please enter your email");
                    updatedUserEmail.requestFocus();

                    return;
                }

                if (TextUtils.isEmpty(password)) {
                    UserPassword.setError("Please enter your password");
                    UserPassword.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(usernameReg)) {
                    updatedUsername.setError("Please enter your username");
                    updatedUsername.requestFocus();
                    return;
                }

                if (TextUtils.isEmpty(custType)) {
                    usertype.setError("Please enter your function");
                    usertype.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(birthdayReg)) {
                    updatedBirthday.setError("Please enter your birthday");
                    updatedBirthday.requestFocus();
                    return;
                }
                else{
                    makePUTReq(userID, "email", email, password);
                }



            }
        });

       returnHome.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(EditUserActivity.this, HomepageActivity.class);
                startActivity(intent);
            }
        });

    }

    /**
     * This method takes in arguments that are obtained from what the user
     * inputs in the text field. these arguments are used to make a put request to
     * update the users info in the database.
     *
     * @param id saved when user logs in. used for backend to find the user in the database
     * @param field this specifies the field in the database to be updated.
     * @param replacement this is what it will be replaced with.
     * @param pass this ensures the user is verified before information is updated.
     */
    private void makePUTReq( int id,  String field, String replacement, String pass) {
        final String URL = URL_EDIT_USER + "?id=" + id + "&field=" + field +"&replacement=" + replacement + "&pass=" + pass;
        JSONObject jsonObject = new JSONObject();
        try {
            //input your API parameters
            jsonObject.put("email", email);
            /*jsonObject.put("username", updatedUsername);
            jsonObject.put("password", password);*/
           /* jsonObject.put("user", "this_is_pwd");
            jsonObject.put("ifActive", true);*/
        } catch (JSONException e) {
            e.printStackTrace();
        }
        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Method.PUT,
                URL, jsonObject,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("message", response.toString());
                       String tag =  response.toString();
                       String message = "";
                       try {
                           message = response.getString("message");
                       } catch (Exception e) {
                           e.printStackTrace();
                       }
                        if (message.equals("success")){
                            Intent intent = new Intent(EditUserActivity.this, SavedUserActivity.class);

                            intent.putExtra("email is", email);
                            intent.putExtra("username is", usernameReg);
                            intent.putExtra("password is ", password);
                            intent.putExtra("customer status is", custType);
                            intent.putExtra("DOB",birthdayReg );
                            startActivity(intent);

                        }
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