package com.example.bodyflex;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


public class News1 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_news1);

        ImageView ArrowNews1= findViewById(R.id.arrow_back_news1);
        ArrowNews1.setOnClickListener(v -> {
            Intent intent = new Intent(News1.this, MainScreen.class);
            startActivity(intent);
        });

    }
}