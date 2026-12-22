public final class SmokeTest {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(3, 4); assert rectangle.area() == 12;
        Shape circle = new Circle(1); assert Math.abs(circle.area() - Math.PI) < 1e-12;
        try { new Rectangle(0, 1); throw new AssertionError("invalid shape accepted"); }
        catch (IllegalArgumentException expected) { }
    }
}
