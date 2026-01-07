public class ColorImage implements Transformable {
  String name;
  int resolution;

  public ColorImage(String name, int res) {
    this.name = name;
    resolution = res;
  }

  @Override
  public void expand() {
    resolution *= 1.5;
  }

  @Override
  public void shrink() {
    resolution /= 2;
  }

  @Override
  public void invert() {
  }

  @Override
  public String toString() {
    return name + " (" + resolution + ")";
  }
}
