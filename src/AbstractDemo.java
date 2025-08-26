public class AbstractDemo {
    public static void main(String[] args) {
        Suv v = new Suv();
        System.out.println(v.getModel());
        System.out.println(v.noofwheels());
        System.out.println(v.engineType());
        System.out.println(v.stearingType());
       Xuv b = new Xuv();
        System.out.println(b.getModel());
        System.out.println(b.noofwheels());
        System.out.println(b.engineType());
        System.out.println(b.stearingType());
    }
}
