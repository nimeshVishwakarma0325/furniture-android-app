package com.example.myproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.myproject.api.Data_Api;
import com.example.myproject.fragment.CategoryFragment;
import com.example.myproject.fragment.CuponFragment;
import com.example.myproject.fragment.HomeFragment;
import com.example.myproject.fragment.StoreFragment;
import com.example.myproject.model.BannerModel;
import com.example.myproject.model.CategoryModel;
import com.example.myproject.model.CouponModel;
import com.example.myproject.model.DataOutputModel;
import com.example.myproject.model.ProductModel;
import com.example.myproject.model.StoreModel;

import java.util.ArrayList;

import me.ibrahimsn.lib.OnItemSelectedListener;
import me.ibrahimsn.lib.SmoothBottomBar;

public class Home_Activity extends AppCompatActivity {

    SmoothBottomBar bottomNavigation;
    ImageView profile;

    public ArrayList<BannerModel> banner;
    public ArrayList<CategoryModel> category;
    public ArrayList<CouponModel> coupon;
    public ArrayList<ProductModel> product;
    public ArrayList<StoreModel> store;

    private int currentTabIndex = 0; // track selected tab

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        bottomNavigation = findViewById(R.id.bottomNavigation);
        profile = findViewById(R.id.profile);

        new Data_Api().getData(this); // This calls getData() below

        profile.setOnClickListener(view -> {
            Intent profileIntent = new Intent(Home_Activity.this, ProfileActivity.class);
            startActivity(profileIntent);
        });

        bottomNavigation.setOnItemSelectedListener(new OnItemSelectedListener() {
            @Override
            public boolean onItemSelect(int i) {
                currentTabIndex = i;
                switch (i) {
                    case 0:
                        if (banner != null && category != null && product != null)
                            loadFragment(new HomeFragment(banner, category, product));
                        break;
                    case 1:
                        if (category != null && product != null)
                            loadFragment(new CategoryFragment(category, product));
                        break;
                    case 2:
                        if (coupon != null)
                            loadFragment(new CuponFragment(coupon));
                        break;
                    case 3:
                        startActivity(new Intent(Home_Activity.this, CartActivity.class));
                        break;
                    case 4:
                        if (store != null)
                            loadFragment(new StoreFragment(store));
                        break;
                }
                return true;
            }


        });
    }

    // Load fragment without using back stack
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.frameLayout, fragment)
                .commit();
    }

    // This is called when data from API is loaded
    public void getData(DataOutputModel data) {
        if (data == null) return;

        banner = data.getBanner_data();
        category = data.getCategory_data();
        coupon = data.getCoupon_data();
        product = data.getProduct_data();
        store = data.getStore_data();

        // Load Home fragment by default
        loadFragment(new HomeFragment(banner, category, product));
        bottomNavigation.setItemActiveIndex(0);
    }

    @Override
    public void onBackPressed() {
        if (currentTabIndex != 0) {
            // If not on Home, go to Home
            currentTabIndex = 0;
            bottomNavigation.setItemActiveIndex(0);
            if (banner != null && category != null && product != null) {
                loadFragment(new HomeFragment(banner, category, product));
            }
        } else {
            // If already on Home, exit normally
            super.onBackPressed();
        }
    }
}
