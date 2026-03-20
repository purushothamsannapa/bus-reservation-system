package busResv;

import java.sql.*;
import java.util.*;

public class DbConnection{
    private static final String url = "jdbc:mysql://127.0.0.1:3306/busresv";
    private static final String userName = "root";
    private static final String password = "connect";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, userName, password);
    }
}
