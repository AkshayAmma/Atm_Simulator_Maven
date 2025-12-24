package org.example.util;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil
{
    private static  String URL="jdbc:mysql://localhost:3306/testdb";
    private static final String USERNAME="root";
    private  static String PASSWORD="9317";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USERNAME,PASSWORD);
    }


}
