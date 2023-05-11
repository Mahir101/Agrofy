package org.lant.agrofy.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import org.lant.agrofy.R;
import org.lant.agrofy.dto.Crop;

import java.util.List;

public class CropRecyclerViewAdapter extends RecyclerView.Adapter<CropRecyclerViewAdapter.ViewHolder> {
    private List<Crop> crops;
    private LayoutInflater inflater;

    public CropRecyclerViewAdapter(Context context, List<Crop> crops) {
        this.inflater = LayoutInflater.from(context);
        this.crops = crops;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.item_crop, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Crop crop = crops.get(position);
        holder.tvCropName.setText(crop.getName());
    }

    @Override
    public int getItemCount() {
        return crops.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvCropName;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCropName = itemView.findViewById(R.id.tv_crop_name);
        }
    }
}
