class Point {
  private int x, y;

  public void setPoint(int x, int y) {
    this.x = x;
    this.y = y;
  }

  public void move(int dx, int dy) {
    x += dx;
    y += dy;
  }

  public void displayCoords() {
    System.out.println("Coordinates: " + x + " " + y);
  }
}

class PointH extends Point {
  String name;

  public void setPointName(String name, int x, int y) {
    setPoint(x, y);
    this.name = name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public void displayCoordsName() {
    System.out.print(name + " ");
    super.displayCoords();
  }
}

public class Exercice2 {
  public static void main(String[] args) {
    PointH p1 = new PointH();
    p1.setPointName("A", 2, 3);
    p1.displayCoordsName();
    p1.move(1, -1);
    p1.displayCoordsName();

    PointH p2 = new PointH();
    p2.setPointName("B", -1, 4);
    p2.displayCoordsName();
    p2.move(0, 2);
    p2.displayCoordsName();
  }
}
