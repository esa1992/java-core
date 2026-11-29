public class Student {
    String name;
    int age;
    char gender;
    static String universityName;
    int avgScore;

    Student () {}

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
