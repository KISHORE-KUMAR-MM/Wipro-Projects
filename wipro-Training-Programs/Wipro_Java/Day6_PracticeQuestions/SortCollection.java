import java.util.*;
public class SortCollection {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ArrayList<Integer> a = new ArrayList<>();
        while (s.hasNextInt()) a.add(s.nextInt());
        System.out.println("List before sort: " + a);
        Collections.sort(a);
        System.out.println("List after sort: " + a);
    }
}
