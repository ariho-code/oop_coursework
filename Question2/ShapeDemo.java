public class ShapeDemo {

    // prints area of each shape using the Shape reference
    public static void printAreas(Shape[] shapes) {
        for (Shape shape : shapes) {
            System.out.println(shape.getClass().getSimpleName() + " area = " + shape.getArea());
        }
    }

    public static Shape largest(Shape[] shapes) {
        Shape big = shapes[0];
        for (Shape shape : shapes) {
            if (shape.getArea() > big.getArea()) {
                big = shape;
            }
        }
        return big;
    }

    public static void main(String[] args) {
        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(5);
        shapes[1] = new Rectangle(4, 6);
        shapes[2] = new Triangle(3, 4, 5);

        System.out.println("Areas of all shapes:");
        printAreas(shapes);
        System.out.println();

        Shape big = largest(shapes);
        System.out.println("The biggest shape is: " + big);
        System.out.println();

        // try to make a bad triangle
        try {
            Triangle bad = new Triangle(1, 1, 10);
        } catch (InvalidShapeException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
    }
}
