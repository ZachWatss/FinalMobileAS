
package com.example.finalmobileas;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class FilmAdapter extends ArrayAdapter<Film> {

    public FilmAdapter(Context context, ArrayList<Film> films) {
        super(context, 0, films);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView,
                        @NonNull ViewGroup parent) {

        View row = convertView;

        if (row == null) {
            row = LayoutInflater.from(getContext())
                    .inflate(R.layout.item_film, parent, false);
        }

        Film film = getItem(position);

        ImageView image = row.findViewById(R.id.imgMovie);
        TextView name = row.findViewById(R.id.tvMovieName);
        TextView info = row.findViewById(R.id.tvMovieInfo);

        if (film != null) {
            image.setImageResource(film.imageId);
            name.setText(film.name);
            info.setText(film.description);
        }
        Button btnInfo = row.findViewById(R.id.btnInfo);

        btnInfo.setOnClickListener(v -> {

            Intent intent = new Intent(getContext(), TicketInfo.class);

            intent.putExtra("Film_Position", position);

            getContext().startActivity(intent);

        });
        Button btnTickets = row.findViewById(R.id.btnTickets);
        btnTickets.setOnClickListener(v -> {

            Intent intent = new Intent(getContext(), TicketCalculatorActivity.class);

            intent.putExtra("Film_Position", position);

            getContext().startActivity(intent);

        });

        return row;
    }
}
