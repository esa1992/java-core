package devices;

public class SmartHome {

    public static void allOn (Device [] devices){
        for (Device d : devices) {
            d.turnOn();
        }
    }

    public static void allOff (Device [] devices){
        for (Device d : devices) {
            d.turnOff();
        }
    }

    public static void allState(Device[] devices){
        for (Device d : devices) {
            System.out.println(d.isOn());
        }
        System.out.println("--------------------------------");
    }


}
