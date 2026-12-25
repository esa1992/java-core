import order.OrderStatus;

import java.util.Scanner;

public class Hello {

    public static void main(String[] args) {/*
        System.out.println(OrderStatus.NEW.canMoveTo(OrderStatus.PAID));
        System.out.println(OrderStatus.NEW.canMoveTo(OrderStatus.SHIPPED));
        System.out.println(OrderStatus.PAID.canMoveTo(OrderStatus.SHIPPED));
        System.out.println(OrderStatus.SHIPPED.canMoveTo(OrderStatus.NEW));
        System.out.println(OrderStatus.NEW.canMoveTo(null));
   */
        /*record Point(int x, int y) { }

        Point p1 = new Point(3, 5);
        Point p2 = new Point(3, 5);

        System.out.println(p1.x());
        System.out.println(p1.equals(p2));
        System.out.println(p1);
        throw new IllegalArgumentException("name");*/

        /*record Money(long minorUnits, String currency) {
            Money {
                if (minorUnits < 0) {
                        throw new IllegalArgumentException("minorUnits");
                }
                if (currency == null || currency.isBlank()) {
                    throw new IllegalArgumentException("currency");
                }
            }
        }
        Money kgs1 = new Money(1500, "KGS");
        Money kgs2 = new Money(1500, "KGS");
        Money usd = new Money(1500, "USD");
        System.out.println(kgs1.minorUnits);
        System.out.println(kgs1.equals(kgs2));
        System.out.println(kgs1.equals(usd));
        System.out.println(kgs1);

        try {
            Money kgs3 = new Money(-1000, "KGS");
        } catch (IllegalArgumentException i) {
            System.out.println("Произошла ошибка: " + i.getMessage());
        }

        System.out.println("Продолжение");
        System.out.println("Продолжение");
        System.out.println("Продолжение");*/

/*        String input = "двадцать";
        try {
            int age = Integer.parseInt(input);
            System.out.println(age);
        } catch (ArithmeticException e) {
            System.out.println("Введите число");
        }
        System.out.println("Продолжаем");*/

        Scanner scanner = new Scanner(System.in);

        String choice;
        int a = 0;
        int b = 0;
        int result = 0;

        do {
            System.out.print("'+' - Сложить, " +
                    "'-' - Отнять, '*' — Умножить, '/' — Разделить, '0' - выход. Выберете оператор:");
            choice = scanner.nextLine();

            if (!"0".equals(choice)){
                try {

                    System.out.print("Введите первое число: ");
                    a = Integer.parseInt(scanner.nextLine());

                    System.out.print("Введите второе число: ");
                    b = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException n) {
                    System.out.println("----------------- Ошибка ввода данных, введите ЧИСЛО!");
                    continue;
                }

                try {
                    result = switch (choice) {
                        case "+" -> a + b;
                        case "-" -> a - b;
                        case "*" -> a * b;
                        case "/" -> a / b;
                        default -> 0;
                    };
                } catch (ArithmeticException ar) {
                    System.out.println("----------------- Ошибка ввода данных, деление на 0 запрещено!");
                    continue;
                }

                System.out.println("Результат выполнения: " + result);
            }
        } while (!"0".equals(choice));
    }
}