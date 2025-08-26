import java.util.ArrayList;
import java.util.List;

public class ListDemo {
    public static void main(String[] args) {
        List l = new ArrayList<>();
        long startTime= System.currentTimeMillis();
        for(long i=0;i<1000000L;i++){
            l.add(4);
        }
        System.out.println(System.currentTimeMillis() - startTime);
    }
}
