package org.firstinspires.ftc.teamcode.tests;

import org.firstinspires.ftc.teamcode.subsystems.Camera;
import org.firstinspires.ftc.teamcode.subsystems.IndicatorLight;
import org.firstinspires.ftc.teamcode.subsystems.Risk;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class IndicatorLightTesting extends OpMode {

    IndicatorLight light;
    Camera camera;

    double risk = 1;


    public void init(){

        light = new IndicatorLight();
        light.init(hardwareMap);
        camera = new Camera();
        camera.init(hardwareMap, new double[]{0, 0, 0});

    }

    public void loop(){

//        light.go(0.279);

        risk = Risk.calculateRisk(camera.getAprilTagAngle(camera.red_cluster_list),camera.getDistanceFromAprilTag(camera.red_cluster_list));

        light.go(risk);

        telemetry.addData("risk", risk);
        light.riskLevel(light.calculateRisk(camera.getAprilTagAngle(camera.red_cluster_list),camera.getDistanceFromAprilTag(camera.red_cluster_list)));

        light.update();


        telemetry.addData("risk", light.calculateRisk(camera.getAprilTagAngle(camera.red_cluster_list),camera.getDistanceFromAprilTag(camera.red_cluster_list)));
        telemetry.addData("angle", camera.getAprilTagAngle(camera.red_cluster_list));
        telemetry.addData("distance", camera.getDistanceFromAprilTag(camera.red_cluster_list));
        telemetry.addData("Pos", light.Pos);

    }




}
