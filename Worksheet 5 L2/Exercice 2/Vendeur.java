import java.util.Date;

public class Vendeur extends EmployeCA {
  public Vendeur(String nom, String prenom, int age, Date entree, double CA) {
    super(nom, prenom, age, entree, CA, 10000);
  }

  @Override
  public String getNom() {
    return "Vendeur " + prenom + " " + nom;
  }
}
