package org.lant.agrofy.adapter;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import org.lant.agrofy.dto.Crop;

import java.util.List;

public class CropAdapter extends ArrayAdapter<Crop> {

    public CropAdapter(Context context, List<Crop> crops) {
        super(context, 0, crops);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(android.R.layout.simple_list_item_1, parent, false);
        }

        Crop crop = getItem(position);

        TextView tvCropName = convertView.findViewById(android.R.id.text1);
        tvCropName.setText(crop.getName());

        return convertView;
    }
}
