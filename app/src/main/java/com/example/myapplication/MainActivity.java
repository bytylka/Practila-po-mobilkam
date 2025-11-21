package com.example.myapplication;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.*;

import missing.namespace.R;

public class MainActivity extends AppCompatActivity {

    private EditText titleEditText, durationEditText, countryEditText;
    private Button addButton, showGenresButton, dateButton;
    private Spinner genreSpinner;
    private RecyclerView moviesRecyclerView;
    private TextView statusText, selectedDateText;
    private ProgressBar progressBar;

    private List<Movie> movieList = new ArrayList<>();
    private MovieAdapter movieAdapter;
    private MovieRepository movieRepository;

    private Calendar calendar;
    private SimpleDateFormat dateFormatter;


    private final String[] genres = {
            "Выберите жанр", "Боевик", "Драма", "Комедия", "Фантастика", "Ужасы",
            "Триллер", "Романтика", "Мелодрама", "Детектив", "Приключения",
            "Фэнтези", "Аниме", "Мультфильм", "Документальный", "Исторический",
            "Биография", "Вестерн", "Криминал", "Мюзикл", "Семейный", "Спорт"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        movieRepository = new MovieRepository();
        calendar = Calendar.getInstance();
        dateFormatter = new SimpleDateFormat("dd.MM.yyyy", new Locale("ru"));

        initViews();
        setupRecyclerView();
        setupGenreSpinner();
        loadMovies();
    }

    private void initViews() {
        titleEditText = findViewById(R.id.titleEditText);
        durationEditText = findViewById(R.id.durationEditText);
        countryEditText = findViewById(R.id.countryEditText);
        addButton = findViewById(R.id.addButton);
        showGenresButton = findViewById(R.id.showGenresButton);
        dateButton = findViewById(R.id.dateButton);
        genreSpinner = findViewById(R.id.genreSpinner);
        moviesRecyclerView = findViewById(R.id.moviesRecyclerView);
        statusText = findViewById(R.id.statusText);
        selectedDateText = findViewById(R.id.selectedDateText);
        progressBar = findViewById(R.id.progressBar);

        addButton.setOnClickListener(v -> addMovie());
        showGenresButton.setOnClickListener(v -> showGenres());
        dateButton.setOnClickListener(v -> showDatePicker());

        selectedDateText.setText(dateFormatter.format(calendar.getTime()));
    }

    private void setupGenreSpinner() {
        ArrayAdapter<String> genreAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                genres
        );
        genreAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        genreSpinner.setAdapter(genreAdapter);
    }

    private void setupRecyclerView() {
        movieAdapter = new MovieAdapter(movieList);
        moviesRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        moviesRecyclerView.setAdapter(movieAdapter);
    }

    private void showDatePicker() {
        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    calendar.set(Calendar.YEAR, year);
                    calendar.set(Calendar.MONTH, month);
                    calendar.set(Calendar.DAY_OF_MONTH, dayOfMonth);
                    selectedDateText.setText(dateFormatter.format(calendar.getTime()));
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );
        datePickerDialog.show();
    }

    private void loadMovies() {
        progressBar.setVisibility(View.VISIBLE);
        statusText.setText("Загрузка фильмов...");

        movieRepository.getMovies(new MovieRepository.DataCallback<List<Movie>>() {
            @Override
            public void onSuccess(List<Movie> movies) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    movieList.clear();
                    movieList.addAll(movies);
                    movieAdapter.notifyDataSetChanged();
                    statusText.setText("Загружено фильмов: " + movies.size());
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    statusText.setText("Ошибка: " + message);
                    showTestData();
                });
            }
        });
    }

    private void addMovie() {
        String title = titleEditText.getText().toString().trim();
        String durationStr = durationEditText.getText().toString().trim();
        String country = countryEditText.getText().toString().trim();
        String selectedDate = selectedDateText.getText().toString();
        String selectedGenre = genreSpinner.getSelectedItem().toString();

        if (title.isEmpty()) {
            Toast.makeText(this, "Введите название фильма", Toast.LENGTH_SHORT).show();
            return;
        }

        if (selectedGenre.equals("Выберите жанр")) {
            Toast.makeText(this, "Выберите жанр", Toast.LENGTH_SHORT).show();
            return;
        }

        Integer duration = null;
        if (!durationStr.isEmpty()) {
            try {
                duration = Integer.parseInt(durationStr);
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Некорректная длительность", Toast.LENGTH_SHORT).show();
                return;
            }
        }


        Integer year = calendar.get(Calendar.YEAR);

        progressBar.setVisibility(View.VISIBLE);
        statusText.setText("Добавление фильма...");

        Movie newMovie = new Movie(title, year, selectedDate, selectedGenre, duration, country, null);

        Integer finalDuration = duration;
        movieRepository.addMovie(newMovie, new MovieRepository.DataCallback<Movie>() {
            @Override
            public void onSuccess(Movie movie) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    clearForm();
                    loadMovies();
                    Toast.makeText(MainActivity.this, "Фильм добавлен успешно!", Toast.LENGTH_SHORT).show();
                });
            }

            @Override
            public void onError(String message) {
                runOnUiThread(() -> {
                    progressBar.setVisibility(View.GONE);
                    statusText.setText("Ошибка добавления: " + message);
                    addMovieLocally(title, year, selectedDate, selectedGenre, finalDuration, country);
                });
            }
        });
    }

    private void addMovieLocally(String title, Integer year, String date, String genre, Integer duration, String country) {
        Movie localMovie = new Movie(title, year, date, genre, duration, country, null);
        movieList.add(localMovie);
        movieAdapter.notifyDataSetChanged();
        statusText.setText("Фильм добавлен локально");
        Toast.makeText(this, "Фильм добавлен локально", Toast.LENGTH_SHORT).show();
    }

    private void showGenres() {
        Map<String, Integer> genreCount = new HashMap<>();
        for (Movie movie : movieList) {
            if (movie.getGenre() != null && !movie.getGenre().isEmpty()) {
                genreCount.put(movie.getGenre(), genreCount.getOrDefault(movie.getGenre(), 0) + 1);
            }
        }

        if (genreCount.isEmpty()) {
            Toast.makeText(this, "Жанры не найдены", Toast.LENGTH_SHORT).show();
        } else {
            StringBuilder genresText = new StringBuilder("Жанры:\n");
            for (Map.Entry<String, Integer> entry : genreCount.entrySet()) {
                genresText.append("• ").append(entry.getKey())
                        .append(" (").append(entry.getValue()).append(")\n");
            }

            new android.app.AlertDialog.Builder(this)
                    .setTitle("Список жанров")
                    .setMessage(genresText.toString())
                    .setPositiveButton("OK", null)
                    .show();
        }
    }

    private void clearForm() {
        titleEditText.setText("");
        durationEditText.setText("");
        countryEditText.setText("");
        genreSpinner.setSelection(0);
        calendar = Calendar.getInstance();
        selectedDateText.setText(dateFormatter.format(calendar.getTime()));
    }

    private void showTestData() {
        movieList.add(new Movie("Побег из Шоушенка", 1994, "14.10.1994", "Драма", 142, "США", null));
        movieList.add(new Movie("Крестный отец", 1972, "24.03.1972", "Криминал", 175, "США", null));
        movieList.add(new Movie("Темный рыцарь", 2008, "18.07.2008", "Боевик", 152, "США", null));
        movieList.add(new Movie("Форрест Гамп", 1994, "23.06.1994", "Драма", 142, "США", null));
        movieList.add(new Movie("Начало", 2010, "16.07.2010", "Фантастика", 148, "США", null));
        movieAdapter.notifyDataSetChanged();
        statusText.setText("Используются демо-данные");
    }
}
