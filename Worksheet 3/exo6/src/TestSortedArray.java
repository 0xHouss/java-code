public class TestSortedArray {
  public static void main(String[] args) {
    SortedArray sa = new SortedArray(10);
    sa.insert(5);
    sa.insert(2);
    sa.insert(8);
    sa.insert(1);
    sa.display();

    sa.remove(2);
    sa.display();

    System.out.println("Search 5: " + sa.search(5));
    System.out.println("Search 2: " + sa.search(2));

    SortedArray sb = new SortedArray(10);
    sb.insert(1);
    sb.insert(5);
    sb.insert(8);

    System.out.println("sa equals sb: " + sa.equals(sb));
  }
}
