import java.util.Scanner;
import model.Bus;
import service.BusService;
import service.BookingService;
import dao.UserDAO;

public class Main {
    public static void main(String[] args) {
        UserDAO userDAO = new UserDAO();
        BusService busService = new BusService();
        BookingService bookingService = new BookingService();

        busService.loadBusesFromDB();

        try (Scanner sc = new Scanner(System.in)) {
            
            boolean loggedIn = false;
            while (!loggedIn) {
                System.out.println("\n===== LOGIN =====");
                System.out.print("Username: ");
                String username = sc.next();
                System.out.print("Password: ");
                String password = sc.next();

                if (userDAO.login(username, password)) {
                    System.out.println("Login successful! Welcome, " + username + "!");
                    loggedIn = true;
                } else {
                    System.out.println("Invalid credentials. Please try again.");
                }
            }

            
            while (true) {
                System.out.println("\n===== SMART BUS SYSTEM =====");
                System.out.println("1. Add Bus");
                System.out.println("2. View All Buses");
                System.out.println("3. Book Ticket");
                System.out.println("4. Exit");
                System.out.print("Enter choice: ");

                int ch = sc.nextInt();

                switch (ch) {
                    case 1:
                        System.out.print("Bus ID: ");
                        int id = sc.nextInt();
                        System.out.print("Bus Name: ");
                        String name = sc.next();
                        System.out.print("From: ");
                        String from = sc.next();
                        System.out.print("To: ");
                        String to = sc.next();
                        System.out.print("Seats: ");
                        int seats = sc.nextInt();

                        Bus bus = new Bus(id, name, from, to, seats);
                        busService.addBus(bus);
                        System.out.println("Bus added successfully!");
                        break;

                    case 2:
                        System.out.println("\n--- All Buses ---");
                        for (Bus b : busService.getAllBuses()) {
                            System.out.println(
                                b.getBusId() + " - " + b.getBusName() + " (" +
                                b.getFromCity() + " → " + b.getToCity() + ") Seats: " +
                                b.getTotalSeats()
                            );
                        }
                        break;

                    case 3:
                        System.out.print("Bus ID: ");
                        int bid = sc.nextInt();
                        System.out.print("Passenger Name: ");
                        String pname = sc.next();
                        System.out.print("Age: ");
                        int age = sc.nextInt();
                        System.out.print("Gender: ");
                        String gender = sc.next();
                        System.out.print("No. of Seats: ");
                        int s = sc.nextInt();

                        bookingService.bookTicket(bid, pname, age, gender, s);
                        break;

                    case 4:
                        System.out.println("Thank you for using SmartBus!");
                        return; 

                    default:
                        System.out.println("Invalid choice. Try again.");
                        break;
                }
            }
        }
    }
}
