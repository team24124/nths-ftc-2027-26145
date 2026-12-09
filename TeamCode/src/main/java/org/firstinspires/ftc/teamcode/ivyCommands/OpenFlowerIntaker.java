package org.firstinspires.ftc.teamcode.ivyCommands;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.FlowerIntaker;

public class OpenFlowerIntaker {
    public static Command create(FlowerIntaker fi) {
        return Command.build()
                .setExecute(() -> {
                    fi.toggleFlowerIntaker(true);
                })
                .setEnd((endCondition) -> fi.toggleFlowerIntaker(false))
                .requiring(fi);
    }
}
