package com.example.finalmobileas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.FileInputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class InfoActivity extends AppCompatActivity {

    private LinearLayout reviewsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_info);


        Button btnFeedback = findViewById(R.id.btnFeedback);
        Button btnHome = findViewById(R.id.btnHome);
        Button btnFilms = findViewById(R.id.btnFilms);
        Button btnOffers = findViewById(R.id.btnOffers);
        reviewsContainer = findViewById(R.id.ReviewsContainer);



        btnOffers.setOnClickListener(v -> {

            Intent intent = new Intent(InfoActivity.this, SpecialOffersActivity.class);

            startActivity(intent);

        });

        btnFeedback.setOnClickListener(v -> {

            Intent intent = new Intent(InfoActivity.this, FeedbackActivity.class);

            startActivity(intent);

        });

        btnFilms.setOnClickListener(v -> {
            Intent intent = new Intent(InfoActivity.this, FilmsActivity.class);
            startActivity(intent);
        });

        btnHome.setOnClickListener(v -> {
            Intent intent = new Intent(InfoActivity.this, MainActivity.class);
            startActivity(intent);
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (reviewsContainer != null) {
            reviewsContainer.removeAllViews();
            loadReviews(reviewsContainer);
        }
    }
    private void loadReviews(LinearLayout reviewsContainer) {

        try {
            FileInputStream file = openFileInput("reviews.txt");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(file));

            String review;

            while ((review = reader.readLine()) != null) {

                TextView reviewText = new TextView(this);

                reviewText.setText(review);
                reviewText.setTextColor(0xFFFFFFFF);
                reviewText.setTextSize(16);
                reviewText.setPadding(16, 16, 16, 16);
                reviewText.setBackgroundResource(R.drawable.offer_card);

                LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);

                params.setMargins(0, 0, 0, 30);
                reviewText.setLayoutParams(params);

                reviewsContainer.addView(reviewText);
            }

            reader.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}