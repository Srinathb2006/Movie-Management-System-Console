package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Show {

    private int showId;
    private Movie movie;
    private LocalDate showDate;
    private LocalTime showTime;
    private int availableSeats;
    private double ticketPrice;

    public Show(int showId, Movie movie, LocalDate showDate, LocalTime showTime, int seats, double price) {
        this.showId = showId;
        this.movie = movie;
        this.showDate = showDate;
        this.showTime = showTime;
        this.availableSeats = seats;
        this.ticketPrice = price;
    }

    public int getShowId() { return showId; }
    public Movie getMovie() { return movie; }
    public LocalDate getShowDate() { return showDate; }
    public LocalTime getShowTime() { return showTime; }
    public int getAvailableSeats() { return availableSeats; }
    public double getTicketPrice() { return ticketPrice; }

    public boolean checkAvailability(int seats) {
        return seats > 0 && seats <= availableSeats;
    }

    public void reduceSeats(int seats) {
        availableSeats -= seats;
    }

    public void increaseSeats(int seats) {
        availableSeats += seats;
    }
}