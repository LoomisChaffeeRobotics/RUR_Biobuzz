package org.firstinspires.ftc.teamcode.tests;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.gamepad1;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.subsystems.PollenLauncher;

@TeleOp
public class RunTurretTest extends OpMode{


    PollenLauncher launcherClass;

    @Override
    public void init() {

        launcherClass = new PollenLauncher();
        launcherClass.init(hardwareMap);

    }

    @Override
    public void loop() {

        launcherClass.toggleLauncher(
                launcherClass.interpolateLauncherPowerFromTable(
                        launcherClass.pollen_distance_list,
                        launcherClass.pollen_power_list,
                        54.8,
                        launcherClass.globalDelta),
                launcherClass.globalEpsilon,
                true);

        }

    }
