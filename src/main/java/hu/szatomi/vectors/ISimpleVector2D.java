package hu.szatomi.vectors;

/**
 * Interface representing a simple 2D vector with basic operations.
 *
 * @author Zsolt Harmath
 * @since 2026-12-04
 */
public interface ISimpleVector2D {
    /**
     * Returns the x-coordinate of the vector.
     *
     * @return the x-coordinate
     */
    double getX();

    /**
     * Returns the y-coordinate of the vector.
     *
     * @return the y-coordinate
     */
    double getY();

    /**
     * Sets the x-coordinate of the vector.
     *
     * @param x the new x-coordinate
     */
    void setX(double x);

    /**
     * Sets the y-coordinate of the vector.
     *
     * @param y the new y-coordinate
     */
    void setY(double y);

    /**
     * Returns the hash code of the vector.
     * hashCode() returns an integer that allows Java collections to narrow a search.
     * If equals() is true, both objects must have the same hashCode().
     * Equal hash codes do not necessarily mean that objects are equal.
     *
     * @return the hash code
     *
     * @implSpec The hash code is computed as 31 times the hash code of the x-coordinate plus the hash code of the y-coordinate.
     * @implNote int result = Double.hashCode(getX()); result = 31 * result + Double.hashCode(getY());
     */
    int hashCode();

    /**
     * Checks if this vector is equal to another vector.
     *
     * @param other the other vector
     * @return true if the vectors are equal, false otherwise
     */
    boolean equals(Object other);

    /**
     * Returns a string representation of the vector.
     *
     * @return a string representation of the vector
     */
    String toString();

    /**
     * Returns the length (magnitude) of the vector.
     *
     * @return the length of the vector
     */
    double length();

    /**
     * Adds this vector to another vector and returns the result as a new vector.
     *
     * @param other the other vector
     * @return the sum of the two vectors
     */
    ISimpleVector2D add(ISimpleVector2D other);

    /**
     * Subtracts another vector from this vector and returns the result as a new vector.
     *
     * @param other the other vector
     * @return the difference of the two vectors
     */
    ISimpleVector2D subtract(ISimpleVector2D other);

    /**
     * Multiplies this vector by a scalar and returns the result as a new vector.
     *
     * @param scalar the scalar value
     * @return the scaled vector
     */
    ISimpleVector2D multiply(double scalar);

    /**
     * Divides this vector by a scalar and returns the result as a new vector.
     *
     * @param scalar the scalar value
     * @return the divided vector
     */
    ISimpleVector2D divide(double scalar);

    /**
     * Negates this vector and returns the result as a new vector.
     *
     * @return the negated vector
     */
    ISimpleVector2D negate();

    /**
     * Normalizes this vector (makes it a unit vector) and returns the result as a new vector.
     *
     * @return the normalized vector
     */
    ISimpleVector2D normalize();

    /**
     * Computes the dot product (or scalar product) of this vector and another vector.
     *
     * @param other the other vector
     * @return the dot product
     */
    double dot(ISimpleVector2D other);

    /**
     * Computes the argument (angle with the positive x-axis) of this vector in radians.
     *
     * @return the argument of the vector
     */
    double arg();

    /**
     * Computes the angle between this vector and another vector in radians.
     *
     * @param other the other vector
     * @return the angle between the two vectors
     */
    double angleBetween(ISimpleVector2D other);

    /**
     * Checks if this vector is a unit vector (length of 1).
     *
     * @return true if the vector is unitary, false otherwise
     */
    boolean isUnitary();

    /**
     * Checks if this vector is a zero vector (length of 0).
     *
     * @return true if the vector is zero, false otherwise
     */
    boolean isZero();

    /**
     * Checks if this vector is parallel to another vector.
     *
     * @param other the other vector
     * @return true if the vectors are parallel, false otherwise
     */
    boolean isParallelTo(ISimpleVector2D other);

    /**
     * Checks if this vector is perpendicular to another vector.
     * (when the angle between them is 90°)
     *
     * @param other the other vector
     * @return true if the vectors are perpendicular, false otherwise
     */
    boolean isPerpendicularTo(ISimpleVector2D other);

    /**
     * Creates a clone of this vector.
     *
     * @return a new vector that is a clone of this vector
     */
    ISimpleVector2D clone();

    /**
     * Creates a vector that is perpendicular to this vector.
     *
     * @return a new vector that is perpendicular to this vector
     */
    ISimpleVector2D perpendicular();

    /**
     * Factory method to create a new vector instance with the specified x and y coordinates.
     *
     * @param x the x-coordinate
     * @param y the y-coordinate
     * @return a new vector instance
     * @implNote Then you can use the factory method to create a new vector instance with the specified x and y coordinates like .of(3, 4) to create a vector (3, 4).
     */
    static ISimpleVector2D of(double x, double y) {
        return new SimpleVector2D(x, y);
    }

    /**
     * Returns a singleton instance of the zero vector (0, 0).
     *
     * @return the zero vector
     */
    static ISimpleVector2D ZERO() {
        return SimpleVector2D.ZERO_VECTOR;
    }

    /**
     * Returns a singleton instance of the i unit vector (1, 0).
     *
     * @return the unit vector
     */
    static ISimpleVector2D I() {
        return SimpleVector2D.I_VECTOR;
    }

    /**
     * Returns a singleton instance of the j unit vector (0, 1).
     *
     * @return the unit vector
     */
    static ISimpleVector2D J() {
        return SimpleVector2D.J_VECTOR;
    }
}
