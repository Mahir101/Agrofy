package org.lant.agrofy.activities;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import org.lant.agrofy.R;

import java.util.ArrayList;
import java.util.List;

public class CropActivity extends Activity {
    private ListView cropListView;
    private ArrayAdapter<String> cropListAdapter;
    private List<String> crops;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_crop);

        cropListView = findViewById(R.id.cropListView);
        crops = new ArrayList<>();

        // Simulating backend API call to retrieve crop data
        retrieveCropData();

        // Set up the adapter and list view
        cropListAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, crops);
        cropListView.setAdapter(cropListAdapter);

        // Set item click listener
        cropListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedCrop = crops.get(position);
                exploreCrop(selectedCrop);
            }
        });
    }

    // Simulated method to retrieve crop data from the backend API
    private void retrieveCropData() {
        // Make API call here and populate the crops list
        // For simplicity, let's assume we have retrieved the following crop names
        crops.add("Wheat");
        crops.add("Corn");
        crops.add("Rice");
        crops.add("Soybeans");
    }

    // Method to explore the selected crop
    private void exploreCrop(String cropName) {
        // Make API calls to get additional crop details based on the selected crop
        // Update the UI with the crop details or navigate to a new activity for further exploration

        // For demonstration purposes, let's just display a toast message with the selected crop
        Toast.makeText(this, "Selected Crop: " + cropName, Toast.LENGTH_SHORT).show();
    }
}
