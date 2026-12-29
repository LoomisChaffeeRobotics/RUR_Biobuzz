package org.firstinspires.ftc.teamcode.tests;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.subsystems.Drive;
import org.firstinspires.ftc.teamcode.subsystems.Odometry;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.vision.apriltag.AprilTagClusterDetection;

@TeleOp
public class OdometryOffsetsTesting extends OpMode {


    Odometry odometry;
    Drive drive;

    double xStart = 0;
    double yStart = 0;
    double headingStart = 0;

    double xChange = 0;
    double yChange = 0;
    double headingChange = 0;

    double xOffsetNew = 0;
    double yOffsetNew = 0;

    double xOffsetCurrent = 0;
    double yOffsetCurrent = 0;

    @Override
    public void init() {
        odometry = new Odometry();
        odometry.init(hardwareMap, new double[] {0,0,0});
        drive = new Drive();
        drive.init(hardwareMap);

        odometry.changeOffsets(0, 0);

    }

    @Override
    public void loop() {

        drive.driveUpdateFromGamepadInput(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x, odometry.getRobotAngle(), gamepad1.b);

        if (gamepad1.aWasPressed()) {
            xStart = odometry.getRobotPosition()[0];
            yStart = odometry.getRobotPosition()[1];
            headingStart = odometry.getRobotAngle();

        } else if (gamepad1.bWasPressed()) {
            xChange = odometry.getRobotPosition()[0] - xStart;
            yChange = odometry.getRobotPosition()[1] - yStart;
            headingChange = odometry.getRobotAngle() - headingStart;

        } else if (gamepad1.xWasPressed()) {
            xOffsetNew = (360 * xChange) / (2 * Math.PI * headingChange);
            yOffsetNew = (360 * yChange) / (2 * Math.PI * headingChange);

        } else if (gamepad1.yWasPressed()) {
            odometry.changeOffsets(xOffsetNew, yOffsetNew);
            xOffsetCurrent = xOffsetNew;
            yOffsetCurrent = yOffsetNew;

        }


        telemetry.addData("Robot X: ", odometry.getRobotPosition()[0]);
        telemetry.addData("Robot Y: ", odometry.getRobotPosition()[1]);
        telemetry.addData("Robot Heading: ", odometry.getRobotAngle());

        telemetry.addData("X Change: ", xChange);
        telemetry.addData("Y Change: ", yChange);
        telemetry.addData("Heading Change: ", headingChange);

        telemetry.addData("Current x Offset: ", xOffsetCurrent);
        telemetry.addData("Current y Offset: ", yOffsetCurrent);

        telemetry.update();

    }
}
