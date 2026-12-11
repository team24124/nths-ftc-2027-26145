package org.firstinspires.ftc.teamcode.opmodes.auton;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.math.Pose;

@Config
public class ConstantsAuto {
    public static double delayTime = 15000;
    public static double intakeTime = 2000;
    public static double offsetX = 9.25;
    public static double offsetY = 8.025;
    public static Command offset(double x, double y, double theta, Follower fl, PoseFactory pf) {
        return Command.build()
                .setExecute(() -> {
                    fl.setPose(pf.of(x+offsetX, y+offsetY, theta));
                })
                .setDone(() -> {
                    return fl.pose() == pf.of(x+offsetX, y+offsetY, theta);
                })
                .requiring(fl, pf);
    }
}
