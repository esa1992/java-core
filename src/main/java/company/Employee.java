package company;

public class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName () {
        System.out.println("1");
        return name;
    }

    public String getName (int i) {
        System.out.println("2");
        return name;
    }

    public String getName (int i, boolean b) {
        System.out.println("3");
        return name;
    }

    public int getSalary () {
        return 30000;
    }
}