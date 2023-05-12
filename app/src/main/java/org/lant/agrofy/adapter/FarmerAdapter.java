package org.lant.agrofy.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import org.lant.agrofy.R;
import org.lant.agrofy.dto.Farmer;

import java.util.List;

public class FarmerAdapter extends RecyclerView.Adapter<FarmerAdapter.ViewHolder> {

    private List<Farmer> farmers;
    private Context context;

    public FarmerAdapter(Context context, List<Farmer> farmers) {
        this.context = context;
        this.farmers = farmers;
    }

    @Override
    public FarmerAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.farmer_item, parent, false);
        return new FarmerAdapter.ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(FarmerAdapter.ViewHolder holder, int position) {
        Farmer farmer = farmers.get(position);
        holder.farmerName.setText(farmer.getName());
        holder.farmerAddress.setText(farmer.getAddress());
        holder.farmerPhone.setText(farmer.getPhone());
    }

    @Override
    public int getItemCount() {
        return farmers.size();
    }

    // FarmerAdapter.ViewHolder class

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView farmerName;
        TextView farmerAddress;
        TextView farmerPhone;

        public ViewHolder(View view) {
            super(view);
            farmerName = view.findViewById(R.id.farmer_name);
            farmerAddress = view.findViewById(R.id.farmer_address);
            farmerPhone = view.findViewById(R.id.farmer_phone);
        }
    }
}
