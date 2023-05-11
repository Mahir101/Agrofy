package org.lant.agrofy.activities;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import org.lant.agrofy.R;

public class FarmerProfileActivity extends AppCompatActivity {
    private EditText etName;
    private EditText etContact;
    private EditText etFarmOwnership;
    private Button btnSaveProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farmer_profile);

        etName = findViewById(R.id.et_name);
        etContact = findViewById(R.id.et_contact);
        etFarmOwnership = findViewById(R.id.et_farm_ownership);
        btnSaveProfile = findViewById(R.id.btn_save_profile);

        // Load existing profile data and populate the EditText fields
        loadProfileData();

        btnSaveProfile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveProfile();
            }
        });
    }

    private void loadProfileData() {
        // TODO: Fetch and populate existing profile data from a database or shared preferences
        // For example:
        String name = "John Doe";
        String contact = "johndoe@example.com";
        String farmOwnership = "Owned";

        etName.setText(name);
        etContact.setText(contact);
        etFarmOwnership.setText(farmOwnership);
    }

    private void saveProfile() {
        // Get the entered profile data
        String name = etName.getText().toString().trim();
        String contact = etContact.getText().toString().trim();
        String farmOwnership = etFarmOwnership.getText().toString().trim();

        // TODO: Perform validation on the entered data (e.g., check if fields are empty, validate email format, etc.)
        // If the data is valid, save it to a database or shared preferences
        // For example:

        // Save the profile data to the database or shared preferences
        // ...

        // Show a success message to the user
        Toast.makeText(this, "Profile saved successfully", Toast.LENGTH_SHORT).show();
    }
}
