package Package1;


import java.util.*;

//Interface for payment logic
interface Payable {
 double calculateFare(double km);
}

//Abstract class for Bus Service
abstract class BusService {
 protected String cityName;
 protected double distanceKm;

 public BusService(String cityName, double distanceKm) {
     this.cityName = cityName;
     this.distanceKm = distanceKm;
 }

 public abstract void displayDetails();  // Abstraction
}

//Ticket class inherits BusService and implements Payable
class Ticket extends BusService implements Payable {
 private String passengerName;
 private double pricePerKm = 1.50; // ₹1.50 per km

 public Ticket(String passengerName, String cityName, double distanceKm) {
     super(cityName, distanceKm);
     this.passengerName = passengerName;
 }

 // Fare calculation (Interface implementation)
 public double calculateFare(double km) {
     return km * pricePerKm;
 }

 // Overriding abstract method (Polymorphism)
 public void displayDetails() {
     double totalFare = calculateFare(distanceKm);
     System.out.println("\n===== BUS TICKET =====");
     System.out.println("Passenger Name : " + passengerName);
     System.out.println("Destination City: " + cityName);
     System.out.println("Distance (km)   : " + distanceKm);
     System.out.println("Total Fare (₹)  : " + totalFare);
     System.out.println("======================\n");
 }
}

//Main class
public class BusTicketApp {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);

     // Predefined cities with distance (from Lucknow)
     Map<String, Double> cityData = new HashMap<>();
     cityData.put("Kanpur", 82.0);
     cityData.put("Varanasi", 320.0);
     cityData.put("Agra", 335.0);
     cityData.put("Prayagraj", 200.0);
     cityData.put("Bareilly", 250.0);
     cityData.put("Noida", 480.0);
     cityData.put("Meerut", 460.0);
     cityData.put("Ayodhya", 135.0);
     cityData.put("Jhansi", 295.0);
     cityData.put("Gorakhpur", 265.0);

     System.out.println("=== Welcome to UP State Bus Ticket System ===");
     System.out.print("Enter your name: ");
     String name = sc.nextLine();

     System.out.println("\nAvailable Cities:");
     for (String city : cityData.keySet()) {
         System.out.println("- " + city);
     }

     System.out.print("\nEnter destination city: ");
     String city = sc.nextLine();

     // Check if city exists
     if (cityData.containsKey(city)) {
         double distance = cityData.get(city);
         Ticket ticket = new Ticket(name, city, distance);
         ticket.displayDetails();
     } else {
         System.out.println("❌ City not found. Please enter a valid UP city.");
     }

     sc.close();
 }
}

