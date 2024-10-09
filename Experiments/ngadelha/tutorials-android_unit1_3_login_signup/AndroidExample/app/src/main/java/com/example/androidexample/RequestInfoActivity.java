package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

public class RequestInfoActivity extends AppCompatActivity {

    TextView requestInfo;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_requestinfo);

        requestInfo = findViewById(R.id.buttonRequestInfo);

        requestInfo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(RequestInfoActivity.this, NewUserActivity.class);
                startActivity(intent);
            }
        });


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
    }
}