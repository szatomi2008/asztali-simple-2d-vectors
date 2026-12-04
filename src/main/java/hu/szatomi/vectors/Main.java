package hu.szatomi.vectors;

import java.util.Locale;
import java.util.Scanner;

/**
 * Command-line demonstration of the 2D vector.
 */
public class Main {
    /**
     * Reads two vectors and prints the results of the operations on them.
     *
     * @param args not used
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ISimpleVector2D a = readVector(scanner, "A");
        ISimpleVector2D b = readVector(scanner, "B");

        System.out.println("A + B = " + a.add(b));
        System.out.println("A - B = " + a.subtract(b));
        System.out.println("2.00 * A = " + a.multiply(2));
        System.out.printf(Locale.US, "A dot B = %.2f%n", a.dot(b));
        System.out.printf(Locale.US, "A length = %.2f%n", a.length());
        System.out.printf(Locale.US, "arg A = %.4f%n", a.arg());
        System.out.println("Perpendicular to A = " + a.perpendicular());
        System.out.println("A unit = " + (a.isZero() ? "undefined" : a.normalize()));
        System.out.println("Parallel = " + a.isParallelTo(b));
        System.out.println("Perpendicular = " + a.isPerpendicularTo(b));
        System.out.printf(Locale.US, "Angle between = %.4f%n", a.angleBetween(b));
    }

    /**
     * Reads a vector given as "x, y".
     *
     * @param scanner the input to read from
     * @param name the name of the vector shown in the prompt
     * @return the vector that was read
     */
    private static ISimpleVector2D readVector(Scanner scanner, String name) {
        while (true) {
            System.out.print(name + " = ");
            String[] parts = scanner.nextLine().split(",");
            try {
                if (parts.length == 2) {
                    return ISimpleVector2D.of(Double.parseDouble(parts[0]), Double.parseDouble(parts[1]));
                }
            } catch (NumberFormatException e) {
                System.out.println("Not a number.");
            }
            System.out.println("Expected format: x, y");
        }
    }
}
