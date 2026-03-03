package service;

import model.Show;
import data.DataStore;
import java.util.List;

public class ShowService {

    public List<Show> getAllShows() {
        return DataStore.shows;
    }

    public void addShow(Show show) {
        DataStore.shows.add(show);
    }

    public void deleteShow(int showId) {
        DataStore.shows.removeIf(show ->
                show.getShowId() == showId);
    }
}