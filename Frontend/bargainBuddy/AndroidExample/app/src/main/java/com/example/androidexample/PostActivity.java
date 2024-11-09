package com.example.androidexample;



import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;


public class PostActivity extends AppCompatActivity {

   //private static final String URL_POST = "http://coms-3090-027.class.las.iastate.edu:8080/post/create";
    private static final String URL_POST_CREATE = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/post/create";
    private static final String URL_POST_DELETE = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/post/delete";

    TextView  homeBtn, signOut, postBtn, tvResponse, publish;
    EditText postField;
    String postMessage;

    TextView PostID;
    int userName;
    String author;
ArrayAdapter<String> adapter;
    ArrayList<String> categoryList = new ArrayList<>();
    ArrayList<JSONObject> items = new ArrayList<>();
    static ArrayList<String> archive = new ArrayList<>();
    static ListView listview;
    /*ArrayAdapter<String> adapter;
    ArrayList<String> allPosts = new ArrayList<>();
    ArrayList<JSONObject> items = new ArrayList<>();*/


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.post_activity);


        homeBtn = findViewById(R.id.returnHome);
        PostID = findViewById(R.id.PostID);
        publish = findViewById(R.id.enter);
        signOut = findViewById(R.id.signOut);
        postBtn = findViewById(R.id.Posting);
        postField = findViewById(R.id.postMessage);
        listview = findViewById(R.id.listview1);
        postField.setVisibility(View.INVISIBLE);

        tvResponse = findViewById(R.id.postFeed);
        adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, archive);
        listview.setAdapter(adapter);
       /* adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, allPosts);
        listview.setAdapter(adapter);*/




        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PostActivity.this, OptionsActivity.class);
                startActivity(intent);
            }
        });

      /*  listview.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String name = archive.get(i);
                try {
                    removeItem(i);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                makeToast(name);
            }
        });*/

        signOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(PostActivity.this, MainPageActivity.class);
                startActivity(intent);
            }
        });




/*        postBtn.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                postField.setVisibility(View.VISIBLE);
                postMessage = postField.getText().toString().trim();
                if (TextUtils.isEmpty(postMessage)) {
                    postField.setError("Please write something to your community");
                    postField.requestFocus();
                    return;
                } else {
                    postRequest(postMessage, 3, 1);
                    return;
                }

            }
        });*/

      /*  listview.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String name = allPosts.get(i);
                try {
                    allPosts.removeItem(i);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                makeToast(name);
            }
        });*/

       /* publish.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {
                postField.setVisibility(View.INVISIBLE);


                    postRequest(postMessage, 3, 1);

            }
        });
*/

    }
    Toast t;
    private void makeToast(String s){
        if(t != null) t.cancel();
        t = Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT);
        t.show();
    }
   /* private void removeItem(int itemToremove) {

        JSONObject item = items.get(itemToremove);
        if(item == null)
            return;
        makeDELETErequest(item.getInt("id"));
        UserWishlist.remove(remover);
        items.remove(remover);
        listView.setAdapter(adapter);
    }*/

  /*  private void postRequest(String caption, int authorID, int retailerID) {
        final String URL = URL_POST_CREATE + "?caption=" + caption + "&authorId=" + authorID + "&retailerId=" + retailerID;
        Toast.makeText(getApplicationContext(), URL, Toast.LENGTH_LONG).show();
        // Convert input to JSONObject
        {
            JSONObject jsonObject = new JSONObject();
            try {

                //input your API parameters
                jsonObject.put("caption", caption);
               *//*jsonObject.put("authorId", 3);
                jsonObject.put("retailer", 1);*//*

            } catch (JSONException e) {
                e.printStackTrace();
            }

            JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.POST,
                    URL_POST_CREATE, jsonObject,
                    new Response.Listener<JSONObject>() {

                        @Override
                        public void onResponse(JSONObject response) {
                            int result = 0; // Replace with actual field name
                            try {
                                result = response.getInt("postID");
                                postID = result;
                                Log.d("PostID", String.valueOf(result));
                            } catch (JSONException e) {
                                throw new RuntimeException(e);
                            }

                            tvResponse.setText(caption);
                            PostID.setText((String.valueOf(result)));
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
    public void makeDELETErequest(int itemId) {
        int postId;
        postId = postID;
        final String URL = URL_POST_DELETE + "?postId" + postId;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, URL, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        DisplayMessage();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error
                        error.printStackTrace();
                    }
                });

        // Add the request to the RequestQueue.
        Volley.newRequestQueue(this).add(jsonObjectRequest);
        DisplayMessage();
    }
    private void DisplayMessage() {
        Toast.makeText(getApplicationContext(), "your post has been deleted", Toast.LENGTH_LONG).show();
    }*/




    /*private void makeStringReqWithBody(JSONObject jsonBody) {
        final String mRequestBody = jsonBody.toString();

        StringRequest stringRequest = new StringRequest(
                Request.Method.POST,
                URL_STRING_REQ,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // Handle the successful response here
                        Log.d("Volley Response", response);
                        msgResponse.setText(response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle any errors that occur during the request
                        Log.e("Volley Error", error.toString());
                        msgResponse.setText(error.toString());
                    }
                }
        ) {

            @Override
            public String getBodyContentType() {
                return "application/json; charset=utf-8";
            }

            @Override
            public byte[] getBody() throws AuthFailureError {
                try {
                    return mRequestBody == null ? null : mRequestBody.getBytes("utf-8");
                } catch (UnsupportedEncodingException uee) {
                    VolleyLog.d("Unsupported Encoding while trying to get the bytes of %s using %s", mRequestBody, "utf-8");
                    return null;
                }
            }

            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
//                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
//                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
//                params.put("param1", "value1");
//                params.put("param2", "value2");
                return params;
            }
        };

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(stringRequest);
    }*/
}

