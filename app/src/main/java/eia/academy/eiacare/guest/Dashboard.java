package eia.academy.eiacare.guest;

import android.os.Bundle;
import android.widget.TableLayout;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import eia.academy.eiacare.R;

public class Dashboard extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_dashboard_guest);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ViewPagerAdapter viewPagerAdapter = new ViewPagerAdapter(this);
        ((ViewPager2)findViewById(R.id.viewPager2)).setAdapter(viewPagerAdapter);
        ((ViewPager2)findViewById(R.id.viewPager2)).setCurrentItem(0,false);

        new TabLayoutMediator(((TabLayout)findViewById(R.id.tabLayout)),((ViewPager2)findViewById(R.id.viewPager2)),(tab, p) -> {
            switch (p) {
                case 0: {
                        tab.setText("الرئيسية");
                } break;
                case 1: {
                       tab.setText("الحملات");
                } break;
            }
        }).attach();


    }

}