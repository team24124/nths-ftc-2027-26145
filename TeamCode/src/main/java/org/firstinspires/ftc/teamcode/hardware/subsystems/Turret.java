package org.firstinspires.ftc.teamcode.hardware.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utility.interfaces.SubsystemBase;
import org.firstinspires.ftc.teamcode.utility.interfaces.TelemetryObservable;

public class Turret implements SubsystemBase, TelemetryObservable {
    public Turret(HardwareMap h) {}

    public void overrideTurretMotorPower(double p) {}

    @Override
    public String getName() {
        return "Turret";
    }

    @Override
    public void updateTelemetry(Telemetry t) {}
}
