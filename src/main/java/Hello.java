package main.java;

import main.java.university.Product;

public class Hello {

    public static void main(String[] args) {

        Product iphone = new Product("Айфон 18 про макс", 100000, 5);
        Product samsung = new Product("Самсунг", 100001, 6);

        samsung.setTotal(5, samsung.getTotal());

        System.out.println("Количество товаров: " + Product.getCount());

        /*final String s = "Test";

        main.java.university.Student.universityName = "КГТУ";

        main.java.university.Student aibek = new main.java.university.Student();
        System.out.println(aibek.deposit(1000));
        System.out.println("Баланс студента: " + aibek.getBalance());
        System.out.println(aibek.withdraw(1001));
        System.out.println("Баланс студента: " + aibek.getBalance());

        main.java.university.Student ulugbek = new main.java.university.Student();
        System.out.println(ulugbek.universityName);*/


    }
}