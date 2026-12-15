package com.example.finalmobileas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class TicketInfo extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ticket_info);



        Button btnBack = findViewById(R.id.btnBack);
        TextView txtFilmName = findViewById(R.id.txtFilmName);
        TextView txtDuration = findViewById(R.id.txtDuration);
        TextView txtmovieDescription = findViewById(R.id.txtmovieDescription);
        ImageView imgFilmPoster = findViewById(R.id.imgFilmPoster);


        Intent intent = getIntent();


        int position = intent.getIntExtra("Film_Position", 0);

        ArrayList<Film> films = Film.getFilms();


        Film selected = films.get(position);

        txtFilmName.setText(selected.name);
        txtDuration.setText(selected.description);
        txtmovieDescription.setText(selected.movieDescription);
        imgFilmPoster.setImageResource(selected.imageId);


        btnBack.setOnClickListener(v -> {
            finish();
        });



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}