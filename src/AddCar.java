import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AddCar {
    
    
     public void addCar(String brand, String model, int year, double pricePerDay) {
        String sql = "INSERT INTO car (Brand, Model, Year, PricePerDay, Available) VALUES (?, ?, ?, ?, true)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, brand);
            stmt.setString(2, model);
            stmt.setInt(3, year);
            stmt.setDouble(4, pricePerDay);

            int rowsInserted = stmt.executeUpdate();
            if (rowsInserted > 0) {
                System.out.println("The car was successfully added!");
            }

        } catch (SQLException e) {
            System.out.println("An error occurred while adding the car!");
        }
    }
}
    

