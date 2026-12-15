package devices;

public class Lamp extends Device{
    public Lamp(boolean state) {
        super(state);
    }

    @Override
    public void test() {
        System.out.println("OK");
    }
}