package eia.academy.eiacare.admin.fragment;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;

import eia.academy.eiacare.R;
import eia.academy.eiacare.main.MainActivity;

public class DashboardFragment extends Fragment {

    private AdminViewModel mViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_admin_dashboard, container, false);

        FloatingActionButton fab = root.findViewById(R.id.fabAddCampaign);
        fab.setOnClickListener(v -> {
            AddCampaignBottomSheet bottomSheet = new AddCampaignBottomSheet();
            bottomSheet.show(getParentFragmentManager(), bottomSheet.getTag());
        });

        MaterialToolbar toolbar = root.findViewById(R.id.toolbar);
//        if (getActivity() != null) {
//            ((AppCompatActivity) getActivity()).setSupportActionBar(toolbar);
//        }
        toolbar.setTitle("مرحبا بك, " + FirebaseAuth.getInstance().getCurrentUser().getDisplayName());
        toolbar.setSubtitle("منظم حملات");

        toolbar.setOnMenuItemClickListener(item -> {
            int itemId = item.getItemId();
            if (itemId == R.id.action_edit_profile) {
                startActivity(new Intent(getActivity(), MainActivity.class));
                return true;
            } else if (itemId == R.id.action_logout) {
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(getActivity(), MainActivity.class));
                if (getActivity() != null) {
                    getActivity().finish();
                }
                return true;
            }
            return false;
        });


        return root;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        mViewModel = new ViewModelProvider(this).get(AdminViewModel.class);
    }

}