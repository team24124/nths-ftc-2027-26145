package org.firstinspires.ftc.teamcode.commands.builders;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.Intake;

public class CheckFullIntake {
    public static Command create(Intake i) {
        return Command.build()
                .setDone(i::getIntakeFull)
                .requiring(i);
    }
}
