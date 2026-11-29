import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class Hello {

    public static void main(String[] args) {

        Account [] accounts = {
                new Account(111545855, 211545855, 1),
                new Account(111545855, 211545855, 0),
                new Account(111545855, 211545855, 0),
                new Account(111545855, 211545855, 1)
        };

/*        for (Account a : accounts) {
            if (a.flag > 0) {
                a.printAccounts(a.accDt);
            } else {
                a.printAccounts(a.accKt);
            }
        }*/

        for (Account a : accounts) {
            a.printAccounts();
        }

        for (Account a : accounts) {
            System.out.println(a.accDt * a.flag + a.accKt * (1 - a.flag));
        }

/*        Student aibek = new Student("Айбек_NEW", 20, 'М');
        Student ulug = new Student("Улугбек", 25, 'M');

        aibek.printInfo();
        ulug.printInfo();
        Student.printUniversity();*/

/*        Student [] students = {
                new Student("Айбек_NEW", 20, 'М', 95),
                new Student("Улугбек", 25, 'M', 98),
                new Student("Улугбек1", 25, 'M', 57),
                new Student("Улугбек2", 25, 'M', 100)
        };

        Student bestStudent = new Student();

        for (Student s : students) {
            s.printInfo();
            if (bestStudent.avgScore < s.avgScore) {

                bestStudent = s;
            }
        }
        bestStudent.printInfo();*/
/*
        Создайте класс Book с полями title, author, pages
        и методом printInfo().
        В Main создайте две книги, заполните поля и выведите информацию.

        Вернитесь к Book.
        Добавьте конструктор с тремя параметрами.
        Перепишите создание двух книг через него.
        Проверьте, что вывод не изменился.
*/
/*        Book book1 = new Book("Война и мир", "Л. Н. Толстой", 1000);
        Book book2 = new Book("Идиот", "Ф. М. Достоевский", 500);

        book1.printInfo();
        book2.printInfo();*/

    }
}