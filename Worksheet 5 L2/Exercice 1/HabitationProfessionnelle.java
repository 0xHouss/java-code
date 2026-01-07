
public class HabitationProfessionnelle extends Habitation {
  int nbEmployees;

  public HabitationProfessionnelle(String proprietaire, String adresse, double surface, int nbEmployees) {
    super(proprietaire, adresse, surface);
    this.nbEmployees = nbEmployees;
  }

  @Override
  public double impots() {
    return super.impots() + (nbEmployees / 10) * 1000;
  }

  @Override
  public void afficher() {
    super.afficher();
    System.out.println("Nombre employees: " + nbEmployees);
  }
}
