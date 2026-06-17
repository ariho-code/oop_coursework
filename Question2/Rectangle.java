public class Rectangle extends Shape {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        if (width <= 0 || height <= 0) {
            throw new InvalidShapeException("Width and height must be more than 0");
        }
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be more than 0");
        }
        width = width * factor;
        height = height * factor;
    }

    @Override
    public String toString() {
        return "Rectangle " + width + " by " + height + " (area = " + getArea() + ")";
    }
}
