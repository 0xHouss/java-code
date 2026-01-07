public abstract class Etudiant extends Personne {
  int anneeInscription;

  public Etudiant(String nom, String prenom, int anneeNaissance, Adresse adresse, int anneeInscription) {
    super(nom, prenom, anneeNaissance, adresse);
    this.anneeInscription = anneeInscription;
  }

  public abstract double calculMoyenne();

  public abstract boolean estRecu();
}
