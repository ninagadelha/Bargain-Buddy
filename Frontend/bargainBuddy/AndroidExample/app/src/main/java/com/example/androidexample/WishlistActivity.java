package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WishlistActivity extends AppCompatActivity {

    private TextView homeBTN;
    private View listView;  //?????

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chatting);            // link to Login activity XML

        homeBTN = findViewById(R.id.returnHomeBTN);
        //????
        //listView = findViewById(R.id.wishListView);

        /* click listener on login button pressed */
        homeBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                    Intent intent1 = new Intent(WishlistActivity.this, MainPageActivity.class);
                    startActivity(intent1);
                }
        });
    }
}


//    private void DelJsonObjReq() {
//        JSONObject jsonObjectDel = new JSONObject();
//
//        //input your API parameters
//        jsonObjectDel.remove("John");
//        jsonObjectDel.remove("WACKY");
//        jsonObjectDel.remove("john@media.com");
//
//        JsonObjectRequest jsonObjReq1 = new JsonObjectRequest(Request.Method.DELETE,
//                URL_DEL_USER, jsonObjectDel,
//                new Response.Listener<JSONObject>() {
//
//                    @Override
//                    public void onResponse(JSONObject response) {
//                        Log.d("", response.toString());
//                        delRes.setText(response.toString());
//                    }
//                }, new Response.ErrorListener() {
//
//            @Override
//            public void onErrorResponse(VolleyError error) {
//                VolleyLog.d("", "Error: " + error.getMessage());
//            }
//        });
//
//        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq1);
//
//    }
