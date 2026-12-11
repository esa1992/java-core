package driver;

public class Car extends Transport {

    public Car(double speed) {
        super(speed);
    }

    @Override
    public void move() {
        System.out.println("Скорость: " + getSpeed());
    }
}
