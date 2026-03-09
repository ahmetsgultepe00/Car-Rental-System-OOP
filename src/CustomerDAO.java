import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;

public class CustomerDAO {

    public void addCustomer(String name, String phone, String email) {
        String sql = "INSERT INTO Group1_Customer (Name, Phone, Email) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, name);
            stmt.setString(2, phone);
            stmt.setString(3, email);

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("Müþteri baþarýyla eklendi!");
            }

        } catch (SQLException e) {
            System.out.println("Müþteri eklenirken hata oluþtu:");
            e.printStackTrace();
        }
    }
    
     public void listCustomers() {
        String sql = "SELECT * FROM Group1_Customer";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Kayýtlý Müþteriler ---");
            while (rs.next()) {
                int id = rs.getInt("CustomerID");
                String name = rs.getString("Name");
                String phone = rs.getString("Phone");
                String email = rs.getString("Email");

                System.out.println("ID: " + id + " | " +
                                   "Ad: " + name + " | " +
                                   "Tel: " + phone + " | " +
                                   "E-posta: " + email);
            }

        } catch (SQLException e) {
            System.out.println("Müþteriler listelenirken hata oluþtu:");
            e.printStackTrace();
        }
    }
}

