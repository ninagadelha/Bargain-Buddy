package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * WishlistActivity is used to store/edit a specific user's wishlist. The user is able to add items
 * (future wants or can be used as a normal grocery list), to their list to store for later. The user
 * is also able to remove/replace (edit) their list whenever they want. The user can also change the
 * name of their wishlist. All information is saved in real time.
 */
public class WishlistActivity extends AppCompatActivity {

    /**
     * This int corresponds the user's Id, used to obtain the correct wishlist per user
     */
    int id;

    /**
     * These are buttons. The homeBTN takes the user back to the homepgae and then getListBTN
     * sends a GET request to obtain their wishlist.
     */
    private TextView homeBTN, getListBTN;

    /**
     * This URL is the base url used to build off to make more specific request (maps to backend)
     */
    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";

    /**
     * This is the listView used to display the user's wishlist
     */
    ListView listView;

    /**
     * This is an adpater used to help format the listView correctly
     */
    ArrayAdapter<String> adapter;

    /**
     * This is the list (made up of Strings) that will be used to get all the Wishlist items
     * and display them to the listView.
     */
    ArrayList<String> UserWishlist = new ArrayList<>();

    /**
     * Used to add and remove items from the adapter/listView
     */
    ArrayList<JSONObject> items = new ArrayList<>();

    /**
     * Input1 is where the user can write an item to their wishlist. Wlistname is the place a user
     * can edit/update their wishlist name
     */
    EditText input1, Wlistname;

    /**
     * Enter is used to add the item to the user's wishlist. updateWlist is used to update the
     * listName after the new name is typed
     */
    ImageView enter, updateWlist;

    /**
     * OnCreate methods sets up the basic view for the Wishlist activity. All buttons and field
     * views are initialized here. The adapter sets up its connection with listView and all
     * OnClickListeners are set to function. GET, PUT and POST requests are linked with correct buttons
     * and toast is set with prompts when triggered.
     * @param savedInstanceState
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wishlist);

        input1 = findViewById(R.id.input1);
        enter = findViewById(R.id.add1);

        Wlistname = findViewById(R.id.listName);
        updateWlist = findViewById(R.id.upWlist);

        listView = findViewById(R.id.listview1);
        adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, UserWishlist);
        listView.setAdapter(adapter);
        homeBTN = findViewById(R.id.returnHomeBTN);
        getListBTN = findViewById(R.id.getWishlist1);

        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                String name = UserWishlist.get(i);
                try {
                    removeItem(i);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                makeToast(name);
            }
        });

        enter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = input1.getText().toString();
                if(text == null || text.length() == 0){
                    makeToast("Enter an item");
                }
                else{
                    makePOSTrequest(text);
                    addItem(text);
                    input1.setText("");
                    makeToast("Added: " + text);
                }
            }
        });

        updateWlist.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String listName1 = Wlistname.getText().toString();
                if(listName1 == null || listName1.length() == 0){
                    makeToast("Enter a wishlist name");
                }
                else{
                    makePUTrequest(listName1);
                    Wlistname.setText("");
                    EditText editText = findViewById(R.id.listName);
                    editText.setHint(listName1);
                    makeToast("Wishlist name updated");
                }
            }
        });

        getListBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                makeGETrequest(4);
            }
        });

        homeBTN.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent1 = new Intent(WishlistActivity.this, MainPageActivity.class);
                startActivity(intent1);
            }
        });
    }

    /**
     * This method is used to remove an item from the listView, when the corresponding column
     * is clicked. It triggers a DEL request and updates the adapter/listview after the request
     * is done.
     * @param remover
     * @throws JSONException
     */
    public void removeItem(int remover) throws JSONException {
        JSONObject item = items.get(remover);
        if(item == null)
            return;
        makeDELETErequest(item.getInt("id"));
        UserWishlist.remove(remover);
        items.remove(remover);
        listView.setAdapter(adapter);
    }

    /**
     * This method adds an item to the list and updates the adpater/listview
     * @param item
     */
    public void addItem(String item){
        UserWishlist.add(item);
        listView.setAdapter(adapter);
    }

    /**
     * This method is used to allow 'Toast' to be displayed whenever it is called in this class
     */
    Toast t;
    private void makeToast(String s){
        if(t != null) t.cancel();
        t = Toast.makeText(getApplicationContext(), s, Toast.LENGTH_SHORT);
        t.show();
    }

    /**
     * This GET request is triggered when the user clicks the 'get list' button. This request
     * takes all items from a user's wishlist and displays each item in a different column in
     * the listView/adapter.
     * @param userId
     */
    private void makeGETrequest(int userId) {

        ArrayList<Integer> UserUD =  new ArrayList<>();
        ArrayList<String> UserWishlist = new ArrayList<>();
        final String URL = URL_JSON_ARRAY + "items?userId=" + userId;

        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null, // Pass null as the request body since it's a GET request
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("GET Response", response.toString());
                        try {
                            adapter = new ArrayAdapter<>(getApplicationContext(), android.R.layout.simple_list_item_1, UserWishlist);

                            for (int i = 0; i < response.length(); i++) {
                                JSONObject item = response.getJSONObject(i);
                                int Userid = item.getInt("userId");
                                String itemName = item.getString("item"); // Adjust the key as per your JSON structure

                                UserWishlist.add(itemName);
                                items.add(item);
                            }
                            listView.setAdapter(adapter);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                        //responceBox.setText(response.toString());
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
                Map<String, String> params = new HashMap<>();
//                params.put("param1", "value1");
//                params.put("param2", "value2");
                return params;
            }
        };

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
        ConfirmList();
    }

    /**
     * This method is called after the GET request and displays Toast to let the user know their
     * wishlist has been obtained
     */
    private void ConfirmList() {
        Toast.makeText(getApplicationContext(), "Getting Wishlist", Toast.LENGTH_LONG).show();
    }

    /**
     * This DEL request is triggered in the 'deleteItem' method. When an item is clicked (to be
     * deleted), this method sends the itemId (of the item wanting to be deleted) to the backend.
     * Listview/adapter is updated in the 'deleteItem' method, after the request is finished.
     * @param itemId
     */
    public void makeDELETErequest(int itemId) {
        final String URL = URL_JSON_ARRAY + "items/" + itemId;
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

        Volley.newRequestQueue(this).add(jsonObjectRequest);
        DisplayMessage();
    }

    /**
     * This method is used to let the user know their item has been deleted. It is called at the
     * end of the DEL request.
     */
    private void DisplayMessage() {
        Toast.makeText(getApplicationContext(), "Item deleted", Toast.LENGTH_LONG).show();
    }

    /**
     * This POST request is called once once a user has input a new item (to be added to their
     * wishlist) and hit the 'add' button. It takes the name of the item (sends it to the backend
     * table) and displays the item on the listview/adapter.
     * @param name
     */
    private void makePOSTrequest(String name) {
        final String URL = URL_JSON_ARRAY + "items";
        JSONObject jsonObject = new JSONObject();
        try {

            //input your API parameters
            jsonObject.put("userId", 4);
            jsonObject.put("item", name);
            jsonObject.put("price", 0);

        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.POST,
                URL, jsonObject,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("", response.toString());
                        //msgResponce2.setText(response.toString());
                    }
                }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                VolleyLog.d("", "Error: " + error.getMessage());
            }
        });

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
        UpdateWishList();
    }

    /**
     * This method is called after the POST request, confirming to the user that their item has
     * been added (wishlist has changed).
     */
    private void UpdateWishList() {
        Toast.makeText(getApplicationContext(), "Updating Wishlist", Toast.LENGTH_LONG).show();
    }

    /**
     * This PUT request method is called when a user wants to update their wishlist name. The
     * text the user wants to be their new list name is displayed on the Edit text field (where
     * the user types to change the name). It simply sends a PUT request to update the name of the
     * user's list.
     * @param listname
     */
    private void makePUTrequest(String listname) {
//        int id = 0;
//        final String URL = URL_JSON_ARRAY + "wishlist/" + "?userId=" + 4;
        JSONObject jsonObject = new JSONObject();

        JsonObjectRequest jsonObjReq = new JsonObjectRequest(Request.Method.GET,
                URL_JSON_ARRAY + "wishlist" + "?userId=" + 4, null,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            id = response.getInt("id");
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                        Log.d("", response.toString());
                        //msgResponce2.setText(response.toString());
                    }
                }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                VolleyLog.d("", "Error: " + error.getMessage());
            }
        });

        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);

        //input your API parameters
        try{
            jsonObject.put("userId", 4);
            jsonObject.put("listName", listname);
            jsonObject.put("total", 0);

        } catch (JSONException e) {
            e.printStackTrace();
        }

        JsonObjectRequest jsonObjReq1 = new JsonObjectRequest(Request.Method.PUT,
                URL_JSON_ARRAY + "wishlist/" + id, jsonObject,
                new Response.Listener<JSONObject>() {

                    @Override
                    public void onResponse(JSONObject response) {
//                        try {
//                            //id = response.getInt("userId");
//                        } catch (JSONException e) {
//                            throw new RuntimeException(e);
//                        }
                        Log.d("", response.toString());
                        //msgResponce2.setText(response.toString());
                    }
                }, new Response.ErrorListener() {

            @Override
            public void onErrorResponse(VolleyError error) {
                VolleyLog.d("", "Error: " + error.getMessage());
            }
        });
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq1);
        ChangeListName();
    }

    /**
     * This method is called at the end of the PUT request, confirming to the user that their
     * list name has been changes
     */
    private void ChangeListName() {
        Toast.makeText(getApplicationContext(), "Changing List name", Toast.LENGTH_LONG).show();
    }
}