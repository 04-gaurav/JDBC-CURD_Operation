package myPackage;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class deleteData {
    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection(); // ✅ fixed

            String query = "DELETE FROM student WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, 1);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}