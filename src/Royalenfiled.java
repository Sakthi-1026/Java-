public class Royalenfiled extends BikeAbstract{
    @Override
    public String model() {
        return "BS6";
    }

    @Override
    public int noofwheels() {
        return 2;
    }
    public String colour(){
        return"red";
    }
    public Royalenfiled(){
        System.out.println("i am the Royalenfiled Abstract");
    }
}
