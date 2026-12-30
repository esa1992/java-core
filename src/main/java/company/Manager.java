package company;

public class Manager  {

    private int percent;

    public Manager(String name, int percent) {

        this.percent = percent;
    }

    public int getSalary () {
        return 50000;
    }

    public int getPercent () {
        return percent;
    }
}
