package org.firstinspires.ftc.teamcode.ivyCommands;

import com.pedropathing.ivy.Command;

import org.firstinspires.ftc.teamcode.hardware.subsystems.Drivetrain;

public class RunDB {
    public static Command create(Drivetrain db, double fl, double fr, double bl, double br) {
        return Command.build()
                .setExecute(() -> {
                    db.setPowers(fl,fr,bl,br);
                })
                .setEnd(endCondition -> {
                    db.setPowers(0,0,0,0);
                })
                .requiring(db);
    }
}
