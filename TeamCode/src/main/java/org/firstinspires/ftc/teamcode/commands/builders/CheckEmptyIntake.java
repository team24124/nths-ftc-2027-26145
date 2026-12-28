package org.firstinspires.ftc.teamcode.commands.builders;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.Intake;

public class CheckEmptyIntake {
    public static Command create(Intake i) {
        return Command.build()
                .setDone(i::getIntakeEmpty)
                .requiring(i);
    }
}
