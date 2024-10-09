package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class NewUserActivity extends AppCompatActivity {

    EditText userEmail, userPassword, username, birthday, usertype;
    TextView registerBTN;
    String email, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_newuser);

        userEmail = findViewById(R.id.emailtext);
        userPassword = findViewById(R.id.passwordtext);
        username = findViewById(R.id.usernametext);
        registerBTN = findViewById(R.id.buttonRegister);
        birthday = findViewById(R.id.DOBtext);
        usertype = findViewById(R.id.typetext);

        registerBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(NewUserActivity.this, RequestInfoActivity.class);
                startActivity(intent);
            }
        });

    }

}