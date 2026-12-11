package hu.szatomi.vectors;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

/**
 * A drawable 2D vector that can be displayed on a JavaFX Canvas.
 *
 * Extends SimpleVector2D with visual properties.
 *
 * @author Zsolt Harmath
 * @since 2026-12-07
 */
public class DrawableVector2D extends SimpleVector2D {

    private Color color;
    private String label;

    /**
     * Creates a drawable vector.
     *
     * @param x x-coordinate
     * @param y y-coordinate
     * @param color vector color
     * @param label vector label
     */
    public DrawableVector2D(
            double x,
            double y,
            Color color,
            String label) {

        super(x, y);
        this.color = color;
        this.label = label;
    }

    /**
     * Draws the vector from the origin to its endpoint.
     *
     * @param gc graphics context
     * @param originX screen x-coordinate of the origin
     * @param originY screen y-coordinate of the origin
     * @param scale pixels per coordinate unit
     */
    public void draw(
            GraphicsContext gc,
            double originX,
            double originY,
            double scale) {

        gc.setStroke(color);
        gc.setFill(color);
        gc.setLineWidth(2.5);

        double endX = originX + getX() * scale;
        double endY = originY - getY() * scale;

        gc.strokeLine(originX, originY, endX, endY);

        double arrowLength = 12;
        double arrowAngle = Math.PI / 6;

        if (!isZero()) {
            double angle = Math.atan2(endY - originY, endX - originX);
            double leftX = endX - arrowLength * Math.cos(angle - arrowAngle);
            double leftY = endY - arrowLength * Math.sin(angle - arrowAngle);
            double rightX = endX - arrowLength * Math.cos(angle + arrowAngle);
            double rightY = endY - arrowLength * Math.sin(angle + arrowAngle);
            gc.fillPolygon(
                    new double[] {endX, leftX, rightX},
                    new double[] {endY, leftY, rightY},
                    3);
        }

        gc.fillText(label, endX + 8, endY - 8);
    }
}
