package busResv;
import java.util.*;
import java.sql.SQLOutput;

public class Main {
    public static void main(String[] args) throws Exception {


        ArrayList<Booking> bookings = new ArrayList<>();

        BusDao busDao = new BusDao();
        busDao.displayBusInfo();



        int userOption = 1;
        Scanner sc = new Scanner(System.in);


        while(userOption == 1 || userOption == 3){
            System.out.println("Enter 1 to book and 2 to exit and 3 to cancel");
            userOption = sc.nextInt();
            if(userOption == 1){
                Booking booking = new Booking();
                if(booking.isAvailable()){
                    BookingDao bookingDao = new BookingDao();
                    bookingDao.addBooking(booking);
                    System.out.println("Your booking is confirmed");
                    System.out.println("Your Booking No is " + Booking.bookingNo);
                }
                else{
                    System.out.println("Sorry. Bus is full. Try another bus or date");
                }

            }
            if(userOption == 3){
                System.out.println("Enter the Booking Id");
                int id = sc.nextInt();
                BookingDao bookingDao = new BookingDao();
                bookingDao.cancelBooking(id);
            }
        }
    }
}