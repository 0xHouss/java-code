public class PPEtudiants {
  public static void main(String[] args) {
    Adresse adresse = new Adresse(1, "le zeub");

    EtudiantLicense e1 = new EtudiantLicense("Doe", "John", 2000, adresse, 2020, 13, 14);
    EtudiantLicense e2 = new EtudiantLicense("Smith", "Jane", 6969, adresse, 2030, 0.5, 0.75);
    EtudiantMaster e3 = new EtudiantMaster("Martin", "Alice", 2001, adresse, 2020, 7, 8, 3);
    EtudiantMaster e4 = new EtudiantMaster("Bernard", "Bob", 2002, adresse, 2022, 7, 12, 13);
    EtudiantMaster e5 = new EtudiantMaster("xddxdx", "Carol", 2003, adresse, 2020, 9.99, 9.99, 9.99);

    Etudiant[] etudiants = { e1, e2, e3, e4, e5 };

    for (int i = 0; i < etudiants.length; i++) {
      Etudiant e = etudiants[i];

      System.out.printf("Moyenne de %s %s: %f (%s)\n", e.prenom, e.nom, e.calculMoyenne(),
          e.estRecu() ? "admis" : "ajourne");
    }
  }
}
