package com.example.finalmobileas;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.io.FileOutputStream;
import java.io.FileInputStream;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;


public class FeedbackActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_feedback);

        EditText etName = findViewById(R.id.etName);
        EditText etReview = findViewById(R.id.etReview);
        Button btnSubmit = findViewById(R.id.btnSubmit);
        LinearLayout reviewsContainer = findViewById(R.id.reviewsContainer);
        Button btnBack = findViewById(R.id.btnBack);
        loadReviews(reviewsContainer);



        btnSubmit.setOnClickListener(view -> {

        String name = etName.getText().toString().trim();
        String review = etReview.getText().toString().trim();

        if(name.isEmpty()|| review.isEmpty()){
            Toast.makeText(this, "Please enter your name and review", Toast.LENGTH_SHORT).show();
            return;
        }
        String fullReview = name + ": " + review.replace("\n", " ");

            try {
                FileOutputStream file = openFileOutput("reviews.txt", MODE_APPEND);

                file.write((fullReview + "\n").getBytes());

                file.close();

            } catch (IOException e) {
                e.printStackTrace();
            }

        TextView reviewText = new TextView(this);

            reviewText.setText(fullReview);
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

        etName.setText("");
        etReview.setText("");

        Toast.makeText(this,"Review submitted!", Toast.LENGTH_SHORT).show();
        });

        btnBack.setOnClickListener(view -> {
            finish();
        });

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }





    //load review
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