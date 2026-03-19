import myPackage.DBConnection;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class readData {
    public static void main(String[] args) {

        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM student";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " " +
                                rs.getString("name") + " " +
                                rs.getInt("salary") + " " +
                                rs.getString("city")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}