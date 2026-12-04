package hu.szatomi.vectors;

import java.util.Locale;

/**
 * Mutable implementation of a 2D vector.
 */
public class SimpleVector2D implements ISimpleVector2D {
    static final ISimpleVector2D ZERO_VECTOR = new SimpleVector2D(0, 0);
    static final ISimpleVector2D I_VECTOR = new SimpleVector2D(1, 0);
    static final ISimpleVector2D J_VECTOR = new SimpleVector2D(0, 1);

    private static final double EPSILON = 1e-9;

    private double x;
    private double y;

    /**
     * Creates a vector with the given coordinates.
     *
     * @param x the x-coordinate
     * @param y the y-coordinate
     */
    public SimpleVector2D(double x, double y) {
        setX(x);
        setY(y);
    }

    /** {@inheritDoc} */
    @Override
    public double getX() {
        return x;
    }

    /** {@inheritDoc} */
    @Override
    public double getY() {
        return y;
    }

    /** {@inheritDoc} */
    @Override
    public void setX(double x) {
        this.x = x + 0.0;
    }

    /** {@inheritDoc} */
    @Override
    public void setY(double y) {
        this.y = y + 0.0;
    }

    /** {@inheritDoc} */
    @Override
    public double length() {
        return Math.hypot(x, y);
    }

    /** {@inheritDoc} */
    @Override
    public ISimpleVector2D add(ISimpleVector2D other) {
        return new SimpleVector2D(x + other.getX(), y + other.getY());
    }

    /** {@inheritDoc} */
    @Override
    public ISimpleVector2D subtract(ISimpleVector2D other) {
        return new SimpleVector2D(x - other.getX(), y - other.getY());
    }

    /** {@inheritDoc} */
    @Override
    public ISimpleVector2D multiply(double scalar) {
        return new SimpleVector2D(x * scalar, y * scalar);
    }

    /**
     * {@inheritDoc}
     *
     * @throws IllegalArgumentException if this is a zero vector or the scalar is zero
     */
    @Override
    public ISimpleVector2D divide(double scalar) {
        if (isZero()) {
            throw new IllegalArgumentException("A zero vector cannot be divided");
        }
        if (scalar == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return new SimpleVector2D(x / scalar, y / scalar);
    }

    /** {@inheritDoc} */
    @Override
    public ISimpleVector2D negate() {
        return new SimpleVector2D(-x, -y);
    }

    /**
     * {@inheritDoc}
     *
     * @throws IllegalArgumentException if this is a zero vector
     */
    @Override
    public ISimpleVector2D normalize() {
        if (isZero()) {
            throw new IllegalArgumentException("A zero vector cannot be normalized");
        }
        return divide(length());
    }

    /** {@inheritDoc} */
    @Override
    public double dot(ISimpleVector2D other) {
        return x * other.getX() + y * other.getY();
    }

    /** {@inheritDoc} */
    @Override
    public double arg() {
        return Math.atan2(y, x);
    }

    /** {@inheritDoc} */
    @Override
    public double angleBetween(ISimpleVector2D other) {
        double cosine = dot(other) / (length() * other.length());
        return Math.acos(Math.max(-1, Math.min(1, cosine)));
    }

    /** {@inheritDoc} */
    @Override
    public boolean isUnitary() {
        return Math.abs(length() - 1) < EPSILON;
    }

    /** {@inheritDoc} */
    @Override
    public boolean isZero() {
        return length() < EPSILON;
    }

    /** {@inheritDoc} */
    @Override
    public boolean isParallelTo(ISimpleVector2D other) {
        return Math.abs(x * other.getY() - y * other.getX()) < EPSILON;
    }

    /** {@inheritDoc} */
    @Override
    public boolean isPerpendicularTo(ISimpleVector2D other) {
        return Math.abs(dot(other)) < EPSILON;
    }

    /** {@inheritDoc} */
    @Override
    public ISimpleVector2D clone() {
        return new SimpleVector2D(x, y);
    }

    /** {@inheritDoc} */
    @Override
    public ISimpleVector2D perpendicular() {
        return new SimpleVector2D(-y, x);
    }

    /** {@inheritDoc} */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ISimpleVector2D vector)) {
            return false;
        }
        return Double.compare(x, vector.getX()) == 0 && Double.compare(y, vector.getY()) == 0;
    }

    /** {@inheritDoc} */
    @Override
    public int hashCode() {
        int result = Double.hashCode(getX());
        result = 31 * result + Double.hashCode(getY());
        return result;
    }

    /** {@inheritDoc} */
    @Override
    public String toString() {
        return String.format(Locale.US, "(%.2f, %.2f)", x, y);
    }
}
