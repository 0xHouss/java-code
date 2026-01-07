import java.util.Date;

public class BrawleurARisque extends Brawleur implements PrimeRisque {
  public BrawleurARisque(String nom, String prenom, int age, Date entree, double heures) {
    super(nom, prenom, age, entree, heures);
  }

  @Override
  public double calculerSalaire() {
    return super.calculerSalaire() + prime;
  }
}
