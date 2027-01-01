package org.firstinspires.ftc.teamcode.pathfinder;

import static org.firstinspires.ftc.teamcode.pathfinder.Config.*;
import static org.firstinspires.ftc.teamcode.pathfinder.POIs.*;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.pedropathing.paths.interpolator.Interpolator;

import java.util.ArrayList;
import java.util.List;

public class Pathfinder {
    private final FieldGrid fg = new FieldGrid();
    private final ThetaStarPlanner tstar;
    public Pathfinder() {
        double margin = (Math.max(robotLengthIn, robotWidthIn) / 2) + wallBuffer;
        fg.addObstacle(hiveStandClose[0],  hiveStandClose[1],  hiveStandFar[0],  hiveStandFar[1]);
        fg.addObstacle(flowerParClose[0],  flowerParClose[1],  flowerParFar[0],  flowerParFar[1], margin);
        fg.addObstacle(flowerPerpClose[0], flowerPerpClose[1], flowerPerpFar[0], flowerPerpFar[1], margin);

        tstar = new ThetaStarPlanner(fg);
    }

    public Path find(Pose start, Pose end, boolean team) {
        int sx = FieldGrid.toGridX(start.x());
        int sy = FieldGrid.toGridY(start.y());
        int gx = FieldGrid.toGridX(end.x());
        int gy = FieldGrid.toGridY(end.y());

        List<int[]> points = tstar.findPath(sx, sy, gx, gy);
        if (points.size() < 2) {
            return Paths.line(start, end); // Fallback if already at goal or no path found
        }

        List<Path> segments = new ArrayList<>();
        PoseFactory pf = team
                ? PoseFactory.radians().mirrorX(70.75).mirrorY(70.75)
                : PoseFactory.radians();

        double prevHeading = start.heading();
        for (int i = 0; i < points.size() - 2; i++) {
            int[] p = points.get(i);
            int[] nextPoint = points.get(i + 1);
            int[] nextPoint2 = points.get(i + 2);

            double nextHeading = headingToNextPoint(nextPoint, nextPoint2);
            segments.add(
                    Paths.line(
                            pf.of(p[0] * FieldGrid.CELL_SIZE, p[1] * FieldGrid.CELL_SIZE, prevHeading),
                            pf.of(nextPoint[0] * FieldGrid.CELL_SIZE, nextPoint[1] * FieldGrid.CELL_SIZE, nextHeading)
                    ).heading(Interpolator.piecewise()
                            .until(0.25, Interpolator.linear(prevHeading, nextHeading))
                            .until(1, Interpolator.constant(nextHeading)))
            );
            prevHeading = nextHeading;
        }

        // Final segment to end pose
        int[] p = points.get(points.size() - 2);
        int[] last = points.get(points.size() - 1);
        segments.add(
                Paths.line(
                        pf.of(p[0] * FieldGrid.CELL_SIZE, p[1] * FieldGrid.CELL_SIZE, prevHeading),
                        pf.of(last[0] * FieldGrid.CELL_SIZE, last[1] * FieldGrid.CELL_SIZE, end.heading())
                ).heading(Interpolator.piecewise()
                        .until(0.25, Interpolator.linear(prevHeading, end.heading()))
                        .until(1, Interpolator.constant(end.heading())))
        );

        return Paths.path(segments.toArray(new Path[0]));
    }

    private double headingToNextPoint(int[] from, int[] to) {
        double dx = to[0] - from[0];
        double dy = to[1] - from[1];
        double angle = Math.atan2(dy, dx);
        // Normalize from [-PI, PI] to [0, 2*PI) radians
        return (angle + 2 * Math.PI) % (2 * Math.PI);
    }
}
