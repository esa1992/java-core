package company;

import java.io.IOException;

public class Employee {
    private String name;

    public Employee(String name) throws EmployeeNameException {
        if (name.isEmpty() || name.isBlank()){
            throw new EmployeeNameException("Имя не может быть пустое");
        }
    }

    public String getName () {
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