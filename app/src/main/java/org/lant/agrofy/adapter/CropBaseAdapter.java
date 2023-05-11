package org.lant.agrofy.adapter;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import org.lant.agrofy.R;
import org.lant.agrofy.dto.Crop;

import java.util.List;

public class CropBaseAdapter extends BaseAdapter {
    private Context context;
    private List<Crop> crops;

    public CropBaseAdapter(Context context, List<Crop> crops) {
        this.context = context;
        this.crops = crops;
    }

    @Override
    public int getCount() {
        return crops.size();
    }

    @Override
    public Object getItem(int position) {
        return crops.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;

        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_crop, parent, false);
            // TODO: fix it
            holder = new ViewHolder();
            holder.tvCropName = convertView.findViewById(R.id.tv_crop_name);
            // TODO: fix it

            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Crop crop = crops.get(position);
        holder.tvCropName.setText(crop.getName());

        return convertView;
    }

    static class ViewHolder {
        TextView tvCropName;
    }
}
