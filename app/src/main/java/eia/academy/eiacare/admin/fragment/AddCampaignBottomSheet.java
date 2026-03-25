package eia.academy.eiacare.admin.fragment;


import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;

import eia.academy.eiacare.R;
import eia.academy.eiacare.model.Campaign;
import eia.academy.eiacare.model.DonationMethods;

public class AddCampaignBottomSheet extends BottomSheetDialogFragment {

    private TextInputEditText etTitle, etDescription, etTargetAmount;
    private TextInputEditText etVodafone, etEtisalat, etOrange, etBank;
    private Button btnSave;

    private FirebaseFirestore db;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.bottom_sheet_add_campaign, container, false);

        etTitle = view.findViewById(R.id.etTitle);
        etDescription = view.findViewById(R.id.etDescription);
        etTargetAmount = view.findViewById(R.id.etTargetAmount);
        etVodafone = view.findViewById(R.id.etVodafone);
        etEtisalat = view.findViewById(R.id.etEtisalat);
        etOrange = view.findViewById(R.id.etOrange);
        etBank = view.findViewById(R.id.etBank);
        btnSave = view.findViewById(R.id.btnSave);

        db = FirebaseFirestore.getInstance();

        btnSave.setOnClickListener(v -> saveCampaign());

        return view;
    }

    private void saveCampaign() {
        String title = etTitle.getText().toString().trim();
        String description = etDescription.getText().toString().trim();
        String targetStr = etTargetAmount.getText().toString().trim();
        String vodafone = etVodafone.getText().toString().trim();
        String etisalat = etEtisalat.getText().toString().trim();
        String orange = etOrange.getText().toString().trim();
        String bank = etBank.getText().toString().trim();

        if (title.isEmpty() || description.isEmpty() || targetStr.isEmpty()) {
            Toast.makeText(getContext(), "يرجى ملء الحقول الأساسية", Toast.LENGTH_SHORT).show();
            return;
        }

        double targetAmount;
        try {
            targetAmount = Double.parseDouble(targetStr);
        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "المبلغ المستهدف غير صحيح", Toast.LENGTH_SHORT).show();
            return;
        }

        DonationMethods methods = new DonationMethods(vodafone, etisalat, orange, bank);
        String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
        Campaign campaign = new Campaign(title, description, targetAmount, methods, userId);

        db.collection("campaigns")
                .add(campaign)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(getContext(), "تمت إضافة الحملة بنجاح", Toast.LENGTH_SHORT).show();
                    dismiss();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(getContext(), "فشل الحفظ: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}