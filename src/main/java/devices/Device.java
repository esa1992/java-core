package devices;

public non-sealed class Device implements SmartDevices {
    private boolean state;

    Device(boolean state) {
        this.state = state;
    }

    @Override
    public void turnOn() {
        state = true;
    }

    @Override
    public void turnOff() {
        state = false;
    }

    @Override
    public boolean isOn() {
        return state;
    }

    @Override
    public void test() {

    }
}