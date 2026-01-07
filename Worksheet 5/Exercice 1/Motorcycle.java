public class Motorcycle extends Vehicle {
  public Motorcycle(String brand, String model, int year, double price) {
    super(brand, model, year, price);
    nbMotorcycles++;
  }

  @Override
  public double calculateRentalPrice(int days) {
    return price * days + 500;
  }
}
