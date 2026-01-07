// This class needs to be abstract because it contains abstract methods which are area and perimeter,
// because a quadrilateral doesnt have a defined area and perimeter method but it should be redefined in the subclasses
abstract class Quadrilateral {
  protected double width, length;

  public Quadrilateral(double width, double length) {
    this.length = length;
    this.width = width;
  }

  public abstract double area();

  public abstract double perimeter();
}

class Rectangle extends Quadrilateral {
  public Rectangle(double width, double length) {
    super(length, width);
  }

  @Override
  public double area() {
    return length * width;
  }

  @Override
  public double perimeter() {
    return 2 * (length + width);
  }
}

class Square extends Rectangle {
  public Square(double width) {
    super(width, width);
  }
}

public class Exercice4 {
  public static void main(String[] args) {
    Rectangle r = new Rectangle(4, 6);
    Square s = new Square(5);

    System.out.println("Rectangle area: " + r.area());
    System.out.println("Rectangle perimeter: " + r.perimeter());

    System.out.println("Square area: " + s.area());
    System.out.println("Square perimeter: " + s.perimeter());

    boolean a1 = s instanceof Object;
    boolean a2 = r instanceof Square;
    boolean a3 = r instanceof Quadrilateral;
    boolean a4 = s instanceof Rectangle;

    System.out.println("Is a square an instance of Object? " + a1);
    System.out.println("Is a rectangle an instance of Square? " + a2);
    System.out.println("Is a rectangle an instance of Quadrilateral? " + a3);
    System.out.println("Is a square an instance of Rectangle? " + a4);
  }
}
