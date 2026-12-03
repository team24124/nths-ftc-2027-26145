package org.firstinspires.ftc.teamcode.ivyCommands;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.Gate;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Intake;

public class CloseGate {
    public static Command create(Gate gate) {
        return Command.build()
                .setExecute(() -> {
                    gate.toggleGate(false);
                })
                .setDone(() -> gate.getPos() == gate.close)
                .requiring(gate);
    }
}