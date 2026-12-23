package devices;

sealed interface SmartDevices permits Device {

    public void turnOn();
    public void turnOff();
    public boolean isOn();
    public void test();

    default void preview() {
        log();
    }

    static boolean valid(int n) {
        return false;
    }

    private void log() {
        System.out.println("Preview");
    }

}