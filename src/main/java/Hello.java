import company.Employee;
import company.EmployeeNameException;
import order.TicketOffice;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

public class Hello {

    public static void main(String[] args) {

/*        try {
            Files.readString(Path.of("test.txt"));
        } catch (IOException e) {
            System.out.println();
        }*/


/*        Employee e = null;

        try {
            e = new Employee("   ");
            System.out.println(e.getName());
        } catch (EmployeeNameException ex) {
            System.out.println(ex.getMessage());
        }*/

  /*      TicketOffice t1 = new TicketOffice(5);
        System.out.println("Количество забронированных мест: " + t1.getSeatBlocked());

        t1.book(2);

        System.out.println("Количество забронированных мест: " + t1.getSeatBlocked());

        try {
            t1.book(4);
        } catch (Exception e) {
            System.out.println("Бронирование не удалось: " + e.getMessage());
        }

        System.out.println("Количество забронированных мест: " + t1.getSeatBlocked());
*/

        //System.out.println(new File("students.txt").getAbsolutePath());

        String fileName = "students.txt";
        Scanner scanner = null;
        try {
            scanner = new Scanner(new File(fileName));

            while (scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }

        } catch (FileNotFoundException e) {
            System.out.println("Файл с именем " + fileName + " не найден!");
        }
    }
}