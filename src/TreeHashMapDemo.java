import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class TreeHashMapDemo {
    public static void main(String[] args) {
        Map<Integer, Integer> a =new TreeMap<>();
        a.put(500, 20);
        a.put(400, 50);
        a.put(300, 30);
        a.put(200, 30);
        a.put(100,40);
        a.remove(100,40);
        System.out.println(a);
    }
}
