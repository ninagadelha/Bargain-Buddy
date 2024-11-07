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
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class RetailerShopActivity extends AppCompatActivity {
    private static final String URL_JSON_ARRAY = "http://coms-3090-027.class.las.iastate.edu:8080/";
    private TextView homeBtn;
    private ListView listView;
    private ProductAdapter adapter;
    private ArrayList<JSONObject> products = new ArrayList<>();
    private ArrayList<String> items = new ArrayList<>();
    private boolean isDataLoaded = false;
    ImageView enter;
    EditText input1;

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
                    //makePOSTrequest(text);
                    addItem(text);
                    input1.setText("");
            }
        });

        homeBtn.setOnClickListener(view -> {
            Intent intent = new Intent(RetailerShopActivity.this, MainPageActivity.class);
            startActivity(intent);
        });

        GET_shopList(5);  // Using sample ID 5
    }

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

    private void GET_shopList(int userId) {
        final String URL = URL_JSON_ARRAY + "notification" + "?userId=" + userId;
        final String testURL = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/get";

        JsonArrayRequest jsonArrReq = new JsonArrayRequest(
                Request.Method.GET,
                testURL,    // change to URL
                null,
                response -> {
                    try {
                        if (response.length() == 0) {
                            Log.d("GET Response", "No items found");
                        } else {
                            for (int i = 0; i < response.length(); i++) {
                                JSONObject item = response.getJSONObject(i);
                                Log.d("GET Item", item.toString());
                                products.add(item);
                            }
                            isDataLoaded = true;
                        }
                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                },
                error -> Log.e("GET Error", error.toString())) {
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

    public class ProductAdapter extends ArrayAdapter<JSONObject> {
        private Context context;
        private ArrayList<JSONObject> products;

        public ProductAdapter(Context context, ArrayList<JSONObject> products) {
            super(context, R.layout.activity_product_row, products);
            this.context = context;
            this.products = products;
        }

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
                        int newStock = Integer.parseInt(stockAmount.getText().toString());
                        updateBackendField(product, "stock", newStock, position);
                    }
                });

                priceAmount.setOnFocusChangeListener((v, hasFocus) -> {
                    if (!hasFocus) {
                        double newPrice = Double.parseDouble(priceAmount.getText().toString());
                        updateBackendField(product, "price", newPrice, position);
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

        private void deleteItem(int position) throws JSONException {
            Log.d("Delete Check", "Products list size before delete: " + products.size());

            if (products.isEmpty()) {
                Log.e("Delete Error", "Products list is empty");
                return;
            }

            if (position < 0 || position >= products.size()) {
                Log.e("Delete Error", "Invalid position: " + position);
                return;
            }

            JSONObject item = products.get(position);
            if (item == null) {
                Log.e("Delete Error", "Item at position " + position + " is null");
                return;
            }

            Log.d("DELETE Item", item.toString());

            int itemId = item.optInt("id", -1);
            Log.d("DELETE Item ID", String.valueOf(itemId));

            if (itemId == -1) {
                Log.e("DELETE Error", "Invalid item ID for item: " + item.toString());
                return;
            }

            makeDELETErequest(itemId);

            Log.d("Delete Check", "Products list size after DELETE request: " + products.size());

            products.remove(position);

            Log.d("Products after removal", products.toString());

            adapter.notifyDataSetChanged();
        }

        private void updateBackendField(JSONObject product, String field, Object newValue, int position) {
            final String URL = URL_JSON_ARRAY + "notifications" + "?id=" + product.optInt("id");
            final String testURL = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/put";  // Ensure this is the correct URL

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
                    testURL,        // change to actual URL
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

        private void makeDELETErequest(int itemId) {
            final String URL = URL_JSON_ARRAY + "notifications/" + itemId;
            final String testURL = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/delete";

            JsonObjectRequest deleteReq = new JsonObjectRequest(
                    Request.Method.DELETE,
                    testURL,    // change to actual URL
                    null,
                    response -> Log.d("DELETE Response", response.toString()),
                    error -> Log.e("DELETE Error", error.toString())) {
                @Override
                public Map<String, String> getHeaders() {
                    Map<String, String> headers = new HashMap<>();
                    headers.put("Authorization", "Bearer YOUR_ACCESS_TOKEN");
                    headers.put("Content-Type", "application/json");
                    return headers;
                }
            };

            VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(deleteReq);
        }

        private void sendPOSTrequest(JSONObject newItem) {
            final String testURL = "https://30ff239d-c0f0-42fa-8e89-160851a9da12.mock.pstmn.io/post";  // Replace with your actual URL

            JsonObjectRequest postRequest = new JsonObjectRequest(
                    Request.Method.POST,
                    testURL,
                    newItem,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            Log.d("POST Response", response.toString());
                            products.add(newItem);
                            adapter.notifyDataSetChanged();
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Log.e("POST Error", error.toString());
                        }
                    }) {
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
    }
}