package myPackage;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    // ✅ Declare constants at class level
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/jdbc_app";
    private static final String USER = "root";
    private static final String PASSWORD = "84001161";

    // ✅ Proper method
    public static Connection getConnection() {
        Connection conn = null;

        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }

        return conn;
    }

    // Optional main method for testing
    public static void main(String[] args) {
        getConnection();


        deleteData del=new deleteData();
    }
}