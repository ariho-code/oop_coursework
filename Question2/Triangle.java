public class Triangle extends Shape {
    private double sideA;
    private double sideB;
    private double sideC;

    public Triangle(double sideA, double sideB, double sideC) {
        if (sideA <= 0 || sideB <= 0 || sideC <= 0) {
            throw new InvalidShapeException("All sides must be more than 0");
        }
        // check the triangle inequality
        if (sideA + sideB <= sideC || sideA + sideC <= sideB || sideB + sideC <= sideA) {
            throw new InvalidShapeException("These sides cannot make a triangle");
        }
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
    }

    @Override
    public double getArea() {
        double s = (sideA + sideB + sideC) / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double getPerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new InvalidShapeException("Resize factor must be more than 0");
        }
        sideA = sideA * factor;
        sideB = sideB * factor;
        sideC = sideC * factor;
    }

    @Override
    public String toString() {
        return "Triangle with sides " + sideA + ", " + sideB + ", " + sideC
                + " (area = " + getArea() + ")";
    }
}
