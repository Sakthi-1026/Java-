public class Car {
    private int noOfTyers;
    private String noOfSeats;
    private int noOfFuelcapacity;
    private int noOfKMtravelled;

    public void travel(){
        System.out.println("Travelling to");
    }

    public int economy(){
        return noOfKMtravelled/noOfFuelcapacity;
    }
}
