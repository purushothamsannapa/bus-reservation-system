package busResv;
import java.text.ParseException;
import java.util.*;
import java.text.SimpleDateFormat;
import java.sql.SQLException;


public class Booking {
    static int bookingNo;
    String passengerName;
    int busNo;
    Date date;
    static int count = 0;

    Booking(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter name of passenger: ");
        passengerName = sc.nextLine();
        System.out.println("Enter bus no: ");
        busNo = sc.nextInt();
        System.out.println("Enter date dd-MM-yyyy");
        String dateInput = sc.next();
        SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
        try {
            date = dateFormat.parse(dateInput);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
        Booking.generateBookingId();
    }
    public static void generateBookingId(){
        count++;
        Booking.bookingNo = count;
    }

    public boolean isAvailable() throws Exception {

        BusDao busDao = new BusDao();
        int capacity = busDao.getCapacity(busNo);

        BookingDao bookingDao = new BookingDao();
        int booked = bookingDao.getBookedCount(busNo, date);

        return booked < capacity;
    }


}
