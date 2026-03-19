import myPackage.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class update {
    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "UPDATE student SET city=? WHERE id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, "Mumbai");
            ps.setInt(2, 1);

            int rows = ps.executeUpdate();
            System.out.println(rows + " record updated");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}