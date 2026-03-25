package eia.academy.eiacare.admin.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.firestore.FirebaseFirestore;

import eia.academy.eiacare.R;
import eia.academy.eiacare.model.Campaign;

public class EditCampaignBottomSheet extends BottomSheetDialogFragment {

    private static final String ARG_CAMPAIGN_ID = "campaign_id";

    private String campaignId;
    private Campaign campaign;
    private FirebaseFirestore db;
    private TextInputEditText etTitle, etCurrentCollected, etAddAmount;

    public static EditCampaignBottomSheet newInstance(String campaignId) {
        EditCampaignBottomSheet fragment = new EditCampaignBottomSheet();
        Bundle args = new Bundle();
        args.putString(ARG_CAMPAIGN_ID, campaignId);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.bottom_sheet_edit_campaign, container, false);
        db = FirebaseFirestore.getInstance();

        if (getArguments() != null) {
            campaignId = getArguments().getString(ARG_CAMPAIGN_ID);
        }

        etTitle = view.findViewById(R.id.etTitle);
        etCurrentCollected = view.findViewById(R.id.etCollectedAmount);
        etAddAmount = view.findViewById(R.id.etTargetAmount);
        Button btnSave = view.findViewById(R.id.btnSave);
        Button btnCancel = view.findViewById(R.id.btnCancel);

        loadCampaignData();

        btnSave.setOnClickListener(v -> addAmount());
        btnCancel.setOnClickListener(v -> dismiss());

        return view;
    }

    private void loadCampaignData() {
        if (campaignId == null || campaignId.isEmpty()) {
            Toast.makeText(getContext(), "خطأ: معرف الحملة غير موجود", Toast.LENGTH_SHORT).show();
            dismiss();
            return;
        }
        db.collection("campaigns").document(campaignId)
                .get()
                .addOnSuccessListener(documentSnapshot -> {
                    if (documentSnapshot.exists()) {
                        campaign = documentSnapshot.toObject(Campaign.class);
                        if (campaign != null) {
                            campaign.setId(documentSnapshot.getId());

                            etTitle.setText(campaign.getTitle());
                            etCurrentCollected.setText(String.valueOf(campaign.getCollectedAmount()));
                        }
                    } else {
                        Toast.makeText(getContext(), "الحملة غير موجودة", Toast.LENGTH_SHORT).show();
                        dismiss();
                    }
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getContext(), "فشل تحميل البيانات: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    dismiss();
                });
    }

    private void addAmount() {
        String addAmountStr = etAddAmount.getText().toString().trim();
        if (addAmountStr.isEmpty()) {
            Toast.makeText(getContext(), "أدخل المبلغ المضاف", Toast.LENGTH_SHORT).show();
            return;
        }
        double addAmount;
        try {
            addAmount = Double.parseDouble(addAmountStr);
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "المبلغ غير صحيح", Toast.LENGTH_SHORT).show();
            return;
        }
        if (addAmount <= 0) {
            Toast.makeText(getContext(), "المبلغ يجب أن يكون أكبر من صفر", Toast.LENGTH_SHORT).show();
            return;
        }

        double newCollected = campaign.getCollectedAmount() + addAmount;
        db.collection("campaigns").document(campaignId)
                .update("collectedAmount", newCollected)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(getContext(), String.format("تم إضافة %.2f جنيه", addAmount), Toast.LENGTH_SHORT).show();
                    dismiss();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getContext(), "فشل التحديث: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}