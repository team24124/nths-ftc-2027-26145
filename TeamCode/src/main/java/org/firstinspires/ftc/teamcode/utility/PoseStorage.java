package org.firstinspires.ftc.teamcode.utility;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

public class PoseStorage {
    static PoseFactory pf = PoseFactory.degrees();
    public static Pose pose = pf.of(58,8,270);
    public static boolean team = false; // red is false, blue is true
}
