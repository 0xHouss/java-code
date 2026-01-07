abstract class Vehicle {
  protected String brand, model;
  protected int year;
  protected double price;
  static int nbVehicles = 0;
  static int nbCars = 0;
  static int nbMotorcycles = 0;
  static int nbTrucks = 0;

  public Vehicle(String brand, String model, int year, double price) {
    this.brand = brand;
    this.model = model;
    this.year = year;
    this.price = price;
    nbVehicles++;
  }

  @Override
  public String toString() {
    return brand + " " + model + " (" + year + ") [" + price + "da/jr]";
  }

  public void modifyPrice(double newPrice) {
    price = newPrice;
  }

  public static void displayStatistics() {
    System.out.println("Number of vehicles: " + nbVehicles);
    System.out.println("Number of cars: " + nbCars);
    System.out.println("Number of motorcycles: " + nbMotorcycles);
    System.out.println("Number of trucks: " + nbTrucks);
  }

  abstract public double calculateRentalPrice(int days);
}
