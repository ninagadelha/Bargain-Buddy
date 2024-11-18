

package com.example.androidexample;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;

import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class PostActivity extends AppCompatActivity implements WebSocketListener {
    private static final String URL_POST_CREATE = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/post/create";
    private static final String URL_POST_DELETE = "https://5fee2f0b-d2a0-4115-83a7-70da98a9da45.mock.pstmn.io/post/delete";
    private static final String HARDCODED_IMAGE_URL = "https://i5.walmartimages.com/seo/Kibbles-n-Bits-Savory-Bacon-Steak-Flavor-Dry-Dog-Food-16-lb-Bag_47990057-36cc-4c18-9229-b816d0b0edb4.d710453ec4a56b2a087162adba59f575.jpeg";

    TextView homeBtn, signOut, tvResponse, Like;
    EditText postField;
    Button postBtn, selectImageBtn;
    ImageView imagePreview;
    String postMessage;
    String author = MainPageActivity.username;
    int postID;
    boolean isImageSelected = false;
    ArrayAdapter<String> adapter;
    static ArrayList<String> postList = new ArrayList<>();
    static ListView listViewPosts;



    //Image Adapter Class
    private class ImageAdapter extends BaseAdapter {
        /**
         *
         * @return returns the number of images in the gridview
         */
        @Override
        public int getCount() {
            return 1;
        }

        /**
         * this method is not used for implementing the grid view for the images.
         * @param position this parameter specifies the index that the image object that will be returned is
         * @return this returns 0 because there are no images in the array using a hard coded image
         */
        @Override
        public Object getItem(int position) {
            return 0;
        }

        /**
         *
         * @param position
         * @return
         */
        @Override
        public long getItemId(int position) {
            return position;
        }

        /**
         * This method creates an image view that will be used when it is called in the post
         * request method.
         *
         * @param position
         * @param convertView if this is null an image view will be displayed, otherwise it will
         *                    be converted to whatever the is specified i.e. TextView etc.
         * @param parent
         * @return returns the image view that is created
         */
        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            ImageView imageView;
            if (convertView == null) {
                imageView = new ImageView(PostActivity.this);
                imageView.setLayoutParams(new ViewGroup.LayoutParams(200, 200));
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                imageView.setPadding(8, 8, 8, 8);
            } else {
                imageView = (ImageView) convertView;
            }

            // Load image into the ImageView using Glide
            Glide.with(PostActivity.this)
                    .load(HARDCODED_IMAGE_URL)
                    .into(imageView);

            return imageView;
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.post_activity);

        homeBtn = findViewById(R.id.returnHome);
        signOut = findViewById(R.id.signOut);
        postBtn = findViewById(R.id.Posting);
        selectImageBtn = findViewById(R.id.selectImage);
        postField = findViewById(R.id.postMessage);
        Like = findViewById(R.id.Like);
        imagePreview = findViewById(R.id.imagePreview);
        listViewPosts = findViewById(R.id.listViewPosts);
        tvResponse = findViewById(R.id.postFeed);

        adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, postList);
        listViewPosts.setAdapter(adapter);

        /**
         * This is a button that is linked to a textview. It returns you to the options page when
         * it is clicked
         */

        homeBtn.setOnClickListener(view -> {
            Intent intent = new Intent(PostActivity.this, OptionsActivity.class);
            startActivity(intent);
        });

        /**
         * the signout button will take you to the login/singup page when clicked.
         */
        signOut.setOnClickListener(view -> {
            Intent intent = new Intent(PostActivity.this, MainPageActivity.class);
            startActivity(intent);
        });



// In onCreate method:
        selectImageBtn.setOnClickListener(view -> {
            // Load the image from URL
            Glide.with(this)
                    .load(HARDCODED_IMAGE_URL)
                    .into(imagePreview);
            isImageSelected = true;
        });

        postBtn.setOnClickListener(view -> {
            postMessage = postField.getText().toString().trim();
            if (TextUtils.isEmpty(postMessage)) {
                postField.setError("Please write something to your community");
                postField.requestFocus();
            } else {
                postRequest(postMessage, 3, 1);
            }
        });

        WebSocketManager5.getInstance().setWebSocketListener(PostActivity.this);

        /*listViewPosts.setOnItemLongClickListener((parent, view, position, id) -> {
            makeDELETErequest(position);
            return true;
        });*/

        listViewPosts.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int position, long l) {
                view.setBackgroundColor(ContextCompat.getColor(view.getContext(), R.color.Primary));

                try {
                    String msg = "Like";
                    WebSocketManager5.getInstance().sendMessage(msg);
                } catch (Exception e) {
                    Log.d("ExceptionSendMessage:", e.getMessage());
                }
            }
        });

    }
    /*private void showImageSelectionDialog() {
        // Inflate the GridView layout
        View dialogView = getLayoutInflater().inflate(R.layout.post_activity, null);
        GridView gridView = dialogView.findViewById(R.id.gridView);

        // Set the adapter for the GridView
        gridView.setAdapter(new ImageAdapter());

        // Create and show the AlertDialog
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Select an Image");
        builder.setView(dialogView);

        AlertDialog dialog = builder.create();
        dialog.show();

        // Handle item click
        gridView.setOnItemClickListener((parent, view, position, id) -> {
            // Load the selected image URL
            Glide.with(this)
                    .load(HARDCODED_IMAGE_URL)
                    .into(imagePreview);

            // Store the selected image URL

            isImageSelected = true;

            // Dismiss the dialog
            dialog.dismiss();
        });
    }*/

    /**
     * this method is the volley request that is made to the backend when a user attempts to make a post. The information for the
     * caption, author id, and/or retailer id are passed as parameters. This is then saved in table in the backend.
     *
     * @param caption this is the actual text that the user enters and then is displayed when they hit post
     *                it is saved in an edit text view and the string is obtained and used as the parameter.
     * @param authorID this is what is used to find the authors name in the database.
     *                 Then it the authors name is displayed below the post. The authors name is usually saved when they log in
     * @param retailerID this is what is used to find the retailer that made the post. If they are logged in as a retailer this is used instead of author id.
     */
    private void postRequest(String caption, int authorID, int retailerID) {
        JSONObject jsonObject = new JSONObject();
        try {
            jsonObject.put("caption", caption);
            jsonObject.put("authorId", authorID);
            jsonObject.put("retailerId", retailerID);
            if (isImageSelected) {
                jsonObject.put("imageUrl", HARDCODED_IMAGE_URL);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.POST, URL_POST_CREATE, jsonObject,
                response -> {
                    try {
                        postID = response.getInt("postID");
                        Log.d("PostID", String.valueOf(postID));

                        postList.add(caption + (isImageSelected ? " (with image)" : ""));
                        adapter.notifyDataSetChanged();
                        postField.setText("");
                        imagePreview.setImageResource(android.R.color.transparent);
                        isImageSelected = false;
                        Toast.makeText(getApplicationContext(), "Post created successfully", Toast.LENGTH_SHORT).show();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> {
                    VolleyLog.d("Error: " + error.getMessage());
                    Toast.makeText(getApplicationContext(), "Error creating post", Toast.LENGTH_SHORT).show();
                });

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
    }

    /**
     * This method sends a delete request to the backend to remove the post from the table.
     * @param position this parameter specifies which post in the posts array should be
     *                 removed.
     *
     */
    public void makeDELETErequest(final int position) {
        String URL = URL_POST_DELETE + "?postId=" + postID;
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.DELETE, URL, null,
                response -> {
                    postList.remove(position);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(getApplicationContext(), "Post deleted successfully", Toast.LENGTH_SHORT).show();
                },
                error -> {
                    error.printStackTrace();
                    Toast.makeText(getApplicationContext(), "Error deleting post", Toast.LENGTH_SHORT).show();
                });

        Volley.newRequestQueue(this).add(jsonObjectRequest);
    }

/*
    private void GET_notificationsList(int userId) {
        final String URL = URL_JSON_ARRAY + "notification" + "?userId=" + userId;

        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        try {
                            listView = findViewById(R.id.notifList);

                            for (int i = 0; i < response.length(); i++) {
                                JSONObject item = response.getJSONObject(i);
                                String notification = item.getString("message");
                                notiList.add(notification);
                                notifications.add(item);
                            }
                            listView.setAdapter(adapter1);

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("GET Error", error.toString());
                    }
                }) {
            @Override
            public Map<String, String> getHeaders() {
                Map<String, String> headers = new HashMap<>();
                headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                headers.put("Content-Type", "application/json");
                return headers;
            }

            @Override
            protected Map<String, String> getParams() {
                return new HashMap<>();
            }
        };

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
    }*/




    @Override
    public void onWebSocketMessage(String message) {
//        runOnUiThread(() -> {
//            String s = listViewPosts.getText().toString();
//            listViewPosts.setText(s + "\n"+message);
//        });
    }

    @Override
    public void onWebSocketClose(int code, String reason, boolean remote) {
//        String closedBy = remote ? "server" : "local";
//        runOnUiThread(() -> {
//            String s = msgTv.getText().toString();
//            msgTv.setText(s + "\n---\nConnection closed by " + closedBy + "\nReason: " + reason);
//
//        });
    }

    @Override
    public void onWebSocketOpen(ServerHandshake handshakedata) {}

    @Override
    public void onWebSocketError(Exception ex) {}

}


