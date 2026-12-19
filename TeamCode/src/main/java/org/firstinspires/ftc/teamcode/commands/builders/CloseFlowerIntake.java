package org.firstinspires.ftc.teamcode.commands.builders;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.FlowerIntake;

public class CloseFlowerIntake {
    public static Command create(FlowerIntake fi) {
        return Command.build()
                .setExecute(() -> fi.toggleFlowerIntaker(false))
                .setDone(() -> !fi.getServoState())
                .requiring(fi);
    }
}
