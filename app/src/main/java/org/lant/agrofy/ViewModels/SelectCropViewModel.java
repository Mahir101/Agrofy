package org.lant.agrofy.ViewModels;

import android.app.Application;

import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;

import org.lant.agrofy.Repositories.SelectCropRepository;
import org.lant.agrofy.Data.Crop;
import org.lant.agrofy.Data.Farmer;

import java.util.ArrayList;
import java.util.List;

public class SelectCropViewModel extends AndroidViewModel {
    SelectCropRepository repository;
    public SelectCropViewModel(@NonNull Application application) {
        super(application);
        repository=new SelectCropRepository(application);
    }
    public LiveData<List<Crop>> getCrops(){
        return repository.getCrops();
    }

    public LiveData<Integer> postSelectedCrops(ArrayList<Crop> crops){
        Farmer farmer=new Farmer();
        farmer.setCrops(crops);
        return repository.postSelectedCrops(farmer);
    }
}
