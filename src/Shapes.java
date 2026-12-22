abstract class Shape {
    abstract double area();
}

final class Rectangle extends Shape {
    private final double width, height;
    Rectangle(double width, double height) {
        if (!Double.isFinite(width) || !Double.isFinite(height) || width <= 0 || height <= 0) throw new IllegalArgumentException("dimensions must be finite and positive");
        this.width = width; this.height = height;
    }
    @Override double area() { return width * height; }
}

final class Circle extends Shape {
    private final double radius;
    Circle(double radius) { if (!Double.isFinite(radius) || radius <= 0) throw new IllegalArgumentException("radius must be positive"); this.radius = radius; }
    @Override double area() { return Math.PI * radius * radius; }
}

public final class Shapes {
    private Shapes() { }
    public static void main(String[] args) {
        Shape[] shapes = {new Rectangle(3, 4), new Circle(1)};
        for (Shape shape : shapes) System.out.println(shape.getClass().getSimpleName() + " area=" + shape.area());
    }
}
