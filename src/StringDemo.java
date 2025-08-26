public class StringDemo {
    public static void main(String[] args) {
        String a = "Sakthi";
        String b = new String("sakthi");
        System.out.println(a.hashCode());
        System.out.println(b.hashCode());
        Integer c = new Integer(10);
        Integer d = new Integer(10);
        System.out.println(c.hashCode());
        System.out.println(d.hashCode());
    }
}
