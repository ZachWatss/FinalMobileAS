
package com.example.finalmobileas;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;



import java.util.ArrayList;

public class FilmsActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_films);

        Button btnHome = findViewById(R.id.btnHome);
        Button btnOffers = findViewById(R.id.btnOffers);
        Button btnInfo = findViewById(R.id.btnInfo);



        ListView listFilms = findViewById(R.id.listFilms);

        ArrayList<Film> films = Film.getFilms();

        FilmAdapter adapter = new FilmAdapter(this, films);
        listFilms.setAdapter(adapter);



        btnHome.setOnClickListener(v -> {

            Intent intent = new Intent(FilmsActivity.this, MainActivity.class);

            startActivity(intent);

        });
        btnInfo.setOnClickListener(v -> {

            Intent intent = new Intent(FilmsActivity.this, InfoActivity.class);

            startActivity(intent);

        });

        btnOffers.setOnClickListener(v -> {

            Intent intent = new Intent(FilmsActivity.this, SpecialOffersActivity.class);

            startActivity(intent);

        });



        ViewCompat.setOnApplyWindowInsetsListener(
                findViewById(R.id.main), (v, insets) -> {

                    Insets systemBars = insets.getInsets(
                            WindowInsetsCompat.Type.systemBars());

                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);

                    return insets;
                });
    }
}
