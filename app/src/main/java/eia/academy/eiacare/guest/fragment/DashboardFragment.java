package eia.academy.eiacare.guest.fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.firebase.auth.FirebaseAuth;

import eia.academy.eiacare.R;
import eia.academy.eiacare.main.MainActivity;

public class DashboardFragment extends Fragment {

    private GuestViewModel viewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_guest_dashboard, container, false);

        MaterialToolbar toolbar = root.findViewById(R.id.toolbar);
//        if (getActivity() != null) {
//            ((AppCompatActivity) getActivity()).setSupportActionBar(toolbar);
//        }
        toolbar.setTitle("مرحبا بك, " + FirebaseAuth.getInstance().getCurrentUser().getDisplayName());
        toolbar.setSubtitle("زائر");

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
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(GuestViewModel.class);

    }
}