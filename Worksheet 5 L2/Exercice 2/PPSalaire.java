import java.util.Date;

public class PPSalaire {
  public static void main(String[] args) {
    Personnel personnel = new Personnel();

    Date dateEntree = new Date();

    personnel.ajouterEmploye(new Brawleur("Jean", "Dupont", 22, dateEntree, 3000));
    personnel.ajouterEmploye(new BrawleurARisque("Paul", "Martin", 21, dateEntree, 3200));
    personnel.ajouterEmploye(new Technicien("Luc", "Bernard", 32, dateEntree, 280));
    personnel.ajouterEmploye(new TechnicienARisque("Sophie", "Durand ", 19, dateEntree, 2900));
    personnel.ajouterEmploye(new Representant("Antoine", "Moreau", 13, dateEntree, 2700));
    personnel.ajouterEmploye(new Vendeur("Isabelle", "Garcia", 62, dateEntree, 2200));

    personnel.calculerSalaires();

    System.out.println("Salaire moyen: " + personnel.salaireMoyen());
  }
}
