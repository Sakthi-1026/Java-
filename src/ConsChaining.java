public class ConsChaining {
    private int age;
    private String name;

    public ConsChaining(){
        this(5);
        System.out.println("calling default");

    }
    public ConsChaining(int age){
        this("test");
        System.out.println("calling parameter constructor with age");

    }
    public ConsChaining(String name){
        System.out.println("calling parameter costructor with name");

    }
}
