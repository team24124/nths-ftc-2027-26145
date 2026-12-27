package org.firstinspires.ftc.teamcode.pathfinder;

import static org.firstinspires.ftc.teamcode.pathfinder.Config.*;

public class FieldGrid {
    private static final int cols = (int) (fieldSize[0] / cellSize);
    private static final int rows = (int) (fieldSize[1] / cellSize);
    private final boolean[][] blocked = new boolean[cols][rows];
    private final double[][] penalty = new double[cols][rows];

    public FieldGrid() {
        for (int x = 0; x < cols; x++) {
            for (int y = 0; y < rows; y++) {
                penalty[x][y] = 1.0;
            }
        }
    }

    
}
