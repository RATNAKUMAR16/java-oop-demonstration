package io.github.ratnakumar16.oop;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ShapesLibraryTest {
    @Test
    void computesPolymorphicAreasAndPerimeters() {
        Shape rect = new ShapesLibrary.Rectangle(3, 4);
        Shape circle = new ShapesLibrary.Circle(1);
        assertEquals(12.0, rect.area(), 1e-9);
        assertEquals(14.0, rect.perimeter(), 1e-9);
        assertEquals(12.0 + Math.PI, ShapesLibrary.totalArea(List.of(rect, circle)), 1e-9);
        assertEquals(12.0 + Math.PI, ShapesLibrary.totalArea(rect, circle), 1e-9);
    }
}
