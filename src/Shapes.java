public final class Shapes {
    private Shapes() { }

    public abstract static class Shape {
        public abstract double area();
    }

    public static final class Rectangle extends Shape {
        private final double width, height;
        public Rectangle(double width, double height) {
            if (!Double.isFinite(width) || !Double.isFinite(height) || width <= 0 || height <= 0) throw new IllegalArgumentException("dimensions must be finite and positive");
            this.width = width; this.height = height;
        }
        @Override public double area() { return width * height; }
    }

    public static final class Circle extends Shape {
        private final double radius;
        public Circle(double radius) { if (!Double.isFinite(radius) || radius <= 0) throw new IllegalArgumentException("radius must be positive"); this.radius = radius; }
        @Override public double area() { return Math.PI * radius * radius; }
    }

    public static void main(String[] args) {
        Shape[] shapes = {new Rectangle(3, 4), new Circle(1)};
        for (Shape shape : shapes) System.out.println(shape.getClass().getSimpleName() + " area=" + shape.area());
    }
}
