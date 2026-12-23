package io.github.ratnakumar16.oop;

public interface Shape {
    double area();
    double perimeter();
    default String summary() {
        return String.format("%s(area=%.2f, perimeter=%.2f)", getClass().getSimpleName(), area(), perimeter());
    }
}
