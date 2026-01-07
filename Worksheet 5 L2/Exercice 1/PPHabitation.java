public class PPHabitation {
  public static void main(String[] args) {
    HabitationIndividuelle h1 = new HabitationIndividuelle("Mr & Mrs Smith", "Tokyo", 3000, 67, true);
    HabitationProfessionnelle h2 = new HabitationProfessionnelle("John Doe", "Telemly", 5000, 43);

    h1.afficher();
    System.out.println("Impots: " + h1.impots());

    h2.afficher();
    System.out.println("Impots: " + h2.impots());
  }
}
