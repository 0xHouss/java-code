public class EtudiantLicense extends Etudiant {
  double noteCours1, noteCours2;

  public EtudiantLicense(String nom, String prenom, int anneeNaissance, Adresse adresse, int anneeInscription,
      double noteCours1, double noteCours2) {
    super(nom, prenom, anneeNaissance, adresse, anneeInscription);

    if (noteCours1 < 0)
      throw new IllegalArgumentException("noteCours1 doit etre positif!");
    if (noteCours2 < 0)
      throw new IllegalArgumentException("noteCours2 doit etre positif!");

    this.noteCours1 = noteCours1;
    this.noteCours2 = noteCours2;
  }

  @Override
  public double calculMoyenne() {
    return (noteCours1 + noteCours2) / 2;
  }

  @Override
  public boolean estRecu() {
    return calculMoyenne() >= 9.8;
  }
}
