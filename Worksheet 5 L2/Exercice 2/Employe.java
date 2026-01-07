import java.util.Date;

abstract public class Employe {
  String nom, prenom;
  int age;
  Date entree;

  public Employe(String nom, String prenom, int age, Date entree) {
    this.nom = nom;
    this.prenom = prenom;
    this.age = age;
    this.entree = entree;
  }

  abstract public double calculerSalaire();

  public String getNom() {
    return "L'employé " + prenom + " " + nom;
  }
}
