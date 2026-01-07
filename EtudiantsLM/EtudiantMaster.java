public class EtudiantMaster extends Etudiant {
  double noteCours, noteMemoire, noteStage;

  public EtudiantMaster(String nom, String prenom, int anneeNaissance, Adresse adresse, int anneeInscription,
      double noteCours, double noteMemoire, double noteStage) {
    super(nom, prenom, anneeNaissance, adresse, anneeInscription);

    if (noteCours < 0)
      throw new IllegalArgumentException("noteCours doit etre positif!");
    if (noteMemoire < 0)
      throw new IllegalArgumentException("noteMemoire doit etre positif!");
    if (noteStage < 0)
      throw new IllegalArgumentException("noteStage doit etre positif!");

    this.noteCours = noteCours;
    this.noteMemoire = noteMemoire;
    this.noteStage = noteStage;
  }

  @Override
  public double calculMoyenne() {
    return (noteCours + noteMemoire + noteStage) / 3;
  }

  @Override
  public boolean estRecu() {
    return calculMoyenne() >= 10;
  }
}
