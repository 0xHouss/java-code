import java.util.Date;

public class Representant extends EmployeCA {
  public Representant(String nom, String prenom, int age, Date entree, double CA) {
    super(nom, prenom, age, entree, CA, 20000);
  }

  @Override
  public String getNom() {
    return "Représentant " + prenom + " " + nom;
  }
}
