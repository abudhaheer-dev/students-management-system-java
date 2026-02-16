package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String url="jdbc:mysql://localhost:3306/studentmanagementsystem";
    private static final String username="root";
    private static final String password = "hajiabu@0804";
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(url,username,password);
    }

}
