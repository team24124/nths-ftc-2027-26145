package org.firstinspires.ftc.teamcode.utility;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.controllers.Controller;
import com.pedropathing.math.Pose;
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

    public static double autoAim(boolean thing, double rx, boolean team, Pose pose) {
        if (thing) {
            Pose target = team ? getClosestTarget(blue1X, blue1Y, blue2X, blue2Y, pose)
                               : getClosestTarget(red1X, red1Y, red2X, red2Y, pose);
            return calc(pose, target);
        } else {
            return rx;
        }
    }

    private static Pose getClosestTarget(double x1, double y1, double x2, double y2, Pose pose) {
        double dist1Sq = Math.pow(x1 - pose.x(), 2) + Math.pow(y1 - pose.y(), 2);
        double dist2Sq = Math.pow(x2 - pose.x(), 2) + Math.pow(y2 - pose.y(), 2);
        return (dist1Sq <= dist2Sq) ? poseFactory.of(x1, y1, 0) : poseFactory.of(x2, y2, 0);
    }

    private static double calc(Pose pose, Pose target) {
        double dx = target.x() - pose.x();
        double dy = target.y() - pose.y();

        // Angle from robot to target, plus PI (180 deg) so the BACK faces the target
        double desiredHeading = Math.atan2(dy, dx) + Math.PI;

        // Shortest-path angular error wrapped to [-PI, PI]
        double error = normalizeRadians(desiredHeading - pose.heading());

        // Proportional turn output clamped to safe max power
        return Range.clip(pid.calculate(0, error), -maxS, maxS);
    }

    private static double normalizeRadians(double angle) {
        while (angle > Math.PI)  angle -= 2.0 * Math.PI;
        while (angle < -Math.PI) angle += 2.0 * Math.PI;
        return angle;
    }
}
