public class Vehicle {
    private String color;
    private int noOfWheels;
    private int seatingCapacity;
    private int maxSpeed;
    private String engineType="BS6";

    public Vehicle(String color,int noOfWheels,int seatingCapacity,int maxSpeed){
        this.color=color;
        this.noOfWheels=noOfWheels;
        this.seatingCapacity=seatingCapacity;
        this.maxSpeed=maxSpeed;
    }
}
