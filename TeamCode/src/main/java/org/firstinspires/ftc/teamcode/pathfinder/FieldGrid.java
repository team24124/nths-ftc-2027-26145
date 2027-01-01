package org.firstinspires.ftc.teamcode.pathfinder;

import static org.firstinspires.ftc.teamcode.pathfinder.Config.*;

public class FieldGrid {
    public static final double[] FIELD_SIZE = fieldSize;
    public static final double CELL_SIZE = cellSize;
    public static final int COLS = (int) (FIELD_SIZE[0] / CELL_SIZE);
    public static final int ROWS = (int) (FIELD_SIZE[1] / CELL_SIZE);

    private final boolean[][] blocked = new boolean[COLS][ROWS];
    private final double[][] penalty = new double[COLS][ROWS];

    public FieldGrid() {
        for (int x = 0; x < COLS; x++) {
            for (int y = 0; y < ROWS; y++) {
                penalty[x][y] = 1.0;
            }
        }

        double margin = Math.max(robotLengthIn, robotWidthIn) / 2;

        // Walls
        addObstacle(0, FIELD_SIZE[1], 0, 0, margin);
        addObstacle(0, 0, FIELD_SIZE[0], 0, margin);
        addObstacle(0, FIELD_SIZE[1], FIELD_SIZE[0], FIELD_SIZE[1], margin);
        addObstacle(FIELD_SIZE[0], 0, FIELD_SIZE[0], FIELD_SIZE[1], margin);
    }

    public void addObstacle(double x1, double y1, double x2, double y2) {
        double margin = (Math.hypot(robotLengthIn, robotWidthIn)/2) + obstacleBuffer;
        int xx1 = toGridX(Math.min(x1, x2) - margin);
        int xx2 = toGridX(Math.max(x1, x2) + margin);
        int yy1 = toGridY(Math.min(y1, y2) - margin);
        int yy2 = toGridY(Math.max(y1, y2) + margin);

        for (int i = Math.min(xx1, xx2); i <= Math.max(xx1, xx2); i++) {
            for (int j = Math.min(yy1, yy2); j <= Math.max(yy1, yy2); j++) {
                blocked[i][j] = true;
            }
        }
    }

    public void addObstacle(double x1, double y1, double x2, double y2, double margin) {
        int xx1 = toGridX(Math.min(x1, x2) - margin);
        int xx2 = toGridX(Math.max(x1, x2) + margin);
        int yy1 = toGridY(Math.min(y1, y2) - margin);
        int yy2 = toGridY(Math.max(y1, y2) + margin);

        for (int i = xx1; i <= xx2; i++) {
            for (int j = yy1; j <= yy2; j++) {
                blocked[i][j] = true;
            }
        }
    }

    public void printField() {
        System.out.println("\nField Map (top = y=144\", bottom = y=0\"):");
        for (int y = ROWS - 1; y >= 0; y -= 2) {
            StringBuilder row = new StringBuilder();
            for (int x = 0; x < COLS; x += 2) {
                row.append(blocked[x][y] ? '#' : '.').append(' ');
            }
            System.out.println(row);
        }
    }

    public boolean isBlocked(int x, int y) {
        if (x < 0 || x >= COLS || y < 0 || y >= ROWS) {
            return true;
        }
        return blocked[x][y];
    }

    public boolean hasLineOfSight(int x0, int y0, int x1, int y1) {
        int dx = Math.abs(x1 - x0);
        int dy = Math.abs(y1 - y0);

        int sx = (x0 < x1) ? 1 : -1;
        int sy = (y0 < y1) ? 1 : -1;

        int err = dx - dy;

        while (true) {
            if (isBlocked(x0, y0)) {
                return false;
            }

            if (x0 == x1 && y0 == y1) {
                return true;
            }

            int e2 = 2 * err;

            if (e2 > -dy) {
                err -= dy;
                x0 += sx;
            }

            if (e2 < dx) {
                err += dx;
                y0 += sy;
            }
        }
    }

    public static int toGridX(double inches) {
        return Math.max(0, Math.min(COLS - 1, (int) Math.floor(inches / CELL_SIZE)));
    }

    public static int toGridY(double inches) {
        return Math.max(0, Math.min(ROWS - 1, (int) Math.floor(inches / CELL_SIZE)));
    }
}
