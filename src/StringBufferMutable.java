public class StringBufferMutable {
    public static void main(String[] args) {
        String a = "Test";
        a.concat("Train");
        StringBuffer d = new StringBuffer("Test");
        d.append("Train");
        d.append(6);
        d.append("flow");
        System.out.println(a);
        System.out.println(d);
    }
}
