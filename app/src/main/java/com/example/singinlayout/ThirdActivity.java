package com.example.singinlayout;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class ThirdActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Use the correct XML layout for the third activity
        setContentView(R.layout.register_activity);
    }
}
