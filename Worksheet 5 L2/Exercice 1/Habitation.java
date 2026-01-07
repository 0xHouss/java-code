public class Habitation {
  String proprietaire, adresse;
  double surface;

  public Habitation(String proprietaire, String adresse, double surface) {
    this.proprietaire = proprietaire;
    this.adresse = adresse;
    this.surface = surface;
  }

  public double impots() {
    return 1000 * surface;
  }

  public void afficher() {
    System.out.println("Proprietaire: " + proprietaire);
    System.out.println("Adresse: " + adresse);
    System.out.println("surface: " + surface);
  }
}
