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
        c.xPodOffset.set(3.5418614064614604);
        c.yPodOffset.set(-2.653889393243264);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });


    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.22519849114695362);
                Controller secondaryTranslationalForward = Controller.proportional(0.08320482506429162);
                Controller primaryTranslationalLateral = Controller.proportional(0.2977163136208497);
                Controller secondaryTranslationalLateral = Controller.proportional(0.10999822275649238);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.016294751675462054));
                c.brake.set(Controller.proportionalFeedforward(0.013850538924142746));

                c.headingFeedback.set(Controller.proportional(3.9793117803421554));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06404833932745156, 0.006140955508757884));

                c.linearBrakeCoefficients.set(Matrix.diag(0.10444400311234099, 0.051635965728740414));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0013457334755752558, 0.002276217316499139));

                c.maxAchievableForwardVelocity.set(60.57509037627079);
                c.maxAchievableStrafeVelocity.set(44.08553068910856);
                c.naturalForwardDeceleration.set(32.950547038014285);
                c.naturalStrafeDeceleration.set(59.986035904559124);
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