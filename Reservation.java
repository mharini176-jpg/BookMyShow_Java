
import java.util.*;
public class Reservation {
   private int id,showtimeid;
   private String customerName;
   private ArrayList<String> seats;
   private double totalPrice;
   public Reservation(int id, int showtimeid, String customerName, ArrayList<String> seats, double totalPrice) {
    this.id = id;
    this.showtimeid = showtimeid;
    this.customerName = customerName;
    this.seats = seats;
    this.totalPrice = totalPrice;
   }
   public int getId() {
    return id;
   }
   public int getShowtimeid() {
    return showtimeid;
   }
   public String getCustomerName() {
    return customerName;
   }
   public ArrayList<String> getSeats() {
    return seats;
   }
   public double getTotalPrice() {
    return totalPrice;
   }
   @Override
   public String toString() {
    return "Reservation [id=" + id + ", showtimeid=" + showtimeid + ", customerName=" + customerName + ", seats="
            + seats + ", totalPrice=" + totalPrice + "]";


   }
    
}