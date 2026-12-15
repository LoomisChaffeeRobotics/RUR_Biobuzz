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

<<<<<<< HEAD
    public void go(double Pos) {

        light.setPosition(Pos);

    }

=======
>>>>>>> 7942481d4504492c34205d3305f436f3589b844e
    public void riskLevel(double risk) {

        light.setPosition(risk < 0.5 ? 0.55: 0.279);

//        light.setPosition(0.500 - (risk * 0.221));

    }

    public static double calculateRisk(double angle, double distance) {

        //this just does the risk formula; its bounded from [0, 1] inclusive so its all good
        // you can mess around with the coefficients if its cursed bc there might be
        // a lot of yellow/orange when it shold actually be an okay good shot in theory

        double angle_coefficient = .04;
        double distance_coefficient = 0.1;
        double divisor = 100;

        double angle_term = angle_coefficient * angle * angle;
        double distance_term = distance_coefficient * (distance - 52) * (distance - 52);

        return ((angle_term + distance_term)/divisor) < 1 ? ((angle_term + distance_term)/divisor) : 1;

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