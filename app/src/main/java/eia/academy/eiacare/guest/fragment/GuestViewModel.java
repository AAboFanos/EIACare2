package eia.academy.eiacare.guest.fragment;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

import eia.academy.eiacare.model.Campaign;

public class GuestViewModel extends ViewModel {
    private final MutableLiveData<List<Campaign>> myCampaigns = new MutableLiveData<>();
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();
    private final String currentUserId = FirebaseAuth.getInstance().getCurrentUser().getUid();

    public GuestViewModel() {
        loadMyCampaigns();
    }

    public LiveData<List<Campaign>> getMyCampaigns() {
        return myCampaigns;
    }

    private void loadMyCampaigns() {
        db.collection("campaigns")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        return;
                    }
                    if (value != null) {
                        List<Campaign> list = new ArrayList<>();
                        for (QueryDocumentSnapshot doc : value) {
                            Campaign campaign = doc.toObject(Campaign.class);
                            campaign.setId(doc.getId());
                            list.add(campaign);
                        }
                        myCampaigns.setValue(list);
                    } else {
                        myCampaigns.setValue(new ArrayList<>());
                    }
                });
    }


    public void deleteCampaign(Campaign campaign) {
        db.collection("campaigns").document(campaign.getId()).delete();
    }


}