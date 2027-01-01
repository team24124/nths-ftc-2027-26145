package org.firstinspires.ftc.teamcode.pathfinder;

import com.acmerobotics.dashboard.config.Config;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

import java.util.HashMap;
import java.util.Map;

@Config
public class POIs {
    public static double[] hiveClose = {57.5, 52, 0};
    public static double[] hiveFar = {57.5, 89, 0};

    public static double[] parkClose = {10, 95, 0};
    public static double[] parkFar = {10, 118, 0};

    public static double[] flowerPar = {1, 47, 0};
    public static double[] flowerPerp = {47, 140, 0};

    // obstacles
    public static double[] hiveStandClose = {45, 50, 0};
    public static double[] hiveStandFar = {48, 91, 0};
    public static double[] flowerParClose = {0, 43, 0};
    public static double[] flowerParFar = {4, 50, 0};
    public static double[] flowerPerpClose = {43, 137, 0};
    public static double[] flowerPerpFar = {50, 144, 0};

    public static Map<String, Pose> getRed() {
        PoseFactory pf = PoseFactory.degrees();
        Map<String, Pose> poseMap = new HashMap<>();

        poseMap.put("hiveClose", pf.of(hiveClose[0], hiveClose[1], hiveClose[2]));
        poseMap.put("hiveFar", pf.of(hiveFar[0], hiveFar[1], hiveFar[2]));

        poseMap.put("parkClose", pf.of(parkClose[0], parkClose[1], parkClose[2]));
        poseMap.put("parkFar", pf.of(parkFar[0], parkFar[1], parkFar[2]));

        poseMap.put("flowerPar", pf.of(flowerPar[0], flowerPar[1], flowerPar[2]));
        poseMap.put("flowerPerp", pf.of(flowerPerp[0], flowerPerp[1], flowerPerp[2]));

        poseMap.put("hiveStandClose", pf.of(hiveStandClose[0], hiveStandClose[1], hiveStandClose[2]));
        poseMap.put("hiveStandFar", pf.of(hiveStandFar[0], hiveStandFar[1], hiveStandFar[2]));

        poseMap.put("flowerParClose", pf.of(flowerParClose[0], flowerParClose[1], flowerParClose[2]));
        poseMap.put("flowerParFar", pf.of(flowerParFar[0], flowerParFar[1], flowerParFar[2]));

        poseMap.put("flowerPerpClose", pf.of(flowerPerpClose[0], flowerPerpClose[1], flowerPerpClose[2]));
        poseMap.put("flowerPerpFar", pf.of(flowerPerpFar[0], flowerPerpFar[1], flowerPerpFar[2]));

        return poseMap;
    }

    public static Map<String, Pose> getBlue() {
        PoseFactory pf = PoseFactory.degrees().mirrorX(70.75).mirrorY(70.75);
        Map<String, Pose> poseMap = new HashMap<>();

        poseMap.put("hiveClose", pf.of(hiveClose[0], hiveClose[1], hiveClose[2]));
        poseMap.put("hiveFar", pf.of(hiveFar[0], hiveFar[1], hiveFar[2]));

        poseMap.put("parkClose", pf.of(parkClose[0], parkClose[1], parkClose[2]));
        poseMap.put("parkFar", pf.of(parkFar[0], parkFar[1], parkFar[2]));

        poseMap.put("flowerPar", pf.of(flowerPar[0], flowerPar[1], flowerPar[2]));
        poseMap.put("flowerPerp", pf.of(flowerPerp[0], flowerPerp[1], flowerPerp[2]));

        poseMap.put("hiveStandClose", pf.of(hiveStandClose[0], hiveStandClose[1], hiveStandClose[2]));
        poseMap.put("hiveStandFar", pf.of(hiveStandFar[0], hiveStandFar[1], hiveStandFar[2]));

        poseMap.put("flowerParClose", pf.of(flowerParClose[0], flowerParClose[1], flowerParClose[2]));
        poseMap.put("flowerParFar", pf.of(flowerParFar[0], flowerParFar[1], flowerParFar[2]));

        poseMap.put("flowerPerpClose", pf.of(flowerPerpClose[0], flowerPerpClose[1], flowerPerpClose[2]));
        poseMap.put("flowerPerpFar", pf.of(flowerPerpFar[0], flowerPerpFar[1], flowerPerpFar[2]));

        return poseMap;
    }
}