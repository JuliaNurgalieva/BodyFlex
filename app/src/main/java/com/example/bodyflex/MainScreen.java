package com.example.bodyflex;

import android.content.Intent;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.ViewFlipper;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;


public class MainScreen extends AppCompatActivity {
    ViewFlipper flipper;
    android.view.animation.Animation animFlipInForward;
    android.view.animation.Animation animFlipOutForward;
    android.view.animation.Animation animFlipInBackward;
    android.view.animation.Animation animFlipOutBackward;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main_screen);
        ImageView  DetailsNews1= findViewById(R.id.details_1);
        DetailsNews1.setOnClickListener(v -> {
            Intent intent = new Intent(MainScreen.this, News1.class);
            startActivity(intent);
        });
        ImageView  DetailsNews2= findViewById(R.id.details_2);
        DetailsNews2.setOnClickListener(v -> {
            Intent intent = new Intent(MainScreen.this, News2.class);
            startActivity(intent);
        });
        ImageView  DetailsNews3= findViewById(R.id.details_3);
        DetailsNews3.setOnClickListener(v -> {
            Intent intent = new Intent(MainScreen.this, News3.class);
            startActivity(intent);
        });

        ImageView MainArrowAboutAs= findViewById(R.id.arrow_about_us);
        MainArrowAboutAs.setOnClickListener(v -> {
            Intent intent = new Intent(MainScreen.this, ActivityAboutUs.class);
            startActivity(intent);
        });
        ImageView MainArrowMyAppointment= findViewById(R.id.arrow_my_notes);
        MainArrowMyAppointment.setOnClickListener(v -> {
            Intent intent = new Intent(MainScreen.this, MyNotes.class);
            startActivity(intent);
        });

        ImageView MainArrowPersonal= findViewById(R.id.arrow_personal);
        MainArrowPersonal.setOnClickListener(v -> {
            Intent intent = new Intent(MainScreen.this, PersonalTraining.class);
            startActivity(intent);
        });
        ImageView MainArrowTimetable= findViewById(R.id.arrow_group);
        MainArrowTimetable.setOnClickListener(v -> {
            Intent intent = new Intent(MainScreen.this, Timetable.class);
            startActivity(intent);
        });
        ImageView MainWorkout= findViewById(R.id.image_workout);
        MainWorkout.setOnClickListener(v -> {
            Intent intent = new Intent(MainScreen.this, Training.class);
            startActivity(intent);
        });
        ImageView Timetable= findViewById(R.id.image_timetable);
        Timetable.setOnClickListener(v -> {
            Intent intent = new Intent(MainScreen.this, Timetable.class);
            startActivity(intent);
        });
        ImageView Cabinet= findViewById(R.id.image_cabinet);
        Cabinet.setOnClickListener(v -> {
            Intent intent = new Intent(MainScreen.this, Cabinet.class);
            startActivity(intent);
        });
        ImageView Iam= findViewById(R.id.image_I_am);
        Iam.setOnClickListener(v -> {
            Intent intent = new Intent(MainScreen.this, Iam.class);
            startActivity(intent);
        });



        flipper = findViewById(R.id.main_viewFlipper);

        animFlipInForward = AnimationUtils.loadAnimation(this, R.anim.flipin);
        animFlipOutForward = AnimationUtils.loadAnimation(this, R.anim.flipout);
        animFlipInBackward = AnimationUtils.loadAnimation(this, R.anim.flipin_reverse);
        animFlipOutBackward = AnimationUtils.loadAnimation(this, R.anim.flipout_reverse);

    }
    private void SwipeLeft() {
        flipper.setInAnimation(animFlipInForward);
        flipper.setOutAnimation(animFlipOutForward);
        flipper.showNext();    }

    private void SwipeRight() {
        flipper.setInAnimation(animFlipInBackward);
        flipper.setOutAnimation(animFlipOutBackward);
        flipper.showPrevious();
    }
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        return gestureDetector.onTouchEvent(event);
    }
    GestureDetector.SimpleOnGestureListener simpleOnGestureListener = new GestureDetector.SimpleOnGestureListener() {

        @Override
        public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX,
                               float velocityY) {
            float sensitvity = 50;
            assert e1 != null;
            if ((e1.getX() - e2.getX()) > sensitvity) {
                SwipeLeft();
            } else if ((e2.getX() - e1.getX()) > sensitvity) {
                SwipeRight();
            }
            return true;
        }
    };
    GestureDetector gestureDetector = new GestureDetector(getBaseContext(),
            simpleOnGestureListener);
}



