public class BlackWhiteImage implements Transformable {
  String name;
  int resolution;

  public BlackWhiteImage(String name, int res) {
    this.name = name;
    resolution = res;
  }

  @Override
  public void expand() {
    resolution *= 2;
  }

  @Override
  public void shrink() {
    resolution /= 3;
  }

  @Override
  public void invert() {
  }

  @Override
  public String toString() {
    return name + " (" + resolution + ")";
  }
}
