public class Vector2D {
  String name;
  double x, y;

  public Vector2D(String name, double x, double y) {
    this.name = name;
    this.x = x;
    this.y = y;
  }

  public double dotProduct(Vector2D other) {
    return this.x * other.x + this.y * other.y;
  }

  public double magnitude() {
    return Math.sqrt(x * x + y * y);
  }

  public static void main(String[] args) {
    Vector2D v1 = new Vector2D("A", 3, 4);
    Vector2D v2 = new Vector2D("B", 1, 2);

    System.out.println("Dot Product of " + v1.name + " and " + v2.name + ": " + v1.dotProduct(v2));
    System.out.println("Magnitude of " + v1.name + ": " + v1.magnitude());
    System.out.println("Magnitude of " + v2.name + ": " + v2.magnitude());
  }
}
