package com.example.customlistview;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

public class CustomAdapter extends ArrayAdapter<String> {

    Context context;
    String[] items;
    int[] images;

    public CustomAdapter(Context context, String[] items, int[] images) {
        super(context, R.layout.row_item, items);
        this.context = context;
        this.items = items;
        this.images = images;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {

        LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View rowView = inflater.inflate(R.layout.row_item, parent, false);

        ImageView imageView = rowView.findViewById(R.id.itemImage);
        TextView textView = rowView.findViewById(R.id.itemText);

        imageView.setImageResource(images[position]);
        textView.setText(items[position]);

        return rowView;
    }
}