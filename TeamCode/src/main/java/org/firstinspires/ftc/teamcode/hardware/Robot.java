package org.firstinspires.ftc.teamcode.hardware;

import static org.firstinspires.ftc.teamcode.utility.PoseStorage.pose;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.hardware.subsystems.FlowerIntaker;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Gate;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Intake;
import org.firstinspires.ftc.teamcode.hardware.subsystems.PedroDrive;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Drivetrain;
import org.firstinspires.ftc.teamcode.utility.TelemetryControl;

public class Robot {
    public final Intake intake;
    public final Shooter shooter;
    public final Drivetrain drivetrain;
    public final FlowerIntaker flowerIntaker;
    public final Gate gate;
    public final PedroDrive pd;
    public final TelemetryControl tC;

    public Robot(HardwareMap hm, Telemetry t) {
        intake = new Intake(hm);
        shooter = new Shooter(hm);
        drivetrain = new Drivetrain(hm);
        flowerIntaker = new FlowerIntaker(hm);
        gate = new Gate(hm);
        pd = new PedroDrive(hm);
        tC = new TelemetryControl(t);
        tC
                .subscribe(intake)
                .subscribe(shooter)
                .subscribe(drivetrain)
                .subscribe(flowerIntaker)
                .subscribe(gate)
                .subscribe(pd);


        gate.toggleGate(false);
    }

    public void stop() {
        tC.unsubscribeAll();
        intake.setPower(0);
        shooter.setPower(0);
        drivetrain.setPowers(0,0,0,0);
        gate.toggleGate(false);
        pose = pd.getPose();
    }
}
