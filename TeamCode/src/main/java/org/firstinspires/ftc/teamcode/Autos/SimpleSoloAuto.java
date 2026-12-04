package org.firstinspires.ftc.teamcode.Autos;



// Robot Starting Position (from our drive team's perspective):
// Against the right wall (side of the upper starting hive)
// Robot's left wheels against tile seam in line with hive
// Facing the hive (left from our driver's perspective)

// Function:
// Shoots 4 preloaded pollen
// Parks
//(Can Push Alliance Partner)

// Purpose:
// Score the first tip, park
// Not complex, easy to get working
// Compatible with an alliance partner who does nothing

// Red vs. Blue:
// No difference by alliance

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.ivy.commands.Commands;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;
import org.firstinspires.ftc.teamcode.subsystems.Intake;
import org.firstinspires.ftc.teamcode.subsystems.Launcher;
import org.firstinspires.ftc.teamcode.subsystems.PollenLauncher;

@Autonomous
public class SimpleSoloAuto extends OpMode {

    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    //Poses
    private final Pose start = poseFactory.of(56, 8.9741, 90);
    private final Pose move = poseFactory.of(9, 65, 0);
    private final Pose park = poseFactory.of(9, 95, 0);


    //Paths
    public Path move() {
        return Paths.line(start, move).linear(start, move);
    }

    public Path park() {
        return Paths.line(move, park).constant(park);
    }
    Intake intake;

    PollenLauncher launcherClass;

    public double[] odometryConstants = {0, 0, 0};

    private double[] pollenTurretPower;

    Command intakeOn = Command.build()
            .setExecute(() -> intake.toggleIntake(true))
            .setDone(() -> (intake.intakeMotor.getPower() > 0));
    Command intakeOff = Command.build()
            .setExecute(() -> intake.toggleIntake(false))
            .setDone(() -> (intake.intakeMotor.getPower() == 0));
    //Commands
    Command spinUpPollen = Command.build()
            .setExecute(() -> launcherClass.toggleLauncher( pollenTurretPower, launcherClass.globalEpsilon, true))
            .setDone(() -> (launcherClass.isLauncherPowered( launcherClass.targetRPMList[0], launcherClass.globalEpsilon)));

    Command shootPollen = sequential(
            instant(() -> launcherClass.feedLauncher(launcherClass.targetRPMList, launcherClass.globalEpsilon, true, true)),
            Commands.waitMs(1000),
            instant(() -> launcherClass.feedLauncher(launcherClass.targetRPMList, launcherClass.globalEpsilon, false, false))
    );

    Command stopPollen = instant(() -> launcherClass.toggleLauncher( pollenTurretPower, launcherClass.globalEpsilon, false));


    private Command autoRoutine() {
        return sequential(
            intakeOn,
            spinUpPollen,
            shootPollen,
            stopPollen,
            intakeOff,
            //Shoot preloaded

            follow(follower, move()),
            follow(follower, park())
            //Move

        );
    }


    @Override
    public void init() {
        Scheduler.reset();
        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
        intake = new Intake();
        intake.init(hardwareMap);

        launcherClass = new PollenLauncher();
        launcherClass.init(hardwareMap);
        pollenTurretPower = launcherClass.interpolateLauncherPowerFromTable(
                launcherClass.pollen_distance_list,
                launcherClass.pollen_power_list,
                52,
                launcherClass.globalDelta);

    }

    @Override
    public void start() {
        schedule(autoRoutine());

    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();

    }


}
