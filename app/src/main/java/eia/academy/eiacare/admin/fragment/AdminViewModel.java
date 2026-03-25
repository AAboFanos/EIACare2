package eia.academy.eiacare.admin.fragment;

import android.util.Log;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import eia.academy.eiacare.model.Campaign;

public class AdminViewModel extends ViewModel {
    private final MutableLiveData<List<Campaign>> myCampaigns = new MutableLiveData<>();
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public AdminViewModel() {
        loadMyCampaigns();
        alert.setValue("");

    }

    public void refresh() {
        loadMyCampaigns();
    }

    public LiveData<List<Campaign>> getMyCampaigns() {
        return myCampaigns;
    }


    public MutableLiveData<String> alert = new MutableLiveData<>();



    public MutableLiveData<String> getAlert() {
        return alert;
    }

    private void loadMyCampaigns() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) return;
        String currentUserId = user.getUid();

        alert.setValue(currentUserId);


        try {
            db.collection("campaigns")
                    .whereEqualTo("creatorId", currentUserId).get()
                    .addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                        @Override
                        public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                            if(queryDocumentSnapshots != null) {
                                List<Campaign> list = new ArrayList<>();
                                for (QueryDocumentSnapshot doc : queryDocumentSnapshots) {
                                    Campaign campaign = doc.toObject(Campaign.class);
                                    campaign.setId(doc.getId());
                                    list.add(campaign);
                                }
                                myCampaigns.setValue(list);
                            }
                        }
                    })
                    .addOnFailureListener(new OnFailureListener() {
                        @Override
                        public void onFailure(@NonNull Exception e) {
                            alert.setValue(e.getLocalizedMessage());
                        }
                    });

        } catch (Exception exception) {
            alert.setValue(exception.getLocalizedMessage());
        }
    }

    public void deleteCampaign(Campaign campaign) {
        db.collection("campaigns").document(campaign.getId()).delete();
    }
}