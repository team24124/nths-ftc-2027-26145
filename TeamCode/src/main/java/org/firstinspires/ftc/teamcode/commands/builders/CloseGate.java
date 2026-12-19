package org.firstinspires.ftc.teamcode.commands.builders;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.Gate;

public class CloseGate {
    public static Command create(Gate g) {
        return Command.build()
                .setExecute(() -> g.toggleGate(false))
                .setDone(() -> !g.getServoState())
                .requiring(g);
    }
}
