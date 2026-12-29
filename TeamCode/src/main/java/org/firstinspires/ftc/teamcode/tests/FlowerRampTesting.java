package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.Drive;
import org.firstinspires.ftc.teamcode.subsystems.FlowerRamp;
import org.firstinspires.ftc.teamcode.subsystems.Odometry;

@TeleOp
public class FlowerRampTesting extends OpMode {

    Drive drive;
    Odometry odometry;
    FlowerRamp ramp;

    public double pos = 0.5;

    public double[] odometryConstants = {0, 0, 0};

    @Override
    public void init() {

        drive = new Drive();
        drive.init(hardwareMap);

        odometry = new Odometry();
        odometry.init(hardwareMap, odometryConstants);

        ramp = new FlowerRamp();
        ramp.init(hardwareMap);

    }

    @Override
    public void loop() {

        drive.driveUpdateFromGamepadInput(gamepad1.left_stick_x, -gamepad1.left_stick_y, gamepad1.right_stick_x, odometry.getRobotAngle(), gamepad1.b);

        //Can Hold
        if (gamepad1.a){
            pos += 0.01;
        }

        if (gamepad1.b){
            pos -= 0.01;
        }

        //Cannot Hold
        if (gamepad1.xWasPressed()){
            pos += 0.01;
        }

        if (gamepad1.yWasPressed()){
            pos -= 0.01;
        }

        ramp.go(pos);

        telemetry.addData("Position: ", pos);
        telemetry.update();

    }

}
