import driver.Car;

public class Hello {

    public static void main(String[] args) {

        Car toyota = new Car("Тойота", 5);
        System.out.println(toyota.getBrand());
        System.out.println(toyota.getSeat());

/*        company.Manager ulug = new company.Manager("Улугбек", 12);

        System.out.println(ulug.getName());
        System.out.println(ulug.getSalary());
        System.out.println(ulug.getPercent());

        company.Employee e = new company.Employee("Тест");
        System.out.println(e.getName());
        System.out.println(e.getSalary());*/

    }
}