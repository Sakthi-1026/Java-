public class ConstructorDemo {
    public static void main(String[] args) {
        ConstructorDemo d=new ConstructorDemo();
        System.out.println(d.hashCode());
        ConstructorDemo d1=new ConstructorDemo();
        System.out.println(d1.hashCode());

    }
}
