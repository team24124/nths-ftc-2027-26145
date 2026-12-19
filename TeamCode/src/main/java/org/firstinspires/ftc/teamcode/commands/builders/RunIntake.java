package org.firstinspires.ftc.teamcode.commands.builders;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.Intake;

public class RunIntake {
    public static Command create(Intake i) {
        return Command.build()
                .setExecute(() -> i.runIntake(true, false))
                .setEnd(endCondition -> i.runIntake(false, false))
                .requiring(i);
    }
}
