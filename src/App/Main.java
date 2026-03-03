package App;

import model.*;
import service.*;
import data.DataStore;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static UserService userService = new UserService();
    static MovieService movieService = new MovieService();
    static ShowService showService = new ShowService();
    static BookingService bookingService = new BookingService();

    public static void main(String[] args) {

        initializeData();

        while (true) {
            System.out.println("\n1. Login");
            System.out.println("2. Exit");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) login();
            else break;
        }
    }

    static void login() {

        System.out.print("Email: ");
        String email = sc.nextLine();
        System.out.print("Password: ");
        String pass = sc.nextLine();

        User user = userService.login(email, pass);

        if (user == null) {
            System.out.println("Invalid credentials");
            return;
        }

        switch (user.getRole()) {
            case "ADMIN":
                adminMenu((Admin) user);
                break;
            case "STAFF":
                staffMenu((Staff) user);
                break;
            case "CUSTOMER":
                customerMenu((Customer) user);
                break;
        }
    }

    static void adminMenu(Admin admin) {

        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("1. View Movies");
            System.out.println("2. Add Movie");
            System.out.println("3. Delete Movie");
            System.out.println("4. View Bookings");
            System.out.println("5. Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                movieService.getAllMovies()
                        .forEach(m -> System.out.println(m.getMovieDetails()));
            }

            else if (ch == 2) {
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Title: ");
                String title = sc.nextLine();

                System.out.print("Genre: ");
                String genre = sc.nextLine();

                System.out.print("Duration: ");
                int duration = sc.nextInt();

                System.out.print("Rating: ");
                double rating = sc.nextDouble();

                Movie movie = new Movie(id, title, genre, duration, rating);
                movieService.addMovie(movie);
                System.out.println("Movie Added.");
            }

            else if (ch == 3) {
                System.out.print("Enter Movie ID: ");
                int id = sc.nextInt();
                movieService.deleteMovie(id);
                System.out.println("Deleted.");
            }

            else if (ch == 4) {
                bookingService.getAllBookings()
                        .forEach(b -> System.out.println(b.viewBookingDetails()));
            }

            else break;
        }
    }

    static void staffMenu(Staff staff) {

        while (true) {
            System.out.println("\n--- STAFF MENU ---");
            System.out.println("1. Schedule Show");
            System.out.println("2. Delete Show");
            System.out.println("3. Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) {
                System.out.print("Show ID: ");
                int showId = sc.nextInt();

                System.out.print("Movie ID: ");
                int movieId = sc.nextInt();

                System.out.print("Seats: ");
                int seats = sc.nextInt();

                System.out.print("Ticket Price: ");
                double price = sc.nextDouble();

                for (Movie m : DataStore.movies) {
                    if (m.getMovieId() == movieId) {
                        Show show = new Show(
                                showId,
                                m,
                                LocalDate.now(),
                                LocalTime.of(18, 0),
                                seats,
                                price
                        );
                        showService.addShow(show);
                        System.out.println("Show Scheduled.");
                    }
                }
            }

            else if (ch == 2) {
                System.out.print("Show ID: ");
                int id = sc.nextInt();
                showService.deleteShow(id);
                System.out.println("Show Deleted.");
            }

            else break;
        }
    }

    static void customerMenu(Customer customer) {

        while (true) {
            System.out.println("\n--- CUSTOMER MENU ---");
            System.out.println("1. View Profile");
            System.out.println("2. Browse Movies");
            System.out.println("3. Browse Shows");
            System.out.println("4. Book Ticket");
            System.out.println("5. View My Bookings");
            System.out.println("6. Add Balance");
            System.out.println("7. Logout");

            int ch = sc.nextInt();
            sc.nextLine();

            if (ch == 1) customer.viewProfile();

            else if (ch == 2)
                movieService.getAllMovies()
                        .forEach(m -> System.out.println(m.getMovieDetails()));

            else if (ch == 3)
                showService.getAllShows()
                        .forEach(s ->
                                System.out.println("ShowID: " + s.getShowId()
                                        + " | Movie: " + s.getMovie().getTitle()
                                        + " | Seats: " + s.getAvailableSeats()
                                        + " | Price: " + s.getTicketPrice()));

            else if (ch == 4) {

                System.out.print("Show ID: ");
                int showId = sc.nextInt();
                System.out.print("Seats: ");
                int seats = sc.nextInt();

                for (Show show : DataStore.shows) {
                    if (show.getShowId() == showId &&
                            show.checkAvailability(seats)) {

                        double amount = seats * show.getTicketPrice();

                        if (customer.getWalletBalance() >= amount) {

                            customer.deductBalance(amount);
                            show.reduceSeats(seats);

                            Booking booking = new Booking(
                                    DataStore.bookings.size() + 1,
                                    customer,
                                    show,
                                    seats
                            );

                            bookingService.addBooking(booking);

                            System.out.println("Booking Successful");
                        }
                        else {
                            System.out.println("Insufficient Balance");
                        }
                    }
                }
            }

            else if (ch == 5) {
                bookingService.getCustomerBookings(customer.getUserId())
                        .forEach(b ->
                                System.out.println(b.viewBookingDetails()));
            }

            else if (ch == 6) {
                System.out.print("Enter amount: ");
                double amt = sc.nextDouble();
                customer.addBalance(amt);
                System.out.println("Balance Updated.");
            }

            else break;
        }
    }

    static void initializeData() {

        Admin admin =
                new Admin(1, "Admin", "admin@gmail.com", "1234", "ADMIN");

        Staff staff =
                new Staff(2, "Staff", "staff@gmail.com", "1234", "STAFF");

        Customer customer =
                new Customer(3, "Customer", "customer@gmail.com", "1234", "CUSTOMER", 1000);

        DataStore.users.add(admin);
        DataStore.users.add(staff);
        DataStore.users.add(customer);

        Movie movie =
                new Movie(1, "Inception", "Sci-Fi", 148, 8.8);

        DataStore.movies.add(movie);

        Show show =
                new Show(1, movie, LocalDate.now(),
                        LocalTime.of(18, 30), 100, 150);

        DataStore.shows.add(show);
    }
}