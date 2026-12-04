package hu.szatomi.vectors;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/**
 * Tests of {@link SimpleVector2D}.
 */
class SimpleVector2DTest {
    private static final double DELTA = 1e-4;

    private final ISimpleVector2D a = ISimpleVector2D.of(3, 4);
    private final ISimpleVector2D b = ISimpleVector2D.of(0, -2);

    /** Coordinates can be read and updated. */
    @Test
    void getsAndSetsCoordinates() {
        assertEquals(3, a.getX());
        assertEquals(4, a.getY());
        a.setX(5);
        a.setY(6);
        assertEquals(ISimpleVector2D.of(5, 6), a);
    }

    /** Arithmetic returns new vectors and leaves the operands unchanged. */
    @Test
    void doesArithmetic() {
        assertEquals(ISimpleVector2D.of(3, 2), a.add(b));
        assertEquals(ISimpleVector2D.of(3, 6), a.subtract(b));
        assertEquals(ISimpleVector2D.of(6, 8), a.multiply(2));
        assertEquals(ISimpleVector2D.of(1.5, 2), a.divide(2));
        assertEquals(ISimpleVector2D.of(-3, -4), a.negate());
        assertEquals(ISimpleVector2D.of(0.6, 0.8), a.normalize());
        assertEquals(ISimpleVector2D.of(3, 4), a);
    }

    /** Length, dot product, argument and angle. */
    @Test
    void calculatesValues() {
        assertEquals(5, a.length(), DELTA);
        assertEquals(-8, a.dot(b), DELTA);
        assertEquals(0.9273, a.arg(), DELTA);
        assertEquals(2.4981, a.angleBetween(b), DELTA);
    }

    /** Unit and zero vectors are detected. */
    @Test
    void detectsUnitAndZeroVectors() {
        assertTrue(a.normalize().isUnitary());
        assertFalse(a.isUnitary());
        assertTrue(ISimpleVector2D.ZERO().isZero());
        assertFalse(a.isZero());
    }

    /** Parallel and perpendicular vectors are detected. */
    @Test
    void detectsParallelAndPerpendicularVectors() {
        assertTrue(a.isParallelTo(a.multiply(-3)));
        assertFalse(a.isParallelTo(b));
        assertTrue(a.isPerpendicularTo(a.perpendicular()));
        assertFalse(a.isPerpendicularTo(b));
        assertEquals(ISimpleVector2D.of(-4, 3), a.perpendicular());
    }

    /** The factory vectors are singletons. */
    @Test
    void providesSingletons() {
        assertSame(ISimpleVector2D.ZERO(), ISimpleVector2D.ZERO());
        assertSame(ISimpleVector2D.I(), ISimpleVector2D.I());
        assertSame(ISimpleVector2D.J(), ISimpleVector2D.J());
        assertEquals(ISimpleVector2D.of(0, 0), ISimpleVector2D.ZERO());
        assertEquals(ISimpleVector2D.of(1, 0), ISimpleVector2D.I());
        assertEquals(ISimpleVector2D.of(0, 1), ISimpleVector2D.J());
    }

    /** equals, hashCode, clone and toString. */
    @Test
    void comparesClonesAndPrints() {
        ISimpleVector2D copy = a.clone();
        assertNotSame(a, copy);
        assertEquals(a, copy);
        assertEquals(a.hashCode(), copy.hashCode());
        assertEquals(31 * Double.hashCode(3) + Double.hashCode(4), a.hashCode());
        assertNotEquals(a, b);
        assertNotEquals(a, null);
        assertEquals(ISimpleVector2D.ZERO(), ISimpleVector2D.ZERO().negate());
        assertEquals("(3.00, 4.00)", a.toString());
    }

    /** Dividing or normalizing a zero vector is rejected. */
    @Test
    void rejectsZeroVectorOperations() {
        ISimpleVector2D zero = ISimpleVector2D.ZERO();
        assertThrows(IllegalArgumentException.class, () -> zero.divide(2));
        assertThrows(IllegalArgumentException.class, zero::normalize);
        assertThrows(IllegalArgumentException.class, () -> a.divide(0));
    }
}
