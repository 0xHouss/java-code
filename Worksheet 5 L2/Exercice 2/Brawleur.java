import java.util.Date;

public class Brawleur extends Employe {
  double heures;

  public Brawleur(String nom, String prenom, int age, Date entree, double heures) {
    super(nom, prenom, age, entree);
    this.heures = heures;
  }

  @Override
  public double calculerSalaire() {
    return 650 * heures;
  }

  @Override
  public String getNom() {
    return "Brawleur " + prenom + " " + nom;
  }
}
