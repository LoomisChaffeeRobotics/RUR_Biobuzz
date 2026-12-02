package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.subsystems.Launcher;

public class hi extends Launcher {

    Launcher launcher = new Launcher();

    public hi(Launcher launcher, HardwareMap h){
        this.launcher = launcher;
        this.launcher.init(h);



    }





}
