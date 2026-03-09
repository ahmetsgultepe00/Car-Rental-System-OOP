
import java.sql.Connection;
import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CarDAO carDAO = new CarDAO();

        System.out.println("1. Araç Ekle");
        System.out.println("2. Araçlarý Listele");
        System.out.println("3. Araç Kirala");
        System.out.println("4. Müþteri Ekle");
        System.out.println("5. Müþterileri Listele");
        System.out.println("6. Araç Ýade Et");
        System.out.println("7. Kiralama Geçmiþini Listele");
        System.out.print("Seçiminiz: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1:
                System.out.print("Marka: ");
                String brand = scanner.nextLine();
                System.out.print("Model: ");
                String model = scanner.nextLine();
                System.out.print("Yýl: ");
                int year = scanner.nextInt();
                System.out.print("Günlük Fiyat: ");
                double price = scanner.nextDouble();
                carDAO.addCar(brand, model, year, price);
                break;
            case 2:
                carDAO.listCars();
                break;
            case 3:
                {
                    System.out.print("Araç ID: ");
                    int carId = scanner.nextInt();
                    System.out.print("Müþteri ID: ");
                    int customerId = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Baþlangýç tarihi (YYYY-MM-DD): ");
                    String start = scanner.nextLine();
                    System.out.print("Bitiþ tarihi (YYYY-MM-DD): ");
                    String end = scanner.nextLine();
                    RentalDAO rentalDAO = new RentalDAO();
                    rentalDAO.rentCar(carId, customerId, LocalDate.parse(start), LocalDate.parse(end));
                    break;
                }
            case 4:
                {
                    scanner.nextLine(); // dummy
                    System.out.print("Müþteri Adý: ");
                    String name = scanner.nextLine();
                    System.out.print("Telefon: ");
                    String phone = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    CustomerDAO customerDAO = new CustomerDAO();
                    customerDAO.addCustomer(name, phone, email);
                    break;
                }
            case 5:
                {
                    CustomerDAO customerDAO = new CustomerDAO();
                    customerDAO.listCustomers();
                    break;
                }
            case 6:
                {
                    System.out.print("Ýade edilecek araç ID: ");
                    int carId = scanner.nextInt();
                    carDAO.returnCar(carId);
                    break;
                }
            case 7:
                {
                    RentalDAO rentalDAO = new RentalDAO();
                    rentalDAO.listRentalHistory();
                    break;
                }
            default:
                System.out.println("Geçersiz seçim.");
                break;
        }
    }
}


    
    

