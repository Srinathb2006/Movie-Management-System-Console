package model;

public class Movie {

    private int movieId;
    private String title;
    private String genre;
    private int duration;
    private double rating;

    public Movie(int movieId, String title, String genre, int duration, double rating) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.rating = rating;
    }

    public int getMovieId() { return movieId; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getDuration() { return duration; }
    public double getRating() { return rating; }

    public void setTitle(String title) { this.title = title; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setDuration(int duration) { this.duration = duration; }
    public void setRating(double rating) { this.rating = rating; }

    public String getMovieDetails() {
        return movieId + " | " + title + " | " + genre + " | " + duration + " mins | Rating: " + rating;
    }
}