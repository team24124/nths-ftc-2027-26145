package org.firstinspires.ftc.teamcode.ivyCommands;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.Gate;
import org.firstinspires.ftc.teamcode.hardware.subsystems.Intake;

public class OpenGate {
    public static Command create(Gate gate) {
        return Command.build()
                .setExecute(() -> {
                    gate.toggleGate(true);
                })
                .setDone(() -> gate.getPos() == gate.open)
                .requiring(gate);
    }
}
