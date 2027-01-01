package org.firstinspires.ftc.teamcode.pathfinder;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class ThetaStarPlanner {

    private static class Node {
        int x, y;
        double g = Double.POSITIVE_INFINITY;
        double f = Double.POSITIVE_INFINITY;
        Node parent = null;

        Node(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    // The 8 neighbor directions (N, S, E, W, and diagonals)
    private static final int[][] DIRS = {
            {1, 0}, {-1, 0}, {0, 1}, {0, -1},
            {1, 1}, {1, -1}, {-1, 1}, {-1, -1}
    };

    private final FieldGrid grid;

    public ThetaStarPlanner(FieldGrid grid) {
        this.grid = grid;
    }

    /**
     * Finds a smooth list of grid waypoints [x, y] from start to goal.
     */
    public List<int[]> findPath(int startX, int startY, int goalX, int goalY) {
        Node[][] nodes = new Node[FieldGrid.COLS][FieldGrid.ROWS];
        boolean[][] closed = new boolean[FieldGrid.COLS][FieldGrid.ROWS];

        for (int x = 0; x < FieldGrid.COLS; x++) {
            for (int y = 0; y < FieldGrid.ROWS; y++) {
                nodes[x][y] = new Node(x, y);
            }
        }

        PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingDouble(n -> n.f));

        Node start = nodes[startX][startY];
        start.g = 0;
        start.f = dist(startX, startY, goalX, goalY);
        start.parent = start; // Start is its own parent
        open.add(start);

        while (!open.isEmpty()) {
            Node current = open.poll();

            if (closed[current.x][current.y]) continue;
            closed[current.x][current.y] = true;

            // Reached the goal!
            if (current.x == goalX && current.y == goalY) {
                return reconstructPath(current);
            }

            // Check all 8 neighbors
            for (int[] d : DIRS) {
                int nx = current.x + d[0];
                int ny = current.y + d[1];

                if (grid.isBlocked(nx, ny) || closed[nx][ny]) {
                    continue;
                }

                Node neighbor = nodes[nx][ny];

                // --- THE THETA* TWIST ---
                if (grid.hasLineOfSight(current.parent.x, current.parent.y, nx, ny)) {
                    // Path 2: Skip 'current' and go straight from 'current.parent'
                    double newG = current.parent.g + dist(current.parent.x, current.parent.y, nx, ny);
                    if (newG < neighbor.g) {
                        neighbor.g = newG;
                        neighbor.f = newG + dist(nx, ny, goalX, goalY);
                        neighbor.parent = current.parent;
                        open.add(neighbor);
                    }
                } else {
                    // Path 1: Normal A* fallback through 'current'
                    double newG = current.g + dist(current.x, current.y, nx, ny);
                    if (newG < neighbor.g) {
                        neighbor.g = newG;
                        neighbor.f = newG + dist(nx, ny, goalX, goalY);
                        neighbor.parent = current;
                        open.add(neighbor);
                    }
                }
            }
        }

        // No path found
        return Collections.emptyList();
    }

    private List<int[]> reconstructPath(Node goal) {
        List<int[]> path = new ArrayList<>();
        Node curr = goal;

        while (curr != curr.parent) {
            path.add(new int[]{curr.x, curr.y});
            curr = curr.parent;
        }
        path.add(new int[]{curr.x, curr.y}); // Add start node

        Collections.reverse(path);
        return path;
    }

    private double dist(int x1, int y1, int x2, int y2) {
        return Math.hypot(x2 - x1, y2 - y1);
    }
}