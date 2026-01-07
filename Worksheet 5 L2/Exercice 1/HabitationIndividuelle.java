public class HabitationIndividuelle extends Habitation {
  int nbPieces;
  boolean piscine;

  public HabitationIndividuelle(String proprietaire, String adresse, double surface, int nbPieces, boolean piscine) {
    super(proprietaire, adresse, surface);
    this.nbPieces = nbPieces;
    this.piscine = piscine;
  }

  @Override
  public double impots() {
    int piscine = this.piscine ? 1 : 0;
    return 1000 * nbPieces + piscine * 5000;
  }

  @Override
  public void afficher() {
    super.afficher();
    System.out.println("Nombre pieces: " + nbPieces);
    System.out.println("Piscine: " + piscine);
  }
}
