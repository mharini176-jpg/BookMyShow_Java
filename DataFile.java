import java.io.Serializable;
import java.util.ArrayList;

public class DataFile implements Serializable{
    private ArrayList<Movie> movies = new ArrayList<>();
    private ArrayList<ShowTime> ShowTime = new ArrayList<>();
    private ArrayList<Reservation> Reservation = new ArrayList<>();
    public ArrayList<Movie> getMovies() {
        return movies;
    }
    public ArrayList<ShowTime> getShowTime() {
        return ShowTime;
    }
    public ArrayList<Reservation> getReservation() {
        return Reservation;
    }
}