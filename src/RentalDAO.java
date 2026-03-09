import java.sql.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class RentalDAO {

    public void rentCar(int carId, int customerId, LocalDate startDate, LocalDate endDate) {
        String checkSql = "SELECT Available, PricePerDay FROM Group1_Car WHERE CarID = ?";
        String rentSql = "INSERT INTO Group1_Rental (CarID, CustomerID, StartDate, EndDate, TotalCost) VALUES (?, ?, ?, ?, ?)";
        String updateCarSql = "UPDATE Group1_Car SET Available = false WHERE CarID = ?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql);
             PreparedStatement rentStmt = conn.prepareStatement(rentSql);
             PreparedStatement updateCarStmt = conn.prepareStatement(updateCarSql)) {

            // Araç müsait mi kontrol et
            checkStmt.setInt(1, carId);
            ResultSet rs = checkStmt.executeQuery();

            if (!rs.next() || !rs.getBoolean("Available")) {
                System.out.println("Araç mevcut deðil veya zaten kiralanmýþ.");
                return;
            }

            double pricePerDay = rs.getDouble("PricePerDay");
            long days = ChronoUnit.DAYS.between(startDate, endDate);
            if (days <= 0) {
                System.out.println("Geçerli bir tarih aralýðý girin.");
                return;
            }

            double totalCost = pricePerDay * days;

            // Kiralama ekle
            rentStmt.setInt(1, carId);
            rentStmt.setInt(2, customerId);
            rentStmt.setDate(3, Date.valueOf(startDate));
            rentStmt.setDate(4, Date.valueOf(endDate));
            rentStmt.setDouble(5, totalCost);
            rentStmt.executeUpdate();

            // Aracý kiralanmýþ olarak iþaretle
            updateCarStmt.setInt(1, carId);
            updateCarStmt.executeUpdate();

            System.out.println("Araç baþarýyla kiralandý! Toplam tutar: " + totalCost + "?");

        } catch (SQLException e) {
            System.out.println("Kiralama sýrasýnda hata oluþtu:");
            e.printStackTrace();
        }
    }
    
     public void listRentalHistory() {
        String sql = """
            SELECT r.RentalID, c.Name AS CustomerName, car.Brand, car.Model,
                   r.StartDate, r.EndDate, r.TotalCost
            FROM Group1_Rental r
            JOIN Group1_Customer c ON r.CustomerID = c.CustomerID
            JOIN Group1_Car car ON r.CarID = car.CarID
            ORDER BY r.StartDate DESC
        """;

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("\n--- Kiralama Geçmiþi ---");
            while (rs.next()) {
                int rentalId = rs.getInt("RentalID");
                String customer = rs.getString("CustomerName");
                String brand = rs.getString("Brand");
                String model = rs.getString("Model");
                Date start = rs.getDate("StartDate");
                Date end = rs.getDate("EndDate");
                double total = rs.getDouble("TotalCost");

                System.out.println("Kiralama ID: " + rentalId +
                        " | Müþteri: " + customer +
                        " | Araç: " + brand + " " + model +
                        " | Tarih: " + start + " ? " + end +
                        " | Tutar: " + total + "?");
            }

        } catch (SQLException e) {
            System.out.println("Kiralama geçmiþi listelenirken hata oluþtu:");
            e.printStackTrace();
        }
    }
}

