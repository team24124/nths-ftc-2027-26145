package org.firstinspires.ftc.teamcode.ivyCommands;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.FlowerIntaker;

public class CloseFlowerIntaker {
    public static Command create(FlowerIntaker fi) {
        return Command.build()
                .setExecute(() -> {
                    fi.toggleFlowerIntaker(true);
                })
                .setDone(() -> fi.getPos() == fi.upPos)
                .requiring(fi);
    }
}
