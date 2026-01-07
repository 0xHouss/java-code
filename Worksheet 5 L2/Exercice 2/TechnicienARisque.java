import java.util.Date;

public class TechnicienARisque extends Technicien implements PrimeRisque {
  public TechnicienARisque(String nom, String prenom, int age, Date entree, int unites) {
    super(nom, prenom, age, entree, unites);
  }

  @Override
  public double calculerSalaire() {
    return super.calculerSalaire() + prime;
  }
}
