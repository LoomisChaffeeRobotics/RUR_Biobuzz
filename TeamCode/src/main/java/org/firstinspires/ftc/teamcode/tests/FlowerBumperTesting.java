package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.subsystems.Drive;
import org.firstinspires.ftc.teamcode.subsystems.FlowerBumper;

public class FlowerBumperTesting extends OpMode {

    Drive drive;
    FlowerBumper bumper;

    double pos = 0.5;

    @Override
    public void init() {

        drive = new Drive();
        drive.init(hardwareMap);

        bumper = new FlowerBumper();
        bumper.init(hardwareMap);

    }

    @Override
    public void loop() {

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

        bumper.go(pos);

        telemetry.addData("Position: ", pos);
        telemetry.update();

    }

}
