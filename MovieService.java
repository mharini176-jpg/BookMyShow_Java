
import java.util.ArrayList;

public class MovieService {

    private DataFile data;
    private int nextMovieId;
    private int nextShowtimeId;
    private int nextReservationId;

    // Constructor
    public MovieService() {
        data = FileHandler.loadData();

        nextMovieId = getNextMovieId();
        nextShowtimeId = getNextShowtimeId();
        nextReservationId = getNextReservationId();
    }

    // Generate next Movie ID
    private int getNextMovieId() {
        int largestId = 0;

        for (Movie movie : data.getMovies()) {
            if (movie.getId() > largestId) {
                largestId = movie.getId();
            }
        }

        return largestId + 1;
    }

    // Generate next Showtime ID
    private int getNextShowtimeId() {
        int largestId = 0;

        for (ShowTime show : data.getShowTime()) {
            if (show.getId() > largestId) {
                largestId = show.getId();
            }
        }

        return largestId + 1;
    }

    // Generate next Reservation ID
    private int getNextReservationId() {
        int largestId = 0;

        for (Reservation reservation : data.getReservation()) {
            if (reservation.getId() > largestId) {
                largestId = reservation.getId();
            }
        }

        return largestId + 1;
    }

    // Find Movie by ID
    private Movie findMovie(int id) {
        for (Movie movie : data.getMovies()) {
            if (movie.getId() == id) {
                return movie;
            }
        }

        return null;
    }

    // Find Showtime by ID
    private ShowTime findShowtime(int id) {
        for (ShowTime show : data.getShowTime()) {
            if (show.getId() == id) {
                return show;
            }
        }

        return null;
    }

    // Save data
    private void save() {
        FileHandler.saveData(data);
    }

    // Display all movies
    public void listMovies() {
        if (data.getMovies().isEmpty()) {
            System.out.println("No movies found.");
            return;
        }

        for (Movie movie : data.getMovies()) {
            System.out.println(movie);
        }
    }

    // Add Movie
    public void addMovie(String title, String genre, int duration) {

        data.getMovies().add(
            new Movie(nextMovieId++, title, genre, duration)
        );

        save();

        System.out.println("Movie added.");
    }

    // Update Movie
    public void updateMovie(int id, String title,
                            String genre, int duration) {

        Movie movie = findMovie(id);

        if (movie == null) {
            System.out.println("Movie not found.");
            return;
        }

        movie.setTitle(title);
        movie.setGenre(genre);
        movie.setDuration(duration);

        save();

        System.out.println("Movie updated.");
    }

    // Delete Movie
    public void deleteMovie(int id) {

        Movie movie = findMovie(id);

        if (movie == null) {
            System.out.println("Movie not found.");
            return;
        }

        for (ShowTime show : data.getShowTime()) {
            if (show.getMovieid() == id) {
                System.out.println(
                    "Delete this movie's showtimes first."
                );
                return;
            }
        }

        data.getMovies().remove(movie);

        save();

        System.out.println("Movie deleted.");
    }

    // Display all Showtimes
    public void listShowtimes() {

        if (data.getShowTime().isEmpty()) {
            System.out.println("No showtimes found.");
            return;
        }

        for (ShowTime show : data.getShowTime()) {

            Movie movie = findMovie(show.getMovieid());

            String title = movie == null
                    ? "Unknown movie"
                    : movie.getTitle();

            System.out.println(
                show.getId() + " | " + title + " | "
                + show.getDate() + " " + show.getTime()
                + " | Rs." + show.getPrice()
                + " | Seats available: " + show.getAvailableSeats()
            );
        }
    }

    // Add Showtime
    public void addShowtime(int movieId, String date,
                            String time, double price) {

        if (findMovie(movieId) == null) {
            System.out.println("Movie not found.");
            return;
        }

        data.getShowTime().add(
            new ShowTime(
                nextShowtimeId++,
                movieId,
                date,
                time,
                price,
                new ArrayList<String>()
            )
        );

        save();

        System.out.println("Showtime added.");
    }

    // Reserve Seats
    public void reserveSeats(int showtimeId, String customer,
                             ArrayList<String> seats) {

        ShowTime show = findShowtime(showtimeId);

        if (show == null) {
            System.out.println("Showtime not found.");
            return;
        }

        if (seats.isEmpty()) {
            System.out.println("Enter at least one seat.");
            return;
        }

        ArrayList<String> checkedSeats = new ArrayList<>();

        for (String seat : seats) {

            seat = seat.toUpperCase();

            if (!seat.matches("[A-E][1-6]")
                    || checkedSeats.contains(seat)
                    || show.isSeatBooked(seat)) {

                System.out.println(
                    "Seat is invalid or already booked: " + seat
                );

                return;
            }

            checkedSeats.add(seat);
        }

        // Book seats
        for (String seat : checkedSeats) {
            show.bookSeat(seat);
        }

        // Calculate total price
        double total = checkedSeats.size() * show.getPrice();

        // Create Reservation
        data.getReservation().add(
            new Reservation(
                nextReservationId++,
                showtimeId,
                customer,
                checkedSeats,
                total
            )
        );

        save();

        System.out.println("Reservation confirmed.");
    }

    // Display all Reservations
    public void listReservations() {

        if (data.getReservation().isEmpty()) {
            System.out.println("No reservations found.");
            return;
        }

        for (Reservation reservation : data.getReservation()) {
            System.out.println(reservation);
        }
    }

    // Cancel Reservation
    public void cancelReservation(int id) {

        Reservation reservation = null;

        for (Reservation item : data.getReservation()) {

            if (item.getId() == id) {
                reservation = item;
                break;
            }
        }

        if (reservation == null) {
            System.out.println("Reservation not found.");
            return;
        }

        ShowTime show = findShowtime(
            reservation.getShowtimeid()
        );

        // Release booked seats
        if (show != null) {
            show.releaseSeats(reservation.getSeats());
        }

        data.getReservation().remove(reservation);

        save();

        System.out.println("Reservation cancelled.");
    }
}

