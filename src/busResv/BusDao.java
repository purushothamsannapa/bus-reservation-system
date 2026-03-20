package busResv;

import javax.swing.plaf.nimbus.State;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class BusDao {
    public void displayBusInfo() throws Exception{
        String query = "select * from Bus";
        Connection con = DbConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);

        while(rs.next()){
            System.out.println("Bus No: " + rs.getInt(1));
            if(rs.getInt(2) == 0){
                System.out.println("AC: no");
            }
            else{
                System.out.println("AC: yes");
            }
            System.out.println("Capacity: " + rs.getInt(3));
        }

        System.out.println("____________________________________________");
    }

    public int getCapacity(int id) throws Exception{
        String query = "select capacity from Bus where id = " + id + ";";
        Connection con = DbConnection.getConnection();
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(query);
        rs.next();

        return rs.getInt(1);
    }
}
