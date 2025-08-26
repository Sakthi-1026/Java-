public class StringBufferDemo {
        public static void main(String[] args) {
            StringBuffer a = new StringBuffer();
            System.out.println(a);
            System.out.println(a.capacity());
            a.append("Sakthi Krishna thirumal thenmozhi kaviya");
            System.out.println(a.capacity());
        }

}
