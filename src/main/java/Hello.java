import companyNotification.*;
import driver.Car;
import driver.Transport;
import payment.CardPayment;
import payment.PaymentMethod;
import payment.QRPayment;
//import geometric.*;

public class Hello {

    public static void main(String[] args) {

        PaymentMethod [] paymentMethods = {
                new CardPayment(),
                new CardPayment(),
                new QRPayment()
        };

        for (PaymentMethod p : paymentMethods) {
            p.pay(1500);
        }


        /*NotificationInterface sms = new SMS();
        NotificationInterface email = new Email();
        NotificationInterface push = new PUSH();

        NotificationInterface [] notificationInterfaces = {sms, email, push};

        for (NotificationInterface n : notificationInterfaces) {
            n.send("Привет");
        }*/

    /*    Transport [] transports = {
                new Car(60),
                new Car(55)
        };

        for (Transport t : transports) {
            t.move();
        }*/

/*        geometric.Shape c = new Circle("Серый", 5);

        System.out.println(c.area());

        geometric.Shape [] shapes = {
                new Circle("Красный", 4),
                new Circle("Зеленый", 2)
        };*/
    }
}