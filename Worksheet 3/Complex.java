public class Complex {
  float real;
  float imaginary;

  public static void main(String[] args) {
    Complex c1 = new Complex(3.0f, 4.0f);
    Complex c2 = new Complex(1.0f, 2.0f);

    Complex sum = c1.add(c2);
    Complex s = Complex.add(c1, c2);
    Complex conjugate = c1.conjugate();

    System.out.print("c1: ");
    c1.display();
    System.out.print("c2: ");
    c2.display();
    System.out.print("Sum: ");
    sum.display();
    System.out.print("S: ");
    s.display();
    System.out.print("Conjugate of c1: ");
    conjugate.display();
  }

  public Complex(float real, float imaginary) {
    this.real = real;
    this.imaginary = imaginary;
  }

  public Complex add(Complex other) {
    return new Complex(this.real + other.real, this.imaginary + other.imaginary);
  }

  static Complex add(Complex a, Complex b) {
    return new Complex(a.real + b.real, a.imaginary + b.imaginary);
  }

  public Complex conjugate() {
    return new Complex(this.real, -this.imaginary);
  }

  public void display() {
    System.out.println(this.real + " + " + this.imaginary + "i");
  }
}
