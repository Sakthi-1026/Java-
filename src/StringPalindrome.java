public class StringPalindrome {
    public static void main(String[] args) {
        StringBuffer a = new StringBuffer("Test");
        a.append("\n");
        a.append("MOM");
        a.insert(3,"sakthi");
        System.out.println(a);
        a.setLength(0);
        System.out.println(a);
        System.out.println(a.length());
        System.out.println(a.capacity());
    }
}
