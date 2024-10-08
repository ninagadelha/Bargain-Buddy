package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MessagingActivity extends AppCompatActivity {


    TextView testBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_messaging);

        testBtn = findViewById(R.id.messages);

        testBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MessagingActivity.this, MessagingActivity.class);
                startActivity(intent);
            }
        });

//        userEmail = findViewById(R.id.emailtext);
//        userPassword = findViewById(R.id.passwordtext);
//        signinBtn = findViewById(R.id.login);
//        signupBtn = findViewById(R.id.signup);
//        userName = findViewById(R.id.usernametext);

//        signupBtn.setOnClickListener(new View.OnClickListener(){
//            @Override
//            public void onClick(View view){
//                name = userName.getText().toString().trim();
//                email = userEmail.getText().toString().trim();
//                password = userPassword.getText().toString().trim();
//                if(TextUtils.isEmpty(name)){
//                    userName.setError("Please enter your username");
//                    userName.requestFocus();
//                    return;
//                }
//                if(TextUtils.isEmpty(email)){
//                    userEmail.setError("Please enter your email");
//                    userEmail.requestFocus();
//                    return;
//                }
//                if(TextUtils.isEmpty(password)){
//                    userPassword.setError("Please enter your password");
//                    userPassword.requestFocus();
//                    return;
//                }
//                //Signup();
//            }
//        });
//
//        signinBtn.setOnClickListener(new View.OnClickListener(){
//            @Override
//            public void onClick(View view){
//                Intent intent = new Intent(MessagingActivity.this, SignupActivity2.class);
//            }
//        });
//
//      }
//    private void Signin() {
//        Toast.makeText(getApplicationContext(), "Signing up", Toast.LENGTH_LONG).show();
//        Intent intent = new Intent(MessagingActivity.this, LoginActivity.class);
//        intent.putExtra("USERNAME", email);
//        intent.putExtra("PASSWORD", password);
//        startActivity(intent);
//    }
    }
}