import java.util.*;

public class Student {
  String firstName, lastName;
  int id;

  private int Note1, Note2, Note3;

  public Student(String firstName, String lastName) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.id = 0;
  }

  public Student(String firstName, String lastName, int id) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.id = id;
  }

  public Student(Student other) {
    this.firstName = other.firstName;
    this.lastName = other.lastName;
    this.id = other.id;
  }

  public void display() {
    System.out.println(firstName + " " + lastName + " (" + id + ")");
  }

  public void setNotes(int n1, int n2, int n3) {
    this.Note1 = n1;
    this.Note2 = n2;
    this.Note3 = n3;
  }

  public double average() {
    return (Note1 + Note2 + Note3) / 3.0;
  }

  public static void main(String[] args) {
    Student s1 = new Student("John", "Doe");
    Student s2 = new Student("Jane", "Smith", 12345);
    Student s3 = new Student(s2);
    s3.firstName = "Alice";

    s1.display();
    s2.display();
    s3.display();

    Scanner scanner = new Scanner(System.in);

    System.out.println("Enter notes for " + s1.firstName + ":");
    s1.setNotes(scanner.nextInt(), scanner.nextInt(), scanner.nextInt());

    System.out.println("Enter notes for " + s2.firstName + ":");
    s2.setNotes(scanner.nextInt(), scanner.nextInt(), scanner.nextInt());

    System.out.println("Enter notes for " + s3.firstName + ":");
    s3.setNotes(scanner.nextInt(), scanner.nextInt(), scanner.nextInt());

    System.out.println(s1.firstName + "'s average: " + s1.average());
    System.out.println(s2.firstName + "'s average: " + s2.average());
    System.out.println(s3.firstName + "'s average: " + s3.average());

    scanner.close();
  }
}
