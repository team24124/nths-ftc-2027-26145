package org.firstinspires.ftc.teamcode.ivyCommands;

import static org.firstinspires.ftc.teamcode.hardware.subsystems.Shooter.speed;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.hardware.subsystems.Shooter;
import org.firstinspires.ftc.teamcode.utility.PIDF;

public class runShooter {
    private Shooter shooter;
    public Command create(HardwareMap hm){
        shooter = new Shooter(hm);
        Command autoShoot = Command.build()
                .setStart(() -> {

                })
                .setExecute(() -> {
                    shooter.ivyRun(true);
                })
                .setDone(() -> {
                    // return true to end the command
                    return shooter.readyCheak();
                })
                .setEnd(endCondition -> {
                    shooter.ivyStop();
                })
                .requiring(shooter);
        return autoShoot;
    }
}
