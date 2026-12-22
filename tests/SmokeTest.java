public final class SmokeTest {
    public static void main(String[] args) {
        Shapes.Shape rectangle = new Shapes.Rectangle(3, 4); assert rectangle.area() == 12;
        Shapes.Shape circle = new Shapes.Circle(1); assert Math.abs(circle.area() - Math.PI) < 1e-12;
        try { new Shapes.Rectangle(0, 1); throw new AssertionError("invalid shape accepted"); }
        catch (IllegalArgumentException expected) { }
    }
}
