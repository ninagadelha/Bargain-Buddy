package com.example.androidexample;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class ListAdapterView extends ArrayAdapter<String> {

    Context context;
    ArrayList<String> list;

    public ListAdapterView(Context context, ArrayList<String> items){
        super(context, R.layout.list_row, items);
        this.context = context;
        list = items;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent){
        if(convertView == null){
            LayoutInflater layoutInflater = (LayoutInflater) context.getSystemService(PostActivity.LAYOUT_INFLATER_SERVICE);
            convertView = layoutInflater.inflate(R.layout.list_row, null);

            TextView number = convertView.findViewById(R.id.number);
            number.setText(position + 1 + ".");

            TextView name = convertView.findViewById(R.id.name);
            name.setText(list.get(position));

            ImageView add = convertView.findViewById(R.id.incStock);
            ImageView remove = convertView.findViewById(R.id.decStock);

            add.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ItemShopActivity.addItem(list.get(position));
                    //makeDELETErequest
                }
            });

            remove.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ItemShopActivity.removeItem(list.get(position));
                    //makePOSTrequest
                }
            });

        }
        return convertView;
    }

}


