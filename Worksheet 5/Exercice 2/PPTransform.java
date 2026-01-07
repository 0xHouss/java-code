public class PPTransform {
  public static void main(String[] args) {
    Transformable[] tab = new Transformable[4];

    // Add 2 ColorImage and 2 BlackWhiteImage objects
    tab[0] = new ColorImage("A", 4);
    tab[1] = new ColorImage("B", 10);
    tab[2] = new BlackWhiteImage("C", 5);
    tab[3] = new BlackWhiteImage("D", 3);

    System.out.println("Before transformations:");
    // Display array
    for (int i = 0; i < tab.length; i++) {
      System.out.println(tab[i]);
    }

    System.out.println("\nAfter trasnformations:");
    // Call expand(), shrink(), invert() on each element
    for (int i = 0; i < tab.length; i++) {
      Transformable t = tab[i];
      t.expand();
      t.shrink();
      t.invert();
    }

    // Display final array
    for (int i = 0; i < tab.length; i++) {
      System.out.println(tab[i]);
    }
  }
}
