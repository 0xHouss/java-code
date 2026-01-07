import java.util.Scanner;

public class Evens {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter a number: ");
    int number = scanner.nextInt();

    System.out.println("Even numbers from 0 to " + number + ":");

    int count = 0;
    for (count = 0; 2 * count <= number; count++)
      System.out.print(2 * count + ", ");

    System.out.println();
    System.out.println("Total even numbers leq than " + number + ": " + count);

    scanner.close();
  }
}
