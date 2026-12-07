package driver;

public class Car extends Vehicle {

    private int seat;

    public Car(String brand, int seat) {
        super(brand);
        this.seat = seat;
    }

    public int getSeat() {
        return seat;
    }
}
