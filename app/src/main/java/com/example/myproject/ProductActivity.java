package com.example.myproject;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.myproject.adapter.ProductAdapter;
import com.example.myproject.fragment.CategoryFragment;
import com.example.myproject.model.ProductModel;
import com.example.myproject.utils.ConstantsData;

import java.util.ArrayList;

public class ProductActivity extends AppCompatActivity {


    RecyclerView rcylProduct;
    ImageView Back;
    TextView title;
    String ct;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_product);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        rcylProduct=findViewById(R.id.rcylProduct);
        Back=findViewById(R.id.Back);
        title = findViewById(R.id.title);

        Intent getIn = getIntent();
        ct = getIn.getStringExtra("catName");
        title.setText(ct);




        Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        ArrayList<ProductModel> productModels= (ArrayList<ProductModel>) getIntent().getSerializableExtra("product");
        ProductAdapter productAdapter=new ProductAdapter(productModels);
        rcylProduct.setLayoutManager(new GridLayoutManager(this,2));
        rcylProduct.setAdapter(productAdapter);


    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();

    }
}