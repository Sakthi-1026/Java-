public  class Splender extends BikeAbstract {
    @Override
    public String model() {
        return "BS6";
    }

    @Override
    public int noofwheels() {
        return 2;
    }
    public Splender(){
        System.out.println("i am the Splender Abstract");
    }
}

