package org.firstinspires.ftc.teamcode.commands.builders;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.FlowerIntake;

public class OpenFlowerIntake {
    public static Command create(FlowerIntake fi) {
        return Command.build()
                .setExecute(() -> fi.toggleFlowerIntaker(true))
                .setDone(fi::getServoState)
                .requiring(fi);
    }
}
