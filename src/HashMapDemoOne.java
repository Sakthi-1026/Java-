import java.util.HashMap;
import java.util.Map;

public class HashMapDemoOne {
    public static void main(String[] args) {
        Map<Integer,Integer> b = new HashMap<>();
        b.put(200,100);
        b.put(300,900);
        b.put(500,600);
        b.clear();
        System.out.println(b);
    }
}
