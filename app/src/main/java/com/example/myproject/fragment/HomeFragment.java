package com.example.myproject.fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AutoCompleteTextView;
import android.widget.TextView;
import android.widget.Toast;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.myproject.R;
import com.example.myproject.adapter.CategoryAdapter;
import com.example.myproject.adapter.ProductAdapter;
import com.example.myproject.adapter.SearchAdapter;
import com.example.myproject.api.Data_Api;
import com.example.myproject.model.BannerModel;
import com.example.myproject.model.CategoryModel;
import com.example.myproject.model.CouponModel;
import com.example.myproject.model.ProductModel;
import com.example.myproject.utils.ConstantsData;

import java.util.ArrayList;

public class HomeFragment extends Fragment {

    View view;
    SwipeRefreshLayout refreshLayout;
    ImageSlider image_slider;
    AutoCompleteTextView search;
    RecyclerView rcylCat,rcylCat2;
    TextView catseemore;
    public ArrayList<BannerModel> banner;
    public ArrayList<CategoryModel> category;
    public ArrayList<ProductModel> product;

    public HomeFragment(ArrayList<BannerModel> banner_data, ArrayList<CategoryModel> category_data, ArrayList<ProductModel> product_data) {
        this.banner = banner_data;
        this.category = category_data;
        this.product = product_data;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_home, container, false);
        return view;
    }


    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        refreshLayout = view.findViewById(R.id.main);
        image_slider = view.findViewById(R.id.image_slider);
        rcylCat = view.findViewById(R.id.rcylCat);
        rcylCat.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL,false));
        rcylCat2 = view.findViewById(R.id.rcylCat2);
        rcylCat2.setLayoutManager(new GridLayoutManager(getContext(), 2)); // 2 columns
        search=view.findViewById(R.id.search);
//        catseemore = view.findViewById(R.id.catseemore);
//        catseemore.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                Fragment categoryFragment = new CategoryFragment(category, product);
//                FragmentTransaction transaction = getParentFragmentManager().beginTransaction();
//                transaction.replace(R.id.catseemore, categoryFragment); // Replace with your actual container ID
//                transaction.addToBackStack(null);
//                transaction.commit();
//
//            }
//        });
//        rcylCat2.setLayoutManager(new LinearLayoutManager(getContext(),LinearLayoutManager.HORIZONTAL,false));

        SearchAdapter searchAdapter=new SearchAdapter(getContext(),product);
        search.setThreshold(1);
        search.setAdapter(searchAdapter);

        setBanner();
        refreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                new Data_Api().getData(getContext());
                refreshLayout.setRefreshing(false);
            }
        });


    }

    public void setBanner() {
        ArrayList<SlideModel> imgList = new ArrayList<>();

        for (int i = 0;i< banner.size();i++) {
            imgList.add(
                    new SlideModel(
                            ConstantsData.SERVER_ADDRESS_IMG + banner.get(i).getImg(),
                            "",
                            ScaleTypes.FIT
                    )
            );
//            Toast.makeText(getContext(),ConstantsData.SERVER_ADDRESS_IMG + banner.get(i).getImg() , Toast.LENGTH_SHORT).show();
        }

        image_slider.setImageList(imgList);

        CategoryAdapter adapter=new CategoryAdapter(category,product);
        rcylCat.setAdapter(adapter);

        ProductAdapter adapter1=new ProductAdapter(product);
        rcylCat2.setAdapter(adapter1);
    }
}