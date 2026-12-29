package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Camera;
import org.firstinspires.ftc.teamcode.subsystems.Drive;
import org.firstinspires.ftc.teamcode.subsystems.IndicatorLight;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Odometry;
import org.firstinspires.ftc.teamcode.subsystems.PollenLauncher;
import org.firstinspires.ftc.teamcode.subsystems.Risk;

@TeleOp
public class PollenMain extends OpMode {
    //Main OpMode run in TeleOp without Nectar.

    Intake intake;
    Drive drive;
    PollenLauncher launcherClass;
    Camera camera;
    Odometry odometry;
    IndicatorLight light;

    public double[] odometryConstants = {0, 0, 0};
    double distanceToAprilTag = 0;

    double hyp_distance = 0;
    double projectionDistance;
    int targetAprilTagID = 1;

    boolean a2Pressed = false;
    boolean x1Pressed = false;

    boolean isRed = true;

    @Override
    public void init() {
        // in init(),
        // get intake hardware (hardware.get()),
        // in loop(),
        // make so that: pressing A key -> toggleIntake,
        // with correct parameters passed in


        drive = new Drive();
        drive.init(hardwareMap);

        intake = new Intake();
        intake.init(hardwareMap);

        launcherClass = new PollenLauncher();
        launcherClass.init(hardwareMap);

        camera = new Camera();
        camera.init(hardwareMap, odometryConstants);

        odometry = new Odometry();
        odometry.init(hardwareMap, odometryConstants);

        light = new IndicatorLight();
        light.init(hardwareMap);
    }

    @Override
    public void loop() {
        if (gamepad1.left_trigger_pressed || gamepad2.left_trigger_pressed) {
            intake.intakeMotor.setPower(-1);
            launcherClass.pollen_launcher.setPower(-1);
            launcherClass.pollen_servo.setPower(1);
            launcherClass.turret_feeder.setPower(-1);
            intake.transferMotor.setPower(-1);
        } else {
            intake.toggleIntake(gamepad1.right_trigger_pressed || gamepad2.right_trigger_pressed);

        }
        camera.loopsSinceCheck = (camera.loopsSinceCheck + 1) % 10;
        //only checks limelight every 10 loops

        //make sure to differentiate by color/team!!!!!!
        if (gamepad1.startWasPressed()) {
            odometry.resetYaw();
        }

        hyp_distance = camera.getDistanceFromAprilTag((isRed ? camera.red_cluster_list : camera.blue_cluster_list));

        projectionDistance = Math.sqrt(Math.max((hyp_distance * hyp_distance) - (camera.height_from_apriltag * camera.height_from_apriltag), 0));


//        if (gamepad1.left_trigger_pressed){
//            this.init();
//            this.loop();
//        }




        drive.driveUpdateFromGamepadInput(
                (double) gamepad1.left_stick_x,
                (double) -gamepad1.left_stick_y,
                (gamepad1.x ? drive.turnToHive(isRed ? 1 : 0) : (double) gamepad1.right_stick_x),
                odometry.getRobotAngle(),
                gamepad1.b);


        //launcher handling
        // pollen launcher

        launcherClass.toggleLauncher(
                launcherClass.interpolateLauncherPowerFromTable(
                        launcherClass.pollen_distance_list,
                        launcherClass.pollen_power_list,
                        projectionDistance,
                        launcherClass.globalDelta),
                launcherClass.globalEpsilon,
                a2Pressed);

        if (gamepad2.aWasPressed()) {
            a2Pressed = !a2Pressed;
        }

//        telemetry.addData("current camera change angle:", camera.getAprilTagAngle(isRed ? camera.red_cluster_list : camera.blue_cluster_list));
        telemetry.addData("robot angle", odometry.getRobotAngle());
        telemetry.addData("projection distanxe shahahaha", projectionDistance);
//        if (gamepad2.right_bumper) {
//
//            launcherClass.feederPower += 0.001;
//        }
//        else if (gamepad2.left_bumper) {
//            launcherClass.feederPower -= 0.001;
//        }

        //feeder for turret
        launcherClass.feedLauncher(launcherClass.targetRPMList, launcherClass.globalEpsilon, gamepad2.y, gamepad2.x);

        //selecting team
        if (gamepad2.dpadUpWasPressed()){
            isRed = true;
        } else if (gamepad2.dpadDownWasPressed()){
            isRed = false;
        }

//        light.riskLevel(Risk.calculateRisk(camera.getAprilTagAngle((isRed ? camera.red_cluster_list : camera.blue_cluster_list)),camera.getDistanceFromAprilTag((isRed ? camera.red_cluster_list : camera.blue_cluster_list))));

//        if (a2Pressed){
//            if (launcherClass.isLauncherPowered(launcherClass.targetRPMList[0], launcherClass.globalEpsilon)){
//                light.setLight2(0.611);
//            } else {
//                light.setLight2(0.722);
//            }
//        } else {
//            light.setLight2(0);
//        }


        telemetry.addData("Feeder Power: ", launcherClass.feederPower);
//        telemetry.addData("Decay * Camera Angle", drive.turnToHive(isRed ? 1 : 0));
        telemetry.addData("launcher velocity", launcherClass.pollen_launcher.getVelocity());
        telemetry.addData("target velocity", launcherClass.lastVelocity);

        telemetry.addLine();
        telemetry.addLine();

        telemetry.addLine("Drive Coach Information:");

        telemetry.addLine();

        telemetry.addData("Team: ", (isRed ? "Red" : "Blue"));
        telemetry.addData("Turret On: ", a2Pressed);
        telemetry.addData("Turret Up to Speed: ", launcherClass.isLauncherPowered(launcherClass.targetRPMList[0], launcherClass.globalEpsilon));
//        telemetry.addData("Angle Offset: ", camera.getAprilTagAngle((isRed ? camera.red_cluster_list : camera.blue_cluster_list)));


        telemetry.update();

    }
    
}