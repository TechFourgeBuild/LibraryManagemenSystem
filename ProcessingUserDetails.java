import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ProcessingUserDetails {
    public static void processUserCredetianls(String name, String gender, int age, int TotalBoughtBooks, Connection conn )
    {
        try
        {
            PreparedStatement ps = conn.prepareStatement("INSERT INTO users(FullName,gender,age,BoughtBooks) VALUES(?,?,?,?)");
            ps.setString(1, name);
            ps.setString(2, gender);
            ps.setInt(3, age);
            ps.setInt(4, TotalBoughtBooks);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("User Credential Added to DB Successfully");
            } else {
                System.out.println("Failed to add user credential");
            }

        }

        catch(SQLException e)
        {
            System.out.println("Error cause : "+e);
        }
    }
}
