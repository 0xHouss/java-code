import java.util.ArrayList;

public class Personnel {
  ArrayList<Employe> employes = new ArrayList<>();

  public void ajouterEmploye(Employe employe) {
    employes.add(employe);
  }

  public void calculerSalaires() {
    employes.forEach((employe) -> {
      System.out.println(employe.getNom() + " salaire: " + employe.calculerSalaire());
    });
  }

  public double salaireMoyen() {
    double sommeSalaires = 0;

    for (int i = 0; i < employes.size(); i++) {
      sommeSalaires += employes.get(i).calculerSalaire();
    }

    return sommeSalaires / employes.size();
  }
}
