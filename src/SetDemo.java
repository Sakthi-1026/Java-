import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetDemo {
    public static void main(String[] args) {
        List<Integer> a=new ArrayList<>();
        a.add(15);
        a.add(15);
        System.out.println(a);

        Set<Integer> b=new HashSet<>();
        System.out.println(b.add(12));
        System.out.println(b.add(12));
        b.add(null);
        System.out.println(b);
    }
}
