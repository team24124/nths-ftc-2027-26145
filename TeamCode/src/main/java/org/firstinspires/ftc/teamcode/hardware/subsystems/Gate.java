package org.firstinspires.ftc.teamcode.hardware.subsystems;

import com.acmerobotics.dashboard.config.Config;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.utility.interfaces.SubsystemBase;
import org.firstinspires.ftc.teamcode.utility.interfaces.TelemetryObservable;

@Config
public class Gate implements SubsystemBase, TelemetryObservable {
    private final Servo gate;
    private boolean gateOpen = false;
    public static double pos = 0;
    public static double open = 1;
    public static double close = 0.7;
    public Gate(HardwareMap HM){
        this.gate = HM.get(Servo.class, "gate");
        this.gate.setPosition(1);
    }
    public void toggleGate(boolean runGate) {
        if (runGate) {
            this.gate.setPosition(open);
        } else {
            this.gate.setPosition(close);
        }
        this.gateOpen = runGate;
    }
    public void setGate() {
        this.gate.setPosition(this.pos);
    }

    public double getPos() {
        return this.gate.getPosition();
    }

    @Override
    public String getName() {
        return "gate";
    }

    @Override
    public void updateTelemetry(Telemetry telemetry) {
        telemetry.addData("Gate position", this.gate.getPosition());
        telemetry.addData("Gate state", this.gateOpen);
        telemetry.addLine();
    }
}