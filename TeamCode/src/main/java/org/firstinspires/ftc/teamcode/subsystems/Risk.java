package org.firstinspires.ftc.teamcode.subsystems;

public class Risk {

    // this is a static function, so you call it with Risk.calculateRisk instead of needing
    // to do init and stuff; this is easier because it doesnt need hardwaremap or anything anyways

    public static double calculateRisk(double angle, double distance) {

        //this just does the risk formula; its bounded from [0, 1] inclusive so its all good
        // you can mess around with the coefficients if its cursed bc there might be
        // a lot of yellow/orange when it shold actually be an okay good shot in theory

        double angle_coefficient = 1.25;
        double distance_coefficient = 20;
        double divisor = 100;

        double angle_term = angle_coefficient * angle * angle;
        double distance_term = distance_coefficient * (distance - 52) * (distance - 52);

        return (-(angle_term + distance_term)/divisor) + 1 > 0 ? (-(angle_term + distance_term)/divisor) + 1 : 0;

    }

    // next steps: please add instance of indicator light class pollenMain and make it input Risk.calculateRisk with
    // the projection_distance and also the cameraAngle or whatever its called and
    // hopefully magic happens. if indicator light not mounted yet then womp womp

    // ok you got this you locked ok yes now i sleep
}
