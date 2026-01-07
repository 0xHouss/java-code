public class Truck extends Vehicle {
  public Truck(String brand, String model, int year, double price) {
    super(brand, model, year, price);
    nbTrucks++;
  }

  @Override
  public double calculateRentalPrice(int days) {
    return 1.05 * price * days;
  }
}
