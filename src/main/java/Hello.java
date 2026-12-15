import companyNotification.*;
import devices.*;
import driver.Bmw;
import driver.Car;
import driver.Transport;
import payment.CardPayment;
import payment.PaymentMethod;
import payment.QRPayment;
//import geometric.*;

public class Hello {

    public static void main(String[] args) {

        Device lamp = new Lamp(false);
        Device television = new Television(false);
        Device airConditioner = new AirConditioner(false);

        Device [] devices = {lamp, television, airConditioner};

        SmartHome.allState(devices);

        lamp.turnOn();

        SmartHome.allState(devices);

        SmartHome.allOn(devices);

        SmartHome.allState(devices);
    }
}