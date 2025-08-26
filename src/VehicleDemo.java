public class VehicleDemo {
    public static void main(String[] args) {
        Vehicle bus = new Vehicle("blue",8,40,200);
        System.out.println(bus);
        Vehicle car=new Vehicle("red",4,4,180);
        System.out.println(car);
        Vehicle bike=new Vehicle("black",2,2,120);
        System.out.println(bike);
    }
}
