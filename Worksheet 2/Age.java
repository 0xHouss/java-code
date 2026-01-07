import java.util.Scanner;

public class Age {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Entrez votre âge: ");
    int age = scanner.nextInt();

    if (age < 0)
      System.out.println("Âge invalide.");
    else if (age < 18)
      System.out.println("Vous êtes mineur.");
    else
      System.out.println("Vous êtes majeur.");

    scanner.close();
  }

}
