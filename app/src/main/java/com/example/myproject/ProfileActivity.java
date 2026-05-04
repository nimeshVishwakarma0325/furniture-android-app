package com.example.myproject;

import static android.app.PendingIntent.getActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.myproject.fragment.HomeFragment;
import com.example.myproject.utils.ConstantsData;
import com.example.myproject.utils.Login_Signup;
import com.github.dhaval2404.imagepicker.ImagePicker;

import java.io.File;

import de.hdodenhof.circleimageview.CircleImageView;

public class ProfileActivity extends AppCompatActivity {
    String username;
    CircleImageView profileImge;
    ImageView camera;
    Button btnlogout;
    View view;
    TextView Profile_name ;
    File file;
    CardView cv_personal,cv_aboutus,cv_help,cv_myorder;


    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(this, Home_Activity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP); // Optional: Clear activities on top
        startActivity(intent);
        finish(); // Finish ProfileActivity

    }



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_profile);

        cv_personal = findViewById(R.id.cv_personal);
        cv_personal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(ProfileActivity.this, PersonalInfoActivity.class);
                startActivity(intent);
            }
        });

        cv_aboutus = findViewById(R.id.cv_aboutus);
        cv_aboutus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(ProfileActivity.this, AboutUsActivity.class);
                startActivity(intent);

            }
        });

        cv_help = findViewById(R.id.cv_help);
        cv_help.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(ProfileActivity.this, HelpSupportActivity.class);
                startActivity(intent);
            }
        });

        cv_myorder = findViewById(R.id.cv_myorder);
        cv_myorder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(ProfileActivity.this, OrderHistoryActivity.class);
                startActivity(intent);
            }
        });

        Profile_name = findViewById(R.id.Profile_name);
        SharedPreferences sharedPreferences = getSharedPreferences(ConstantsData.SP_NAME,MODE_PRIVATE);
        username = sharedPreferences.getString(ConstantsData.SP_USERNAME,"");
        Profile_name.setText(username);

        camera = findViewById(R.id.camera);
        camera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ImagePicker.with(ProfileActivity.this)
                        .crop()
                        .compress(1024)
                        .maxResultSize(1080,1080)
                        .start();
            }
        });

        profileImge = findViewById(R.id.image1);
        SharedPreferences sp = ProfileActivity.this.getSharedPreferences(ConstantsData.SP_NAME, MODE_PRIVATE);
        String profile_pic=sp.getString(ConstantsData.PROFILE_PIC,"");
        loadImageFromPath(profile_pic);

        btnlogout = findViewById(R.id.btnlogout);
        btnlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent logout = new Intent(ProfileActivity.this, Login_Signup.class);
                SharedPreferences sharedPreferences = getSharedPreferences(ConstantsData.SP_NAME,MODE_PRIVATE);
                SharedPreferences.Editor ed = sharedPreferences.edit();
                ed.clear();
                ed.apply();
                startActivity(logout);
            }
        });




        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            Uri uri = data.getData();
            profileImge.setImageURI(uri);

            SharedPreferences sharedPreferences = ProfileActivity.this.getSharedPreferences(ConstantsData.SP_NAME,MODE_PRIVATE);
            SharedPreferences.Editor ed = sharedPreferences.edit();
            ed.putString(ConstantsData.PROFILE_PIC,uri.getPath());
            ed.commit();

        }
    }



    private void loadImageFromPath(String filePath) {
        file = new File(filePath);

        if (file.exists()) {
            // Decode the image file into a Bitmap
            Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());

            // Set the Bitmap to the ImageView
            profileImge.setImageBitmap(bitmap);

        } else {
            // Handle the case where the file does not exist
            profileImge.setImageResource(R.mipmap.profile); // Set a default image or handle error
        }
    }

}