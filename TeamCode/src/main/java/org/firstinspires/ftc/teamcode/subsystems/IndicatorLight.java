package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class IndicatorLight {

    Servo light;
//    Servo light2;

    public void init(HardwareMap hardwareMap) {

        light = hardwareMap.get(Servo.class, "light");
//        light2 = hardwareMap.get(Servo.class, "light2");

        light.setPosition(0);
//        light2.setPosition(0);

    }

    public void riskLevel(double risk) {

        light.setPosition(0.500 - (risk * 0.221));

    }

//    public void setLight2(double Pos) {
//
//        light2.setPosition(Pos);
//
//    }


}

//Color Guide:
//Black – 0
//Red – 0.279
//Orange – 0.333
//Gold – 0.357
//Yellow – 0.388
//Sage – 0.444
//Green – 0.500
//Azure – 0.555
//Blue – 0.611
//Indigo – 0.666
//Violet – 0.722
//White – 1