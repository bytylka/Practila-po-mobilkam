package com.example.myapplication;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.Headers;
import retrofit2.http.POST;

public interface SupabaseApiService {

    String BASE_URL = "https://dkzqggtbbgcxyekegngf.supabase.co";
    String API_KEY = "sb_publishable_FfjMwmxXV6NhqFGqNi_QeA_m8o5YcQO";

    @Headers({
            "Content-Type: application/json",
            "apikey: " + API_KEY,
            "Authorization: Bearer " + API_KEY
    })
    @GET("Movies")
    Call<List<Movie>> getMovies();

    @Headers({
            "Content-Type: application/json",
            "apikey: " + API_KEY,
            "Authorization: Bearer " + API_KEY,
            "Prefer: return=representation"
    })
    @POST("Movies")
    Call<List<Movie>> createMovie(@Body Movie movie);
}
