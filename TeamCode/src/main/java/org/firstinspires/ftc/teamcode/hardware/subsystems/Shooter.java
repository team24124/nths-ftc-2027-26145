package org.firstinspires.ftc.teamcode.hardware.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utility.interfaces.SubsystemBase;
import org.firstinspires.ftc.teamcode.utility.interfaces.TelemetryObservable;

public class Shooter implements SubsystemBase, TelemetryObservable {
    public Shooter(HardwareMap h) {}

    public void overrideShooterPower(double p) {}

    @Override
    public String getName() {
        return "Shooter";
    }

    @Override
    public void updateTelemetry(Telemetry t) {}
}
