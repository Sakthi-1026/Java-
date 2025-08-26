import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class LinkedHashMapDemo {
    public static void main(String[] args) {
        Map<Integer, Integer> v =new LinkedHashMap<>();
        v.put(100, 20);
        v.put(300, 50);
        v.put(40, 30);
        v.put(10, 30);
        //v.put(null, 50);
        System.out.println(v);
    }
}
