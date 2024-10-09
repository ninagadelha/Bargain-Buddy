package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class NewUserActivity extends AppCompatActivity {

    EditText userEmail, userPassword, username, birthday, usertype;
    TextView registerBTN;
    String email, usernameReg, password, custType, birthdayReg;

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

        registerBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                email = userEmail.getText().toString().trim();
                password = userPassword.getText().toString().trim();
                usernameReg = username.getText().toString().trim();
                birthdayReg = birthday.getText().toString().trim();
                custType = usertype.getText().toString().trim();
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
                    usertype.setError("Please enter your username");
                    usertype.requestFocus();
                    return;
                }
                if (TextUtils.isEmpty(birthdayReg)) {
                    birthday.setError("Please enter your username");
                    birthday.requestFocus();
                    return;
                }
                Intent intent = new Intent(NewUserActivity.this, RequestInfoActivity.class);
                startActivity(intent);
            }
        });

    }

}