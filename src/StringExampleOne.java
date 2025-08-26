import java.util.Locale;

public class StringExampleOne {
    public static void main(String[] args) {
        String a ="bhuvi";
        System.out.println(a.hashCode());
        String b ="test";
        a=a.concat(b);
        int length = a.length();
        System.out.println(length);
        System.out.println(a.hashCode());
        System.out.println(a);
    }

}
