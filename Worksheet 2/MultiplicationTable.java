import java.util.Scanner;

public class MultiplicationTable {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    int number;
    do {
      System.out.print("Enter a number: ");
      number = scanner.nextInt();

      if (number > 9 || number < 1) {
        System.out.println("Please enter a number between 1 and 9!");
      }
    } while (number > 9 || number < 1);

    System.out.println("Multiplication table for " + number + ":");
    for (int i = 1; i <= 10; i++)
      System.out.println(number + " x " + i + " = " + (number * i));

    scanner.close();
  }

}
