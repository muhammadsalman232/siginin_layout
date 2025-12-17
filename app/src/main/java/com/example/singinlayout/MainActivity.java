package com.example.singinlayout;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    Button signInBtn,btn_login;
    TextView create_an_account,top_area_text,tv_register,tv_new_account,tv_social_account,tv_continue_account,tv_name;
    EditText et_username;
    ImageView facebook_img,img_instagram,img_twitter;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // your first XML

        signInBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, SecondActivity.class);
                startActivity(intent);
                setIds();

            }

            void setIds() {
                top_area_text = findViewById(R.id.top_area_text);
                signInBtn = findViewById(R.id.sign_in_btn);
                top_area_text = findViewById(R.id.top_area_text);
                create_an_account = findViewById(R.id.create_an_account);
                btn_login = findViewById(R.id.btn_login);
                tv_register = findViewById(R.id.tv_register);
                tv_new_account = findViewById(R.id.tv_new_account);
                tv_name = findViewById(R.id.tv_name);
                et_username = findViewById(R.id.et_username);
                tv_continue_account = findViewById(R.id.tv_continue_account);
                tv_social_account = findViewById(R.id.tv_social_account);
                facebook_img = findViewById(R.id.facebook_img);
                img_instagram = findViewById(R.id.img_instagram);
                img_twitter = findViewById(R.id.img_twitter);


            }
        });
    }
    }
