package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerBumper {

    public Servo bumper;

    public void init(HardwareMap hardwareMap) {
        bumper = hardwareMap.get(Servo.class, "bumper");
    }

    public void extend() {
        bumper.setPosition(0.93);
    }

    public void retract() {
        bumper.setPosition(0.63);
    }

    public void go(double pos) {
        bumper.setPosition(pos);
    }

}
