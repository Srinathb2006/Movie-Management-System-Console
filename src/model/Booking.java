package model;

import java.time.LocalDate;

public class Booking {

    private int bookingId;
    private Customer customer;
    private Show show;
    private int seats;
    private double totalAmount;
    private LocalDate bookingDate;
    private String status;

    public Booking(int bookingId, Customer customer, Show show, int seats) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.show = show;
        this.seats = seats;
        this.totalAmount = seats * show.getTicketPrice();
        this.bookingDate = LocalDate.now();
        this.status = "CONFIRMED";
    }

    public int getBookingId() { return bookingId; }
    public Customer getCustomer() { return customer; }
    public Show getShow() { return show; }
    public LocalDate getBookingDate() { return bookingDate; }
    public String getStatus() { return status; }

    public String viewBookingDetails() {
        return bookingId + " | " + show.getMovie().getTitle() +
               " | Seats: " + seats +
               " | Total: " + totalAmount +
               " | Status: " + status;
    }
}