package com.example.delacerna_majoractivity1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.badge.BadgeDrawable;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabLayout tabLayout = findViewById(R.id.tab_layout);

        tabLayout.addTab(tabLayout.newTab().setIcon(R.drawable.home_button));
        tabLayout.addTab(tabLayout.newTab().setIcon(R.drawable.video_button));
        tabLayout.addTab(tabLayout.newTab().setIcon(R.drawable.market_button));
        tabLayout.addTab(tabLayout.newTab().setIcon(R.drawable.gaming_button));
        tabLayout.addTab(tabLayout.newTab().setIcon(R.drawable.notification_button));
        tabLayout.addTab(tabLayout.newTab().setIcon(R.drawable.menu_bar));

        // notification badge
        TabLayout.Tab notificationTab = tabLayout.getTabAt(4);
        if (notificationTab != null) {
            BadgeDrawable badge = notificationTab.getOrCreateBadge();
            badge.setNumber(3);
        }

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                Fragment fragment = null;
                switch (tab.getPosition()) {
                    case 0:
                        fragment = new HomeFragment();
                        break;
                    case 1:
                        fragment = new VideosFragment();
                        break;
                    case 2:
                        fragment = new MarketplaceFragment();
                        break;
                    case 3:
                        fragment = new GamingFragment();
                        break;
                    case 4:
                        fragment = new NotificationFragment();

                        if (notificationTab != null) {
                            notificationTab.getOrCreateBadge().setVisible(false);
                        }
                        break;
                    case 5:
                        fragment = new MenuFragment();
                        break;
                }
                if (fragment != null) {
                    replaceFragment(fragment);
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) { }

            @Override
            public void onTabReselected(TabLayout.Tab tab) { }
        });


        if (savedInstanceState == null) {
            replaceFragment(new HomeFragment());
        }
    }

    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.frame_layout, fragment);
        fragmentTransaction.commit();
    }
}