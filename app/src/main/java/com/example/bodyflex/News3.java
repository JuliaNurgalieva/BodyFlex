package com.example.bodyflex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class News3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_news3);

        ImageView ArrowNews3= findViewById(R.id.arrow_back_news3);
        ArrowNews3.setOnClickListener(v -> {
            Intent intent = new Intent(News3.this, MainScreen.class);
            startActivity(intent);
        });
    }
}