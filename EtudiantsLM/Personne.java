public abstract class Personne {
  String nom, prenom;
  int anneeNaissance;
  Adresse adresse;

  public Personne(String nom, String prenom, int anneeNaissance, Adresse adresse) {
    this.nom = nom;
    this.prenom = prenom;
    this.anneeNaissance = anneeNaissance;
    this.adresse = adresse;
  }

  public int calculerAge(int anneeCourante) {
    return anneeCourante - anneeNaissance;
  }

  public boolean estIdentique(Personne autre) {
    return nom == autre.nom && prenom == autre.prenom && anneeNaissance == autre.anneeNaissance
        && adresse.numero == autre.adresse.numero && adresse.nomRue == autre.adresse.nomRue;
  }
}
