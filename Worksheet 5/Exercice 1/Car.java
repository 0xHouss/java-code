public class Car extends Vehicle {
  public Car(String brand, String model, int year, double price) {
    super(brand, model, year, price);
    nbCars++;
  }

  @Override
  public double calculateRentalPrice(int days) {
    double total = price * days;

    if (days > 7)
      total *= 0.9;

    return total;
  }
}
