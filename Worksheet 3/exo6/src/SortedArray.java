public class SortedArray {
  private int[] array;
  private int count = 0;

  public SortedArray(int size) {
    array = new int[size];
  }

  public boolean insert(int value) {
    if (count >= array.length)
      return false;

    int index;

    for (index = 0; index < count; index++)
      if (array[index] >= value)
        break;

    for (int j = count; j > index; j--)
      array[j] = array[j - 1];

    array[index] = value;
    count++;

    return true;
  }

  public boolean remove(int value) {
    int i;
    for (i = 0; i <= count; i++)
      if (array[i] == value)
        break;

    if (i == count)
      return false;

    for (int j = i; j < count - 1; j++)
      array[j] = array[j + 1];

    count--;
    return true;
  }

  public boolean search(int value) {
    for (int i = 0; i < count; i++)
      if (array[i] == value)
        return true;

    return false;
  }

  public boolean equals(SortedArray other) {
    if (this.count != other.count)
      return false;

    for (int i = 0; i < this.count; i++)
      if (this.array[i] != other.array[i])
        return false;

    return true;
  }

  public void display() {
    System.out.print("[");
    for (int i = 0; i < count; i++) {
      System.out.print(array[i]);
      if (i < count - 1)
        System.out.print(", ");
    }
    System.out.print("]");

    System.out.println();
  }
}
