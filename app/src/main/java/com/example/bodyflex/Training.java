package com.example.bodyflex;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.MediaController;
import android.widget.VideoView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


public class Training extends AppCompatActivity {
    VideoView videoPlayer1;
    VideoView videoPlayer2;
    VideoView videoPlayer3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_training);

        ImageView ArrowBackTraining = findViewById(R.id.arrowBackTraining);
        ArrowBackTraining.setOnClickListener(v -> {
            Intent intent = new Intent(Training.this, MainScreen.class);
            startActivity(intent);
        });

        ImageView MainScreen = findViewById(R.id.image_main_screen);
        MainScreen.setOnClickListener(v -> {
            Intent intent = new Intent(Training.this, MainScreen.class);
            startActivity(intent);
        });
        videoPlayer1 = findViewById(R.id.videoView1);
        videoPlayer2 = findViewById(R.id.videoView2);
        videoPlayer3 = findViewById(R.id.videoView3);

        Uri myVideoUri1 = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.video1);
        Uri myVideoUri2 = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.video2);
        Uri myVideoUri3 = Uri.parse("android.resource://" + getPackageName() + "/" + R.raw.video3);
        videoPlayer1.setVideoURI(myVideoUri1);
        videoPlayer2.setVideoURI(myVideoUri2);
        videoPlayer3.setVideoURI(myVideoUri3);
        MediaController mediaController1 = new MediaController(this);
        MediaController mediaController2 = new MediaController(this);
        MediaController mediaController3 = new MediaController(this);
        videoPlayer1.setMediaController(mediaController1);
        mediaController1.setMediaPlayer(videoPlayer1);

        videoPlayer2.setMediaController(mediaController2);
        mediaController2.setMediaPlayer(videoPlayer2);

        videoPlayer3.setMediaController(mediaController3);
        mediaController3.setMediaPlayer(videoPlayer3);

    }
    public void play1(View view){
        videoPlayer1.start();
    }
    public void pause1(View view){
        videoPlayer1.pause();
    }
    public void stop1(View view){
        videoPlayer1.stopPlayback();
        videoPlayer1.resume();
    }
    public void play2(View view){
        videoPlayer2.start();
    }
    public void pause2(View view){
        videoPlayer2.pause();
    }
    public void stop2(View view){
        videoPlayer2.stopPlayback();
        videoPlayer2.resume();
    }
    public void play3(View view){
        videoPlayer3.start();
    }
    public void pause3(View view){
        videoPlayer3.pause();
    }
    public void stop3(View view){
        videoPlayer3.stopPlayback();
        videoPlayer3.resume();
    }

}

