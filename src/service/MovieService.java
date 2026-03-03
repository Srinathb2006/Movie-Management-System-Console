package service;

import model.Movie;
import data.DataStore;
import java.util.List;

public class MovieService {

    public List<Movie> getAllMovies() {
        return DataStore.movies;
    }

    public void addMovie(Movie movie) {
        DataStore.movies.add(movie);
    }

    public void deleteMovie(int movieId) {
        DataStore.movies.removeIf(movie ->
                movie.getMovieId() == movieId);
    }
}