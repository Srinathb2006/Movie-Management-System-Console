package service;

import model.Booking;
import data.DataStore;

import java.util.ArrayList;
import java.util.List;

public class BookingService {

    public void addBooking(Booking booking) {
        DataStore.bookings.add(booking);
    }

    public List<Booking> getAllBookings() {
        return DataStore.bookings;
    }

    public List<Booking> getCustomerBookings(int customerId) {

        List<Booking> result = new ArrayList<>();

        for (Booking booking : DataStore.bookings) {
            if (booking.getCustomer().getUserId() == customerId) {
                result.add(booking);
            }
        }

        return result;
    }
}