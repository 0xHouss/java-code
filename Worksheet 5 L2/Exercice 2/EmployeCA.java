import java.util.Date;

public abstract class EmployeCA extends Employe {
  double CA;
  double bonus;

  public EmployeCA(String nom, String prenom, int age, Date entree, double CA, double bonus) {
    super(nom, prenom, age, entree);
    this.CA = CA;
    this.bonus = bonus;
  }

  @Override
  public double calculerSalaire() {
    return 0.2 * CA + bonus;
  }
}
