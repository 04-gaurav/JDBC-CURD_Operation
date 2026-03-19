package myPackage;

import myPackage.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class insertData {
    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();
            Scanner sc=new Scanner(System.in);
            System.out.println("Enter details");
            int id=sc.nextInt();
            String name=sc.next();
            int salary=sc.nextInt();
            String city=sc.next();
            String query = "INSERT INTO student(id,name, salary, city) VALUES (?,?,?, ?)";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2,name);
            ps.setInt(3, salary);
            ps.setString(4, city);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record inserted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}