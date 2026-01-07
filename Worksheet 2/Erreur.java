public class Erreur {
  public static void main(String[] args) {
    int n, m;
    double x, y;
    boolean b = "false";
    String s1, s2;
    n = 3;
    m = 10.5; // m = 10
    x = m / n;
    y = n + 2 * m;
    b = (x > 2) || (y < 1);
    n = x + y; // Math.round
    s1 = "Mars";
    s2 = 2020; // "2020"
    s2 = s1 + " " + s2;
    s1 = s1 + 2020; // s1 = s1 + "2020"
  }
}
