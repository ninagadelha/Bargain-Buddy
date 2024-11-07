package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONObject;

import java.util.ArrayList;


public class RetailerShopActivity extends AppCompatActivity {
    TextView homeBtn;
    private ListView listView;
    private ProductAdapter adapter;
    private ArrayList<JSONObject> products = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_retailershop);

        homeBtn = findViewById(R.id.returnHome);
        listView = findViewById(R.id.notifList);
        adapter = new ProductAdapter(this, products);
        listView.setAdapter(adapter);

        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(RetailerShopActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });

        fetchProducts();
    }

    private void fetchProducts() {
        //make GET request
        // On response, add items to 'products' list and call 'adapter.notifyDataSetChanged()'
    }
}





