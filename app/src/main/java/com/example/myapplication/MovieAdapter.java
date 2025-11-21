package com.example.myapplication;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

import missing.namespace.R;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {

    private List<Movie> movieList;

    public MovieAdapter(List<Movie> movieList) {
        this.movieList = movieList;
    }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie movie = movieList.get(position);

        holder.titleTextView.setText(movie.getTitle() != null ? movie.getTitle() : "Без названия");

        String date = movie.getReleasedate() != null ? movie.getReleasedate() : "Неизвестно";
        holder.dateTextView.setText("Дата выхода: " + date);

        String genre = movie.getGenre() != null ? movie.getGenre() : "Неизвестно";
        holder.genreTextView.setText("Жанр: " + genre);

        String duration = movie.getDuration() != null ? movie.getDuration() + " мин" : "Неизвестно";
        holder.durationTextView.setText("Длительность: " + duration);

        String country = movie.getCountry() != null ? movie.getCountry() : "Неизвестно";
        holder.countryTextView.setText("Страна: " + country);
    }

    @Override
    public int getItemCount() {
        return movieList.size();
    }

    public void updateData(List<Movie> newMovies) {
        movieList.clear();
        movieList.addAll(newMovies);
        notifyDataSetChanged();
    }

    static class MovieViewHolder extends RecyclerView.ViewHolder {
        TextView titleTextView, dateTextView, genreTextView, durationTextView, countryTextView;

        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            titleTextView = itemView.findViewById(R.id.titleTextView);
            dateTextView = itemView.findViewById(R.id.dateTextView);
            genreTextView = itemView.findViewById(R.id.genreTextView);
            durationTextView = itemView.findViewById(R.id.durationTextView);
            countryTextView = itemView.findViewById(R.id.countryTextView);
        }
    }
}
