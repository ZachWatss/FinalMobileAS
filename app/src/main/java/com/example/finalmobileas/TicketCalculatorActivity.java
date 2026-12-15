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
import android.widget.EditText;
import java.util.Locale;

import java.util.ArrayList;

public class TicketCalculatorActivity extends AppCompatActivity {
    // Ticket quantities
    int adultQuantity = 0;
    int childQuantity = 0;

    // Ticket prices
    double adultPrice = 14.00;
    double childPrice = 6.00;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_ticket_calculator);

        Button btnBack = findViewById(R.id.btnBack);
        TextView txtFilmName = findViewById(R.id.txtFilmName);
        TextView txtDuration = findViewById(R.id.txtDuration);
        ImageView imgFilmPoster = findViewById(R.id.imgFilmPoster);

        TextView AdultQuantity = findViewById(R.id.tvAdultQuantity);
        TextView ChildQuantity = findViewById(R.id.tvChildQuantity);

        Button btnAdultPlus = findViewById(R.id.btnAdultPlus);
        Button btnAdultMinus = findViewById(R.id.btnAdultMinus);

        Button btnChildPlus = findViewById(R.id.btnChildPlus);
        Button btnChildMinus = findViewById(R.id.btnChildMinus);


        EditText edtDiscountCode = findViewById(R.id.edtDiscountCode);
        TextView Total = findViewById(R.id.tvTotal);
        TextView DiscountMessage = findViewById(R.id.tvDiscountMessage);

        Button btnCalculate = findViewById(R.id.btnGetTickets);

        // Get the Intent
        Intent intent = getIntent();

        // Get the selected film position
        int position = intent.getIntExtra("Film_Position", 0);

        ArrayList<Film> films = Film.getFilms();

        // Get the film using the position
        Film selected = films.get(position);

        txtFilmName.setText(selected.name);
        txtDuration.setText(selected.description);
        imgFilmPoster.setImageResource(selected.imageId);
        // Adult buttons
        btnAdultPlus.setOnClickListener(v -> {

            adultQuantity++;

            AdultQuantity.setText(String.valueOf(adultQuantity));

        });


        btnAdultMinus.setOnClickListener(v -> {

            if (adultQuantity > 0) {
                adultQuantity--;
            }

            AdultQuantity.setText(String.valueOf(adultQuantity));

        });

        // Child buttons
        btnChildPlus.setOnClickListener(v -> {

            childQuantity++;

            ChildQuantity.setText(String.valueOf(childQuantity));

        });


        btnChildMinus.setOnClickListener(v -> {

            if (childQuantity > 0) {
                childQuantity--;
            }

            ChildQuantity.setText(String.valueOf(childQuantity));

        });



        // Calculate button
        btnCalculate.setOnClickListener(v -> {

            double adultTotal = adultQuantity * adultPrice;
            double childTotal = childQuantity * childPrice;

            double total = adultTotal + childTotal;

            String discountCode = edtDiscountCode.getText().toString();

            DiscountMessage.setText("");

            // Student discount
            if (discountCode.equalsIgnoreCase("STUDENT10")) {

                double discount = adultTotal * 0.10;

                total = total - discount;

                DiscountMessage.setText("10% discount applied to adult tickets!");

            }

            //General discount
            else if (discountCode.equalsIgnoreCase("MOVIE20")) {

                double discount = total * 0.20;

                total = total - discount;

                DiscountMessage.setText("20% discount applied!");

            }

            //Invalid discount
            else if (!discountCode.isEmpty()) {

                DiscountMessage.setText("Invalid discount code!");

            }


            Total.setText("Total: £" + total);

        });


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