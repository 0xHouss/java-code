class Point {
  private int x, y;

  public void initialize(int x, int y) {
    this.x = x;
    this.y = y;
  }

  public void move(int dx, int dy) {
    x += dx;
    y += dy;
  }

  public int getX() {
    return x;
  }

  public int getY() {
    return y;
  }
}

class PointA extends Point {
  public void display() {
    System.out.println("PointA coordinates: (" + getX() + ", " + getY() + ")");
  }
}

// If the class Point did not have the getX() and getY() methods,
// the PointA class would not be able to access the private x and y attributes
// of the Point class.
// This would result in a compilation error when trying to call getX() and
// getY() in the display() method of PointA.
class Exercice1 {
  public static void main(String[] args) {
    Point point1 = new Point();
    point1.initialize(1, 1);
    point1.move(2, 3);
    System.out.println("Point coordinates: (" + point1.getX() + ", " + point1.getY() + ")");

    PointA point2 = new PointA();
    point2.initialize(2, 3);
    point2.move(4, 5);
    point2.display();
  }
}
