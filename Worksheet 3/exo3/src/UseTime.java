public class UseTime {
  public static void main(String[] args) {
    Time t1 = new Time(10, 45, 30);
    Time t2 = new Time(5, 20, 50);

    Time t3 = t1.add(t2);
    Time t4 = t1.subtract(t2);

    System.out.println("Time 1: " + t1);
    System.out.println("Time 2: " + t2);
    System.out.println("Added Time: " + t3);
    System.out.println("Subtracted Time: " + t4);
  }
}
