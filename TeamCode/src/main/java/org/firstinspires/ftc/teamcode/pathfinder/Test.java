package org.firstinspires.ftc.teamcode.pathfinder;

import static org.firstinspires.ftc.teamcode.pathfinder.Config.robotLengthIn;
import static org.firstinspires.ftc.teamcode.pathfinder.Config.robotWidthIn;

import java.util.List;

public class Test {
    // obstacles
    public static double[] hiveStandClose = {45, 50, 0};
    public static double[] hiveStandFar = {48, 91, 0};
    public static double[] flowerParClose = {0, 43, 0};
    public static double[] flowerParFar = {4, 50, 0};
    public static double[] flowerPerpClose = {43, 137, 0};
    public static double[] flowerPerpFar = {50, 144, 0};
    // Pick a test start and goal in inches (e.g., around the hive stand)
    static double startXIn = 25, startYIn = 58;
    static double goalXIn  = 60, goalYIn  = 134.5;

    public static void main(String[] args) {
        FieldGrid grid = new FieldGrid();

        double margin = Math.max(robotLengthIn, robotWidthIn) / 2;
        grid.addObstacle(hiveStandClose[0],  hiveStandClose[1],  hiveStandFar[0],  hiveStandFar[1]);
        grid.addObstacle(flowerParClose[0],  flowerParClose[1],  flowerParFar[0],  flowerParFar[1], margin);
        grid.addObstacle(flowerPerpClose[0], flowerPerpClose[1], flowerPerpFar[0], flowerPerpFar[1], margin);
        grid.addObstacle(18, 85, 18+18, 85-18, margin);

        ThetaStarPlanner planner = new ThetaStarPlanner(grid);

        int sx = FieldGrid.toGridX(startXIn);
        int sy = FieldGrid.toGridY(startYIn);
        int gx = FieldGrid.toGridX(goalXIn);
        int gy = FieldGrid.toGridY(goalYIn);

        List<int[]> path = planner.findPath(sx, sy, gx, gy);

        if (path.isEmpty()) {
            System.out.println("No path found! (Check if start/goal landed inside an obstacle margin.)");
            printFieldMap(grid, path, sx, sy, gx, gy);
            return;
        }

        System.out.println("Found " + path.size() + " waypoints:");
        for (int[] p : path) {
            double xIn = p[0] * FieldGrid.CELL_SIZE;
            double yIn = p[1] * FieldGrid.CELL_SIZE;
            System.out.printf("  (%.1f\", %.1f\")  [grid: %d, %d]%n", xIn, yIn, p[0], p[1]);
        }

        printFieldMap(grid, path, sx, sy, gx, gy);
    }

    private static void printFieldMap(FieldGrid grid, List<int[]> path, int sx, int sy, int gx, int gy) {
        char[][] map = new char[FieldGrid.COLS][FieldGrid.ROWS];

        for (int x = 0; x < FieldGrid.COLS; x++) {
            for (int y = 0; y < FieldGrid.ROWS; y++) {
                map[x][y] = grid.isBlocked(x, y) ? '#' : '.';
            }
        }
        for (int[] p : path) {
            map[p[0]][p[1]] = '*';
        }
        map[sx][sy] = 'S';
        map[gx][gy] = 'G';

        for (int y = FieldGrid.ROWS - 1; y >= 0; y -= 1) {
            StringBuilder row = new StringBuilder();
            for (int x = 0; x < FieldGrid.COLS; x += 1) {
                row.append(map[x][y]).append(' ');
            }
            System.out.println(row);
        }
    }
}