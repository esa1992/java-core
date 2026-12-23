import company.Manager;
import company.User;
import companyNotification.*;
import devices.*;
import driver.Car;
import driver.Transport;
import payment.CardPayment;
import payment.PaymentMethod;
import payment.QRPayment;

import java.sql.SQLOutput;
import java.util.Objects;
//import geometric.*;

public class Hello {

    public static void main(String[] args) {

        /*int i = 5;
        int j = 5;

        System.out.println(i == j);

        String a = new String("Java");
        String b = new String("Java");
        String c = a;

        System.out.println(a == b);

        System.out.println(a == c);

        System.out.println(a.equals(b));

        a = null;

        //System.out.println(a.equals(b));
        System.out.println(b.equals(a));
        System.out.println(Objects.equals(a, b));

        class Ticket {
        }

        Ticket t1 = new Ticket();
        Ticket t2 = new Ticket();
        System.out.println(t1.equals(t2));


        // Null-safe сравнение:
        System.out.println(Objects.equals(t1, t2));
        System.out.println(Objects.equals(null, null));*/


        User u1 = new User(1, "Test");
        User u2 = new User(2, "Test");

        System.out.println(u1.equals(u2));

        System.out.println(Objects.hash("OK"));
        System.out.println(u1.hashCode());
        System.out.println(u2.hashCode());



    }
}