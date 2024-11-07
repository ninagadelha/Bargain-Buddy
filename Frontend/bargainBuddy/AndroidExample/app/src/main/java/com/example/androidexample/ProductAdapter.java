package com.example.androidexample;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.TextView;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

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

        JSONObject product = products.get(position);
        try {
            itemName.setText(product.getString("item"));
            stockAmount.setText(String.valueOf(product.getInt("stock")));
            priceAmount.setText(String.valueOf(product.getDouble("price")));

            //for edit stock
            stockAmount.setOnFocusChangeListener((v, hasFocus) -> {
                if (!hasFocus) {
                    int newStock = Integer.parseInt(stockAmount.getText().toString());
                    try {
                        updateBackendStock(product.getInt("id"), newStock);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
            });

            //for edit price
            priceAmount.setOnFocusChangeListener((v, hasFocus) -> {
                if (!hasFocus) {
                    double newPrice = Double.parseDouble(priceAmount.getText().toString());
                    try {
                        updateBackendPrice(product.getInt("id"), newPrice);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
            });

            //delete item when clicked
            convertView.setOnClickListener(v -> deleteItem(position));

        } catch (JSONException e) {
            e.printStackTrace();
        }

        return convertView;
    }

    private void deleteItem(int position) {
        products.remove(position);
        notifyDataSetChanged();
        //make DEL request
    }

    private void updateBackendStock(int id, int newStock) {
        //make PUT request
    }

    private void updateBackendPrice(int id, double newPrice) {
        //make PUT request
    }
}