public class PPVehicle {
  public static void main(String[] args) {
    Car C = new Car("Toyota", "Yaris", 2020, 5000);
    Motorcycle M = new Motorcycle("Yamaha", "R3", 2019, 3000);
    Truck T = new Truck("Isuzu", "NKR", 2015, 8000);

    // Display statistics
    Vehicle.displayStatistics();

    System.out.println("\nRental price for 10 days:\n");
    // Calculate and display price for each vehicle
    System.out.println("Car: " + C.calculateRentalPrice(10));
    System.out.println("Motorcycle: " + M.calculateRentalPrice(10));
    System.out.println("Truck: " + T.calculateRentalPrice(10));

    System.out.println("\nAfter price modification:\n");
    // Modify price
    C.modifyPrice(4500);
    M.modifyPrice(3500);
    T.modifyPrice(9000);

    // Display updated information
    System.out.println(C);
    System.out.println(M);
    System.out.println(T);
  }
}
