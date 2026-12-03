package main.java.university;

public class Product {
    String name;
    double cost;
    private int total;
    private static int count;

    public static int getCount() {
        return count;
    }

    public Product(String name, double cost, int total) {
        this.name = name;
        this.cost = cost;
        this.total = total;
        count += total;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total, int oldTotal) {
        count = count - oldTotal + total;
        this.total = total;
    }

}
