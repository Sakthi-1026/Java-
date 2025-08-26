public class Xuv extends CarAbstract{
    @Override
    public String getModel() {
        return "400 series";
    }

    @Override
    public int noofwheels() {
        return 4;
    }
    public int seatType(){
        return 8;
    }
    /*public Xuv(){
        System.out.println("i am Xuv");
    }*/

    @Override
    public int stearingType() {
        return 5;
    }
}
