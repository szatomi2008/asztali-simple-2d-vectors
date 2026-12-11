package hu.szatomi.vectors;

import java.util.List;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * JavaFX window that draws 2D vectors on a coordinate system.
 */
public class VectorApplication extends Application {
    private static final double WIDTH = 800;
    private static final double HEIGHT = 600;
    private static final double SCALE = 50;

    private final List<DrawableVector2D> vectors = List.of(
            new DrawableVector2D(3, 4, Color.RED, "A (3, 4)"),
            new DrawableVector2D(-4, 2, Color.BLUE, "B (-4, 2)"),
            new DrawableVector2D(-2, -3, Color.GREEN, "C (-2, -3)"),
            new DrawableVector2D(5, -2, Color.ORANGE, "D (5, -2)"));

    /**
     * Opens the window and draws the axes and the vectors.
     *
     * @param stage the primary stage
     */
    @Override
    public void start(Stage stage) {
        Canvas canvas = new Canvas(WIDTH, HEIGHT);
        GraphicsContext gc = canvas.getGraphicsContext2D();
        double originX = WIDTH / 2;
        double originY = HEIGHT / 2;

        drawAxes(gc, originX, originY);
        for (DrawableVector2D vector : vectors) {
            vector.draw(gc, originX, originY, SCALE);
        }

        stage.setScene(new Scene(new Pane(canvas), WIDTH, HEIGHT));
        stage.setTitle("2D vectors");
        stage.show();
    }

    private void drawAxes(GraphicsContext gc, double originX, double originY) {
        gc.setStroke(Color.LIGHTGRAY);
        gc.setLineWidth(1);
        for (double x = originX % SCALE; x <= WIDTH; x += SCALE) {
            gc.strokeLine(x, 0, x, HEIGHT);
        }
        for (double y = originY % SCALE; y <= HEIGHT; y += SCALE) {
            gc.strokeLine(0, y, WIDTH, y);
        }

        gc.setStroke(Color.BLACK);
        gc.setLineWidth(1.5);
        gc.strokeLine(0, originY, WIDTH, originY);
        gc.strokeLine(originX, 0, originX, HEIGHT);
    }
}
