package org.firstinspires.ftc.teamcode.ivyCommands;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.Intake;

public class OpenGate {
    public static Command create(Intake intake) {
        return Command.build()
                .setExecute(() -> {
                    intake.toggleGate(true);
                })
                .requiring(intake);
    }
}
