public class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        if (radius <= 0) {
            throw new InvalidShapeException("Radius must be more than 0");
        }
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be more than 0");
        }
        radius = radius * factor;
    }

    @Override
    public String toString() {
        return "Circle with radius " + radius + " (area = " + getArea() + ")";
    }
}
