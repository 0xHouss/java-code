import java.util.Date;

public class Technicien extends Employe {
  int unites;

  public Technicien(String nom, String prenom, int age, Date entree, int unites) {
    super(nom, prenom, age, entree);
    this.unites = unites;
  }

  @Override
  public double calculerSalaire() {
    return 5 * unites;
  }

  @Override
  public String getNom() {
    return "Technicien " + prenom + " " + nom;
  }
}
