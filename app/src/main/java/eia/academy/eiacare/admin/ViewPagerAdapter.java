package eia.academy.eiacare.admin;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import eia.academy.eiacare.admin.fragment.DashboardFragment;
import eia.academy.eiacare.admin.fragment.PostFragment;

public  class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(@NonNull FragmentActivity fa) {
        super(fa);
    }
    @NonNull
    @Override
    public Fragment createFragment(int position) {

        switch (position) {
            case 0:
                return new DashboardFragment();
            case 1:
                return new PostFragment();
        }

        return new DashboardFragment();
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}

