package com.example.androidexample;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import com.android.volley.Response;
import com.android.volley.VolleyError;

/**
 * RetailerShopActivity is a page only Retailers (users with type 2) have access to. Here, they
 * are able to look up information regarding their itemshop. On open, the Retailer is provided
 * with the list that has the current status of their shop. They retrieve the item, stock amount,
 * and prices for all items they have available at their store. The retailer is able to manipulate
 * their shop. They can edit the price and/or stock amount of items, add new items and delete
 * items they do not have available anymore.
 * @author Nina Gadelha
 */
public class RetailerShopActivity extends AppCompatActivity {
    /**
     * Basic link used to get more specific paths based on request type
     */
    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";

    /**
     * Button that allows the user to return to the homepage
     */
    private TextView homeBtn;

    /**
     * Listview that hold all of the reatiler's items
     */
    private ListView listView;

    /**
     * This is the adapter that is used by our listview (allowing for more complex interactions
     * with the listview
     */
    private ProductAdapter adapter;

    /**
     * The array list where all of the retailer's products (info obtained from the backend),
     * are gotten upon request(s)
     */
    private ArrayList<JSONObject> products = new ArrayList<>();

    /**
     * Boolean that keeps track if itemshop list from backend has been obtained (upon request)
     */
    private boolean isDataLoaded = false;

    /**
     * This is the small icon that allows the Retailer to add an item to their shop (triggers
     * POST request
     */
    ImageView enter;

    /**
     * This is the text-field that allows the retailer to input the info they wish to update
     * their itemshop with. Ex; {item, stock, price}
     */
    EditText input1;

    /**
     * This OnCreate method sets up the basic view for the Retailer's shop. All images, text fields
     * and listviews are initialized and shown. Finally, at the end of this method, the GET request
     * that displays the initial itemshop list (before edits) is called.
     * @param savedInstanceState
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_retailershop);

        homeBtn = findViewById(R.id.returnHome);
        listView = findViewById(R.id.itemShopList);

        input1 = findViewById(R.id.inputField);
        enter = findViewById(R.id.add1);

        adapter = new ProductAdapter(this, products);
        listView.setAdapter(adapter);

        enter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String text = input1.getText().toString();
                if (!text.isEmpty()) {
                    addItem(text);
                    input1.setText("");
                }
            }
        });

        homeBtn.setOnClickListener(view -> {
            Intent intent = new Intent(RetailerShopActivity.this, MainPageActivity.class);
            startActivity(intent);
        });

        adapter.sendGETrequest(5);  // Using sample ID 5
    }

    /**
     * This method is called once the retailer adds an item (with correct info) to their shop.
     * It first splits the inputs up (based on positioning of ,) into three different strings.
     * Then, adds each item to a JSN Object (corresponing tag with backend) and makes the POST request.
     * If the retailer tries to add items using an invalid format, a message is displayed in the
     * LogCat. It sends the POST request to the backend, as well as updating the adapter/listview
     * on the Frontend side.
     * @param itemInput
     */
    public void addItem(String itemInput) {
        String[] itemDetails = itemInput.split(",");
        if (itemDetails.length == 3) {
            String itemName = itemDetails[0].trim();
            String stock = itemDetails[1].trim();
            String price = itemDetails[2].trim();

            JSONObject newItem = new JSONObject();
            try {
                newItem.put("item", itemName);
                newItem.put("stock", Integer.parseInt(stock));
                newItem.put("price", Double.parseDouble(price));

                adapter.sendPOSTrequest(newItem);

            } catch (JSONException e) {
                e.printStackTrace();
            }
        } else {
            Log.e("Input Error", "Invalid input format. Please enter in 'item, stock, price' format.");
        }
    }

    /**
     * Similar to the 'addItem' method, this deleteItem method is the opposite meaning with the
     * same functionality process. The retailer is able to click on a certain item in the listview
     * and delete that item. Once the item is presses, this function obtains the item id of the item
     * clicked. It then sends that itemId to the backend, using a DEL request, and removes that item
     * (and its corresponding info), from the adapter/listview.
     * @param position
     * @throws JSONException
     */
    private void deleteItem(int position) throws JSONException {
        if (products.isEmpty() || position < 0 || position >= products.size()) {
            Log.e("Delete Error", "Invalid position or empty products list");
            return;
        }

        JSONObject item = products.get(position);
        int itemId = item.optInt("id", -1);

        if (itemId == -1) {
            Log.e("DELETE Error", "Item does not have a valid ID; skipping deletion");
            return;
        }

        adapter.makeDELETErequest(itemId);
        products.remove(position);
        adapter.notifyDataSetChanged();
    }

    /**
     * This method is simply a helper method for the listview. To be able to allow the listview
     * to be apart of more complex actions, we must 'connect' it with an adapter. The adapter
     * handles the information being displayed on the listview, allowing us to have multiple
     * 'categories' in one column of a listview (item, stock, price).
     */
    public class ProductAdapter extends ArrayAdapter<JSONObject> {

        /**
         * Used for listview layout info
         */
        private Context context;

        /**
         * The array list where all of the retailer's products (info obtained from the backend),
         * are gotten upon request(s)
         */
        private ArrayList<JSONObject> products;

        /**
         * This constructor simply sets variables equal to eachother
         * @param context
         * @param products
         */
        public ProductAdapter(Context context, ArrayList<JSONObject> products) {
            super(context, R.layout.activity_product_row, products);
            this.context = context;
            this.products = products;
        }

        /**
         * This methods also aids in allowing the listView to function with complex actions. It
         * mainly uses OnClickListeners to ensure info being edited is correctly formatted. It deals
         * with deleting items, updating the price and updating the stock.
         * @param position
         * @param convertView
         * @param parent
         * @return convertView
         */
        @Override
        public View getView(int position, View convertView, ViewGroup parent) {
            if (convertView == null) {
                convertView = LayoutInflater.from(context).inflate(R.layout.activity_product_row, parent, false);
            }

            TextView itemName = convertView.findViewById(R.id.itemName);
            EditText stockAmount = convertView.findViewById(R.id.stockAmount);
            EditText priceAmount = convertView.findViewById(R.id.priceAmount);

            if (products.size() == 0 || position >= products.size()) {
                Log.e("View Error", "Invalid position: " + position + " for size " + products.size());
                return convertView;
            }

            JSONObject product = products.get(position);
            try {
                itemName.setText(product.getString("item"));
                stockAmount.setText(String.valueOf(product.getInt("stock")));
                priceAmount.setText(String.valueOf(product.getDouble("price")));

                stockAmount.setOnFocusChangeListener((v, hasFocus) -> {
                    if (!hasFocus) {
                        stockAmount.postDelayed(() -> {
                            int newStock = Integer.parseInt(stockAmount.getText().toString());
                            sendPUTrequest(product, "stock", newStock, position);
                        }, 7000);
                    }
                });

                priceAmount.setOnFocusChangeListener((v, hasFocus) -> {
                    if (!hasFocus) {
                        priceAmount.postDelayed(() -> {
                            double newPrice = Double.parseDouble(priceAmount.getText().toString());
                            sendPUTrequest(product, "price", newPrice, position);
                        }, 7000);
                    }
                });

                convertView.setOnClickListener(v -> {
                    if (isDataLoaded && position >= 0 && position < products.size()) {
                        try {
                            deleteItem(position);
                        } catch (JSONException e) {
                            Log.e("Delete Error", "Error deleting item: " + e.getMessage());
                        }
                    } else {
                        Log.e("Delete Error", "Data is not loaded or invalid position");
                    }
                });

            } catch (JSONException e) {
                e.printStackTrace();
            }

            return convertView;
        }

        /**
         * This GET request is called at the beginning of our class (OnCreate method). This
         * request is used to obtain the Retailer's current shop. It obtains the item (name),
         * stock and price in the format of a JSN Array. It then adds these items to the
         * adpater/listView.
         * @param userId
         */
        private void sendGETrequest(int userId) {
            //final String URL = URL_JSON_ARRAY + "notification" + "?userId=" + userId;
            final String URL_GET_ITEMSHOP = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/get";

            JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                    Request.Method.GET,
                    URL_GET_ITEMSHOP,
                    null,
                    response -> {
                        try {
                            products.clear();
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject item = response.getJSONObject(i);
                                products.add(item);
                            }
                            isDataLoaded = true;
                            adapter.notifyDataSetChanged();
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    },
                    error -> Log.e("GET Error", error.toString())
            ) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                    headers.put("Content-Type", "application/json");
                    return headers;
                }
            };

            VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonArrReq);
        }

        /**
         * This PUT request is called whenever an item price or item stock is edited from the
         * listView. It takes the new value and replaces it with the old value. It differentiates
         * between if the 'stock' field or 'price' field is being edited. It then sends a PUT request
         * to the corresponding itemId and the correct field. Finally, it updates the adapter/listView\
         * with the new changes.
         * @param product
         * @param field
         * @param newValue
         * @param position
         */
        private void sendPUTrequest(JSONObject product, String field, Object newValue, int position) {
            final String URL = URL_JSON_ARRAY + "notifications" + "?id=" + product.optInt("id");
            final String URL_UPDATE_ITEMSHOP = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/put";

            JSONObject payload = new JSONObject();
            try {
                payload.put(field, newValue);
                payload.put("id", product.optInt("id"));
                Log.d("PUT Payload", payload.toString());
            } catch (JSONException e) {
                e.printStackTrace();
            }

            JsonObjectRequest jsonObjReq = new JsonObjectRequest(
                    Request.Method.PUT,
                    URL_UPDATE_ITEMSHOP,        // change to actual URL
                    payload,
                    response -> {
                        Log.d("PUT Response", response.toString());

                        try {
                            if (response.has("id")) {
                                if (field.equals("stock")) {
                                    product.put("stock", newValue);
                                } else if (field.equals("price")) {
                                    product.put("price", newValue);
                                }

                                products.set(position, product);

                                notifyDataSetChanged();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    },
                    error -> {
                        Log.e("PUT Error", error.toString());
                    }) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                    headers.put("Content-Type", "application/json");
                    return headers;
                }
            };

            VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(jsonObjReq);
        }

        /**
         * This POST request is used when a retailer wants to add a new item to thier stock. The
         * retailer first inputs {item, stock amount, price}, into the edit text field. After the
         * retailer selects the 'add' button, the 'addItem' method is called. In this method,
         * the POST request is triggered. It simply takes all fields from the edit text, and adds
         * it to a JSN Object. It calls the 'addItem' method and then sends this info to the backend,
         * and updates the adapter/listview.
         * @param newItem
         */
        public void sendPOSTrequest(JSONObject newItem) {
            final String URL_NEW_ITEM = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/post";

            JsonObjectRequest postRequest = new JsonObjectRequest(
                    Request.Method.POST,
                    URL_NEW_ITEM,
                    newItem,
                    response -> {
                        try {
                            if (response.has("id")) {
                                newItem.put("id", response.getInt("id"));
                            }

                            products.add(newItem);
                            notifyDataSetChanged();

                            Log.d("POST Response", response.toString());
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    },
                    error -> Log.e("POST Error", error.toString())
            ) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                    headers.put("Content-Type", "application/json");
                    return headers;
                }
            };

            VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(postRequest);
        }

        /**
         * This DEL request is called in the 'deleteItem' method. It obtains the itemId (param)
         * to ensure the correct item/info gets deleted. The adapter is then set/updates in the
         * 'deleteItem' method, after the DEL request is done.
         * @param itemId
         */
        private void makeDELETErequest(int itemId) {
            final String URL = URL_JSON_ARRAY + "notifications/" + itemId;  //change
            final String URL_DEL_ITEM = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/delete";
            JsonObjectRequest deleteRequest = new JsonObjectRequest(
                    Request.Method.DELETE,
                    URL_DEL_ITEM,
                    null,
                    response -> Log.d("DELETE Response", "Deleted item with ID: " + itemId),
                    error -> Log.e("DELETE Error", error.toString())
            ) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                    headers.put("Content-Type", "application/json");
                    return headers;
                }
            };

            VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(deleteRequest);
        }
    }
}