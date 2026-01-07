class Point {
  private int x, y;

  public Point(int x, int y) {
    this.x = x;
    this.y = y;
  }

  public void display() {
    System.out.println("Coordinates: " + x + " " + y);
  }
}

class PointName extends Point {
  private Character name;

  public PointName(Character name, int x, int y) {
    super(x, y);
    this.name = name;
  }

  public void displayC() {
    System.out.print(name + " ");
    super.display();
  }
}

class Exercice3 {
  public static void main(String[] args) {
    PointName p = new PointName('A', 2, 3);
    p.displayC();
  }
}
