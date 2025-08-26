public class Suv extends CarAbstract{
    @Override
    public String getModel() {
        return "300 series";
    }

    @Override
    public int noofwheels() {
        return 4;
    }
    public String getcolour(){
        return "red";
    }
    /*public Suv(){
        System.out.println("i am Suv");
    }*/

    @Override
    public int stearingType() {
        return 4;
    }
}
