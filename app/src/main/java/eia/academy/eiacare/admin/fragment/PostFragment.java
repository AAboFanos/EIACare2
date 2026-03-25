package eia.academy.eiacare.admin.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import android.widget.Toolbar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.appbar.MaterialToolbar;

import eia.academy.eiacare.R;
import eia.academy.eiacare.admin.CampaignAdapter;
import eia.academy.eiacare.model.Campaign;

public class PostFragment extends Fragment {

    private AdminViewModel viewModel;
    private RecyclerView recyclerView;
    private CampaignAdapter adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_admin_post, container, false);

        ((MaterialToolbar)root.findViewById(R.id.toolbar)).setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                viewModel.refresh();
            }
        });
        recyclerView = root.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new CampaignAdapter(null, new CampaignAdapter.OnItemClickListener() {
            @Override
            public void onItemClick(Campaign campaign) {

            }

            @Override
            public void onDeleteClick(Campaign campaign) {
                viewModel.deleteCampaign(campaign);
            }

            @Override
            public void onEditClick(Campaign campaign) {
                EditCampaignBottomSheet bottomSheet = EditCampaignBottomSheet.newInstance(campaign.getId());
                bottomSheet.show(getParentFragmentManager(), "edit_campaign");

            }
        });
        recyclerView.setAdapter(adapter);

        return root;
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(AdminViewModel.class);
        viewModel.getMyCampaigns().observe(getViewLifecycleOwner(), campaigns -> {
            if (campaigns != null) {
                adapter.updateList(campaigns);
            }
        });

        viewModel.getAlert().observe(getViewLifecycleOwner(), messsage -> {
            if(!messsage.isEmpty()) {
                Toast.makeText(requireActivity(), messsage, Toast.LENGTH_SHORT).show();
            }
        });

    }

}