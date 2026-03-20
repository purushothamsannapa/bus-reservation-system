package busResv;
import java.sql.PreparedStatement;
import java.util.*;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.Date;
import java.sql.*;

public class BookingDao {

    public int getBookedCount(int busNo, java.util.Date date) throws SQLException{

        String query = "select count(passenger_name) from Booking where bus_no = ? and travel_date = ?";
        Connection con = DbConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(query);
        java.sql.Date sqldate = new java.sql.Date(date.getTime());
        pst.setInt(1, busNo);
        pst.setDate(2, sqldate);
        ResultSet rs = pst.executeQuery();
        rs.next();

        return rs.getInt(1);
    }

    public void addBooking(Booking booking)  throws SQLException{
        String query = "insert into Booking values(?,?,?)";
        java.sql.Date sqldate = new java.sql.Date(booking.date.getTime());
        Connection con = DbConnection.getConnection();
        PreparedStatement pst = con.prepareStatement(query);
        pst.setString(1, booking.passengerName);
        pst.setInt(2, booking.busNo);
        pst.setDate(3,sqldate);

        pst.executeUpdate();

    }

    public void cancelBooking(int Booking_id) throws SQLException{
        String query = "delete from booking where booking_No = " + Booking_id;
        Connection con = DbConnection.getConnection();
        Statement st = con.createStatement();
        int rows = st.executeUpdate(query);
        if(rows == 1) System.out.println("Your Booking is cancelled");
        else System.out.println("Cancellation failed! Try Again");
    }

}
