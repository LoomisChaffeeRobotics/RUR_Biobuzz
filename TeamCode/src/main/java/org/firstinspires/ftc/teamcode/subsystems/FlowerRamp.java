package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerRamp {

    public Servo ramp;

    public void init(HardwareMap hardwareMap) {
        ramp = hardwareMap.get(Servo.class, "ramp");
    }

    public void lower() {
        ramp.setPosition(0);
    }

    public void raise() {
        ramp.setPosition(0);
    }

    public void go(double Pos) {
        ramp.setPosition(Pos);
    }

}
