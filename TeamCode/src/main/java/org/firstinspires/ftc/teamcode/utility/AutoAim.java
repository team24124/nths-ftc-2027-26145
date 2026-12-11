package org.firstinspires.ftc.teamcode.utility;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.controllers.Controller;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.util.Range;

@Config
public class AutoAim {
    public static double maxS = 1;

    public static double red1X = 57.5;
    public static double red1Y = 89;
    public static double red2X = 57.5;
    public static double red2Y = 52;

    public static double blue1X = 84;
    public static double blue1Y = 89;
    public static double blue2X = 84;
    public static double blue2Y = 52;

    private static final PoseFactory poseFactory = PoseFactory.radians();
    private static final Controller pid = Controller.proportional(3.9793117803421554);

    public static Path autoAim(boolean team, Pose pose) {
        Pose target = team ? getClosestTarget(blue1X, blue1Y, blue2X, blue2Y, pose)
                           : getClosestTarget(red1X, red1Y, red2X, red2Y, pose);
        Pose calc = calc(pose, target);
        return Paths.line(pose, calc).linear(pose, calc);
    }

    private static Pose getClosestTarget(double x1, double y1, double x2, double y2, Pose pose) {
        double dist1Sq = Math.pow(x1 - pose.x(), 2) + Math.pow(y1 - pose.y(), 2);
        double dist2Sq = Math.pow(x2 - pose.x(), 2) + Math.pow(y2 - pose.y(), 2);
        return (dist1Sq <= dist2Sq) ? poseFactory.of(x1, y1, 0) : poseFactory.of(x2, y2, 0);
    }

    private static Pose calc(Pose pose, Pose target) {
        double dx = target.x() - pose.x();
        double dy = target.y() - pose.y();

        double desiredHeading = Math.atan2(dy, dx);

        double epsilonX = pose.x() + 0.01 * Math.cos(desiredHeading);
        double epsilonY = pose.y() + 0.01 * Math.sin(desiredHeading);

        return poseFactory.of(epsilonX, epsilonY, desiredHeading + Math.PI);
    }
}
