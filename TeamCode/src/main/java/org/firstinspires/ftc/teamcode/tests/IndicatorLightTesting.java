package org.firstinspires.ftc.teamcode.tests;

import org.firstinspires.ftc.teamcode.subsystems.Camera;
import org.firstinspires.ftc.teamcode.subsystems.IndicatorLight;
import org.firstinspires.ftc.teamcode.subsystems.Risk;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class IndicatorLightTesting extends OpMode {

    IndicatorLight light;
//    Camera camera;


    public void init(){

        light = new IndicatorLight();
        light.init(hardwareMap);
//        camera = new Camera();
//        camera.init(hardwareMap, new double[]{0, 0, 0});

    }


    public void loop(){

//        if (gamepad1.a) {
//            light.setColor(IndicatorLight.Color.RED);
//        } else if (gamepad1.b) {
//            light.setColor(IndicatorLight.Color.ORANGE);
//        } else if (gamepad1.x) {
//            light.setColor(IndicatorLight.Color.YELLOW);
//        } else if (gamepad1.y) {
//            light.setColor(IndicatorLight.Color.GREEN);
//        } else if (gamepad2.a) {
//            light.setColor(IndicatorLight.Color.BLUE);
//        } else if (gamepad2.b) {
//            light.setColor(IndicatorLight.Color.PURPLE);
//        } else if (gamepad2.x) {
//            light.setColor(IndicatorLight.Color.WHITE);
//        } else {
//            light.setColor(IndicatorLight.Color.OFF);
//        }
//        if (gamepad1.right_trigger_pressed) {
//            light.riskLevel(Risk.calculateRisk(camera.getAprilTagAngle(camera.red_cluster_list), camera.getDistanceFromAprilTag(camera.red_cluster_list)));
//        }
//        light.increase(0.0003);

//        telemetry.addData("light pos", light.current_position);

    }




}
