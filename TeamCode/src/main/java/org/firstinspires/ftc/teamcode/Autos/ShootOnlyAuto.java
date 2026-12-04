package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.commands.Commands;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.PollenLauncher;

@Autonomous
public class ShootOnlyAuto extends OpMode {


    Intake intake;

    PollenLauncher launcherClass;

    public double[] odometryConstants = {0, 0, 0};

    private double[] pollenTurretPower;


    //Commands
    Command runIntake = instant(() -> intake.toggleIntake(true));

    Command stopIntake = instant(() -> intake.toggleIntake(false));

    Command spinUpPollen = Command.build()
            .setExecute(() -> launcherClass.toggleLauncher(pollenTurretPower, launcherClass.globalEpsilon, true))
            .setDone(() -> (launcherClass.isLauncherPowered(launcherClass.targetRPMList[0], launcherClass.globalEpsilon)));

    Command shootPollen = sequential(
            runIntake,
            instant(() -> launcherClass.feedLauncher(launcherClass.targetRPMList, launcherClass.globalEpsilon, true, true)),
            Commands.waitMs(2000),
            instant(() -> launcherClass.feedLauncher(launcherClass.targetRPMList, launcherClass.globalEpsilon, false, false)),
            stopIntake
    );

    Command stopPollen = instant(() -> launcherClass.toggleLauncher(pollenTurretPower, launcherClass.globalEpsilon, false));


    private Command autoRoutine() {
        return sequential(
                spinUpPollen,
                shootPollen,
                stopPollen
                //Shoot preloaded
        );
    }


    @Override
    public void init() {
        Scheduler.reset();
        intake = new Intake();
        intake.init(hardwareMap);

        launcherClass = new PollenLauncher();
        launcherClass.init(hardwareMap);
        pollenTurretPower = launcherClass.interpolateLauncherPowerFromTable(
                launcherClass.pollen_distance_list,
                launcherClass.pollen_power_list,
                54.87,
                launcherClass.globalDelta);

    }

    @Override
    public void start() {
        schedule(autoRoutine());

    }

    @Override
    public void loop() {
        Scheduler.execute();

    }


}
