import java.util.*;

public class HashMapRemove {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        HashMap<Integer, String> map = new HashMap<>();
        for (int i = 1; i <= 4; i++) {
            map.put(i, s.next());
        }
        int keyToRemove = s.nextInt();
        System.out.println("Mappings of HashMap are : " + map);
        map.remove(keyToRemove);
        System.out.println("Mappings after removal are : " + map);
    }
}
