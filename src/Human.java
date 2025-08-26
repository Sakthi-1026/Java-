public class Human {
    private String name;
    private int age;
    private String city;

    public Human(String name,int age,String city){
        this.name=name;
        this.age=age;
        this.city=city;
    }
    public Human(Human obj){
        this.name = "bhuvi";
        this.age = obj.age;
        this.city=obj.city;
    }
}
