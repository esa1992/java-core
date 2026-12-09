import company.Developer;
import company.Employee;
import company.Manager;
import companyNotification.Email;
import companyNotification.Notification;
import companyNotification.PUSH;
import companyNotification.SMS;
import driver.Car;
import geometric.*;

public class Hello {

    public static void main(String[] args) {

        Notification [] notifications = {
                new SMS(),
                new Email(),
                new PUSH()
        };

        for (Notification n : notifications) {
            n.senText("Акция!");
        }




        /*        Shape[] shapes = {
                new Circle(2),
                new Rectangle(3, 4)
        };

        for (Shape s : shapes) {
            System.out.println(s.area());
        }*/
/*
        Employee r = new Employee("Тест");
        System.out.println(r.getSalary());

        Manager m = new Manager("Тест2", 5);
        System.out.println(m.getSalary());

        System.out.println(r.getSalary());
        Employee e1 = new Manager("Тест3", 10);
        System.out.println(e1.getSalary());

        Employee e2 = new Developer("Тест4");
        System.out.println(e2.getSalary());

        Employee [] eArray =
                { new Manager("Тест5", 6),
                  new Developer("Тест6")};

        for (Employee e5 : eArray ){
            System.out.println(e5.getSalary());
        }*/


    }
}