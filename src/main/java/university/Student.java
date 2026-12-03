package main.java.university;

public class Student {

    String name;
    int age;
    char gender;
    static String universityName;
    int avgScore;
    private double balance;

    public double getBalance() {
        return balance;
    }

    public boolean deposit (double amount) {
        boolean result = false;

        if (amount > 0) {
            this.balance += amount;
            result = true;
        }

        return result;
    }

    public boolean withdraw (double amount) {
        if (amount <= this.balance) {
            this.balance -= amount;
            return true;
        }
        return false;
    }



    Student(char gender, int avgScore) {
        this.gender = gender;
        this.avgScore = avgScore;
    }

    Student () {


    }

    Student (String name, int age, char gender, int avgScore) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.avgScore = avgScore;
    }

    void printInfo () {
        System.out.println("Информацию по студенту: Имя: " + name + ", Возраст: "
                + age + ", Пол: " + gender + ", Средний бал: " + avgScore);
    }

    static void printUniversity () {
        universityName = "БГУ";
        System.out.println(universityName);
    }
}
