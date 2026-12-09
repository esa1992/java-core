package geometric;

public class Rectangle extends Shape {

    private int width;
    private int height;

    public Rectangle (int width, int height) {
        this.height = height;
        this.width = width;
    }

    public double area () {
        return width * height;
    }
}
