package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import org.w3c.dom.Text;

public class MainActivity extends AppCompatActivity {

    private TextView messageText;   // define message textview variable
    private TextView messageText2;  // another text variable
    private TextView messageText3;  // another text variable

    //This is a test

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);             // link to Main activity XML

        /* initialize UI elements */
        messageText = findViewById(R.id.main_msg_txt);      // link to message textview in the Main activity XML
        messageText.setText("I edited this text");

        messageText2 = findViewById(R.id.sub_msg_txt);       //created a new ID tag for the second text
        messageText2.setText("Aswell as this text");         // and connected it in the Main activity XML

        messageText3 = findViewById(R.id.third_msg_txt);    //created a new ID tag for the third text
        messageText3.setText("And added this text");        // and connected it in the Main activity XML
    }
}