package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

// http://192.168.43.1:10158 tuning
public class Constants {

    //the constrants that got set throught auto set
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("fl");
        c.frontRightName.set("fr");
        c.backLeftName.set("bl");
        c.backRightName.set("br");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
        c.xPodOffset.set(-4.700117336483452);
        c.yPodOffset.set(-0.3132601234856553);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });


    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.2727397495744944);
                Controller secondaryTranslationalForward = Controller.proportional(0.1007700497274468);
                Controller primaryTranslationalLateral = Controller.proportional(0.39574079838868664);
                Controller secondaryTranslationalLateral = Controller.proportional(0.14621565061573547);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.019180766147342796));
                c.brake.set(Controller.proportionalFeedforward(0.016303651225241376));

                c.headingFeedback.set(Controller.proportional(4.2253244916099595));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.05656906705299196, 0.00749576008169908));

                c.linearBrakeCoefficients.set(Matrix.diag(0.10857833934702106, 0.040989955729176096));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0011081045805582447, 0.002608895102181586));

                c.maxAchievableForwardVelocity.set(54.50746812880152);
                c.maxAchievableStrafeVelocity.set(44.82241093376241);
                c.naturalForwardDeceleration.set(40.50566577820857);
                c.naturalStrafeDeceleration.set(71.07234349686019);

                //custom
                c.headingDriveRatio.set(0.3);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}