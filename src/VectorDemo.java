import java.util.Vector;

public class VectorDemo {
    public static void main(String[] args) {
        Vector v=new Vector();
        long startTime= System.currentTimeMillis();
        for(long i=0L;i<1000000L;i++)
        {
            v.add(4);
        }
        System.out.println(System.currentTimeMillis() - startTime);
    }
}
