package company;

public class Manager extends Employee {

    private int percent;

    public Manager(String name, int percent) {
        super(name);
        this.percent = percent;
    }

    public int getSalary () {
        return 50000;
    }

    public int getPercent () {
        return percent;
    }
}
