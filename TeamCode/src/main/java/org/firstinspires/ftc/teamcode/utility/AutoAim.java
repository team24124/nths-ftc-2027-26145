package org.firstinspires.ftc.teamcode.utility;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;
import com.qualcomm.robotcore.util.Range;

@Config
public class AutoAim {
    public static double kp = 1;
    public static double maxS = 1;
    public static double redX = 60;
    public static double redY = 72;
    public static double blueX = 84;
    public static double blueY = 72;

    private static final PoseFactory poseFactory = PoseFactory.radians();

    public static double autoAim(boolean thing, double rx, boolean team, Pose pose) {
        if (thing) {
            Pose target = team ? poseFactory.of(blueX, blueY, 0) : poseFactory.of(redX, redY, 0);
            return calc(pose, target);
        } else {
            return rx;
        }
    }

    private static double calc(Pose pose, Pose target) {
        double dx = target.x() - pose.x();
        double dy = target.y() - pose.y();

        // Angle from robot to target, plus PI (180 deg) so the BACK faces the target
        double desiredHeading = Math.atan2(dy, dx) + Math.PI;

        // Shortest-path angular error wrapped to [-PI, PI]
        double error = normalizeRadians(desiredHeading - pose.heading());

        // Proportional turn output clamped to safe max power
        return Range.clip(error * kp, -maxS, maxS);
    }

    private static double normalizeRadians(double angle) {
        while (angle > Math.PI)  angle -= 2.0 * Math.PI;
        while (angle < -Math.PI) angle += 2.0 * Math.PI;
        return angle;
    }
}
