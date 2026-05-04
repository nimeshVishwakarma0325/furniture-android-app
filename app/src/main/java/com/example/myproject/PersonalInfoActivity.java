package com.example.myproject;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myproject.utils.ConstantsData;

public class PersonalInfoActivity extends AppCompatActivity {
    ImageView Back;
    TextView username, email, phone;
    String us, em, ph;
    Button save_button;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_personal_info);

        username = findViewById(R.id.user_name);
        email = findViewById(R.id.email);
        username = findViewById(R.id.user_name);
        phone = findViewById(R.id.profile_phone);
        save_button = findViewById(R.id.save_button);
        Back = findViewById(R.id.Back);

        Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        save_button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent back = new Intent(PersonalInfoActivity.this, ProfileActivity.class);
                startActivity(back);
                finish();
            }
        });

        SharedPreferences sharedPreferences = getSharedPreferences(ConstantsData.SP_NAME,MODE_PRIVATE);
        us = sharedPreferences.getString(ConstantsData.SP_USERNAME,"");
        em = sharedPreferences.getString(ConstantsData.SP_EMAIL,"");
        ph = sharedPreferences.getString(ConstantsData.SP_MOBNO,"");

        username.setText(us);
        email.setText(em);
        phone.setText(ph);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}