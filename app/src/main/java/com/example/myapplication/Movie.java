package com.example.myapplication;

import com.google.gson.annotations.SerializedName;

public class Movie {
    @com.example.myapplication.SerializedName("movieid")
    private Integer movieid;

    @SerializedName("title")
    private String title;

    @SerializedName("releaseyear")
    private Integer releaseyear;

    @SerializedName("releasedate")
    private String releasedate; // Добавляем поле даты

    @SerializedName("genre")
    private String genre;

    @SerializedName("duration")
    private Integer duration;

    @SerializedName("country")
    private String country;

    @SerializedName("directorid")
    private Integer directorid;

    public Movie() {}

    public Movie(String title, Integer releaseyear, String releasedate, String genre, Integer duration, String country, Integer directorid) {
        this.title = title;
        this.releaseyear = releaseyear;
        this.releasedate = releasedate;
        this.genre = genre;
        this.duration = duration;
        this.country = country;
        this.directorid = directorid;
    }

    public Integer getMovieid() { return movieid; }
    public void setMovieid(Integer movieid) { this.movieid = movieid; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public Integer getReleaseyear() { return releaseyear; }
    public void setReleaseyear(Integer releaseyear) { this.releaseyear = releaseyear; }

    public String getReleasedate() { return releasedate; }
    public void setReleasedate(String releasedate) { this.releasedate = releasedate; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public Integer getDirectorid() { return directorid; }
    public void setDirectorid(Integer directorid) { this.directorid = directorid; }
}
