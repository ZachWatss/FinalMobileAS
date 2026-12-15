package com.example.finalmobileas;

import android.os.Bundle;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import androidx.appcompat.app.ActionBarDrawerToggle;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        DrawerLayout drawerLayout = findViewById(R.id.drawerLayout);
        Toolbar toolbar = findViewById(R.id.toolbar);
        NavigationView navigationView = findViewById(R.id.navigationView);


        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.drawer_open, R.string.drawer_close);

        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();


        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_home) {

                drawerLayout.closeDrawer(GravityCompat.START);

            } else if (id == R.id.nav_Films) {

                startActivity(new Intent(MainActivity.this, FilmsActivity.class));

            } else if (id == R.id.nav_offers) {

                startActivity(new Intent(MainActivity.this, SpecialOffersActivity.class));

            } else if (id == R.id.nav_Info) {

                startActivity(new Intent(MainActivity.this, InfoActivity.class));

            } else if (id == R.id.nav_Reviews) {

                startActivity(new Intent(MainActivity.this, FeedbackActivity.class));

            } else if (id == R.id.nav_Help) {

                startActivity(new Intent(MainActivity.this, HelpActivity.class));

            }

            drawerLayout.closeDrawer(GravityCompat.START);

            return true;
        });

        Button btnHome = findViewById(R.id.btnHome);
        Button btnFilms = findViewById(R.id.btnFilms);
        Button btnOffers = findViewById(R.id.btnOffers);
        Button btnInfo = findViewById(R.id.btnInfo);
        View featuredBanner = findViewById(R.id.featuredBanner);
        View offerBox = findViewById(R.id.offerBox);
        View nowShowingSeeAll = findViewById(R.id.tvShowingSeeAll);
        View offersSeeAll = findViewById(R.id.tvOffersSeeAll);
        View comingSoonSeeAll = findViewById(R.id.tvComingSoonSeeAll);
        View poster1 = findViewById(R.id.poster1);
        View poster2 = findViewById(R.id.poster2);
        View poster3 = findViewById(R.id.poster3);
        View comingPoster1 = findViewById(R.id.comingPoster1);
        View comingPoster2 = findViewById(R.id.comingPoster2);
        View comingPoster3 = findViewById(R.id.comingPoster3);

        btnOffers.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, SpecialOffersActivity.class);

            startActivity(intent);

        });

        offerBox.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, SpecialOffersActivity.class);

            startActivity(intent);

        });

        offersSeeAll.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, SpecialOffersActivity.class);

            startActivity(intent);

        });

        btnFilms.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FilmsActivity.class);
            startActivity(intent);
        });

        nowShowingSeeAll.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FilmsActivity.class);
            startActivity(intent);
        });

        comingSoonSeeAll.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, FilmsActivity.class);
            startActivity(intent);
        });

        btnInfo.setOnClickListener(v -> {

                    Intent intent = new Intent(MainActivity.this, InfoActivity.class);

                    startActivity(intent);
                });
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}