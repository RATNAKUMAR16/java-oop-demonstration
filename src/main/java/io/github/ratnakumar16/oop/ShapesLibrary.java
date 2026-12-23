package io.github.ratnakumar16.oop;

import java.util.List;

public final class ShapesLibrary {
    public record Rectangle(double width, double height) implements Shape {
        public Rectangle {
            if (!Double.isFinite(width) || !Double.isFinite(height) || width <= 0 || height <= 0)
                throw new IllegalArgumentException("Dimensions must be positive");
        }
        @Override public double area() { return width * height; }
        @Override public double perimeter() { return 2 * (width + height); }
    }

    public record Circle(double radius) implements Shape {
        public Circle {
            if (!Double.isFinite(radius) || radius <= 0) throw new IllegalArgumentException("Radius must be positive");
        }
        @Override public double area() { return Math.PI * radius * radius; }
        @Override public double perimeter() { return 2 * Math.PI * radius; }
    }

    public static double totalArea(List<? extends Shape> shapes) {
        return shapes.stream().mapToDouble(Shape::area).sum();
    }

    public static double totalArea(Shape a, Shape b) {
        return a.area() + b.area();
    }
}
