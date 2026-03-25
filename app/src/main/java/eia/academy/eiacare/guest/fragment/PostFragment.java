package eia.academy.eiacare.guest.fragment;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import eia.academy.eiacare.R;
import eia.academy.eiacare.guest.CampaignAdapter;
import eia.academy.eiacare.model.Campaign;
import eia.academy.eiacare.model.DonationMethods;

public class PostFragment extends Fragment {

    private GuestViewModel viewModel;
    private RecyclerView recyclerView;
    private CampaignAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_guest_post, container, false);

        recyclerView = root.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new CampaignAdapter(new java.util.ArrayList<>(), new CampaignAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Campaign campaign) {
                showCampaignDetailsDialog(campaign);
            }

            @Override
            public void onDeleteClick(Campaign campaign) {
                if (viewModel != null) {
                    viewModel.deleteCampaign(campaign);
                }
            }

            @Override
            public void onEditClick(Campaign campaign) {

             }
        });
        recyclerView.setAdapter(adapter);

        return root;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(GuestViewModel.class);
        viewModel.getMyCampaigns().observe(getViewLifecycleOwner(), campaigns -> {
            if (campaigns != null) {
                adapter.updateList(campaigns);
            }
        });
    }

    private void showCampaignDetailsDialog(Campaign campaign) {
        MaterialAlertDialogBuilder builder = new MaterialAlertDialogBuilder(requireContext());

        View dialogView = LayoutInflater.from(requireContext())
                .inflate(R.layout.dialog_campaign_details, null);

        TextView tvDescription = dialogView.findViewById(R.id.tvDescription);
        LinearLayout llDonationMethods = dialogView.findViewById(R.id.llDonationMethods);

        tvDescription.setText(campaign.getDescription());

        DonationMethods methods = campaign.getDonationMethods();
        if (methods != null) {
            // Vodafone Cash
            if (methods.getVodafoneCash() != null && !methods.getVodafoneCash().isEmpty()) {
                View row = createDonationMethodRow(getString(R.string.vodafone_cash), methods.getVodafoneCash(),
                        v -> copyToClipboard(methods.getVodafoneCash(), getString(R.string.vodafone_cash)));
                llDonationMethods.addView(row);
            }
            // Etisalat Cash
            if (methods.getEtisalatCash() != null && !methods.getEtisalatCash().isEmpty()) {
                View row = createDonationMethodRow(getString(R.string.etisalat_cash), methods.getEtisalatCash(),
                        v -> copyToClipboard(methods.getEtisalatCash(), getString(R.string.etisalat_cash)));
                llDonationMethods.addView(row);
            }
            // Orange Cash
            if (methods.getOrangeCash() != null && !methods.getOrangeCash().isEmpty()) {
                View row = createDonationMethodRow(getString(R.string.orange_cash), methods.getOrangeCash(),
                        v -> copyToClipboard(methods.getOrangeCash(), getString(R.string.orange_cash)));
                llDonationMethods.addView(row);
            }
            // Bank Account
            if (methods.getBankAccount() != null && !methods.getBankAccount().isEmpty()) {
                View row = createDonationMethodRow(getString(R.string.bank_account), methods.getBankAccount(),
                        v -> copyToClipboard(methods.getBankAccount(), getString(R.string.bank_account)));
                llDonationMethods.addView(row);
            }
        } else {
            TextView tvNoMethods = new TextView(requireContext());
            tvNoMethods.setText(R.string.no_donation_methods);
            llDonationMethods.addView(tvNoMethods);
        }

        builder.setTitle(campaign.getTitle())
                .setView(dialogView)
                .setPositiveButton(android.R.string.cancel, (dialog, which) -> dialog.dismiss())
                .show();
    }

    private void copyToClipboard(String text, String label) {
        ClipboardManager clipboard = (ClipboardManager) requireContext().getSystemService(Context.CLIPBOARD_SERVICE);
        ClipData clip = ClipData.newPlainText(label, text);
        clipboard.setPrimaryClip(clip);
        Toast.makeText(requireContext(), getString(R.string.copied, label), Toast.LENGTH_SHORT).show();
    }

    private View createDonationMethodRow(String methodName, String value, View.OnClickListener copyListener) {
        View row = LayoutInflater.from(requireContext())
                .inflate(R.layout.item_donation_method, null);

        TextView tvMethodName = row.findViewById(R.id.tvMethodName);
        TextView tvMethodValue = row.findViewById(R.id.tvMethodValue);
        ImageButton btnCopy = row.findViewById(R.id.btnCopy);

        tvMethodName.setText(methodName);
        if (value != null && !value.isEmpty()) {
            tvMethodValue.setText(value);
            btnCopy.setVisibility(View.VISIBLE);
            btnCopy.setOnClickListener(copyListener);
        } else {
            tvMethodValue.setText("not provided");
            btnCopy.setVisibility(View.GONE);
        }

        return row;
    }
}