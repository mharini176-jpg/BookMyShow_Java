import java.util.*;

public class ShowTime {

    public static final int TOTAL_SEATS = 30;
    private int id,movieid;
    private String date, time;
    private double price;
    private ArrayList<String> bookSeats;
    public ShowTime(int id, int movieid, String date, String time, double price, ArrayList<String> bookSeats) {
        this.id = id;
        this.movieid = movieid;
        this.date = date;
        this.time = time;
        this.price = price;
        this.bookSeats = bookSeats;
    }
    public int getId() {
        return id;
    }
    public int getMovieid() {
        return movieid;
    }
    public String getDate() {
        return date;
    }
    public String getTime() {
        return time;
    }
    public double getPrice() {
        return price;
    }
    public ArrayList<String> getBookSeats() {
        return bookSeats;
    }
    public boolean isSeatBooked(String seats){
        return bookSeats.contains(seats);
    }
    public void bookSeat(String seats){
        bookSeats.add(seats);
    }
    public void releaseSeats(ArrayList<String> seats){
        bookSeats.removeAll(seats);
    }
    public int getAvailableSeats(){

    return TOTAL_SEATS-bookSeats.size();
    }

}