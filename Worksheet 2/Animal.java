import java.util.Scanner;

public class Animal {
  private String nom;

  public Animal(String nom) {
    this.nom = nom;
  }

  public String toString() {
    return "Animal: " + nom;
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Entrez le nom de l'animal: ");
    String nomAnimal = scanner.nextLine();
    Animal animal = new Animal(nomAnimal);
    System.out.println(animal);
    scanner.close();
  }
}
