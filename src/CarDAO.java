import java.sql.*;
public class CarDAO {

    public void listCars() {
        String sql = "SELECT * FROM Group1_Car";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Mevcut Araçlar ---");
            while (rs.next()) {
                int id = rs.getInt("CarID");
                String brand = rs.getString("Brand");
                String model = rs.getString("Model");
                int year = rs.getInt("Year");
                double price = rs.getDouble("PricePerDay");
                boolean available = rs.getBoolean("Available");

                System.out.println("ID: " + id + " | " +
                                   brand + " " + model + " (" + year + ") - " +
                                   price + "/gün | " +
                                   (available ? "Uygun" : "Kiralanmýþ"));
            }

        } catch (SQLException e) {
            System.out.println("Araçlar listelenirken hata oluþtu:");
            e.printStackTrace();
        }
    }
    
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
     public void returnCar(int carId) {
    String sql = "UPDATE Group1_Car SET Available = true WHERE CarID = ?";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setInt(1, carId);
        int rows = stmt.executeUpdate();

        if (rows > 0) {
            System.out.println("Araç baþarýyla iade edildi ve tekrar kiralanabilir.");
        } else {
            System.out.println("Bu ID'ye sahip araç bulunamadý.");
        }

    } catch (SQLException e) {
        System.out.println("Araç iade edilirken hata oluþtu:");
        e.printStackTrace();
    }
}
}

