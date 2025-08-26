public class Ac implements AcRemote {

    @Override
    public void setTemp() {
        System.out.println(23);
    }

    @Override
    public void on() {
        System.out.println(1);

    }

    @Override
    public void off() {
        System.out.println(0);

    }
}
