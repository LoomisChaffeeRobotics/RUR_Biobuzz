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
import static com.pedropathing.ivy.groups.Groups.repeat;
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
import org.firstinspires.ftc.teamcode.subsystems.FlowerBumper;
import org.firstinspires.ftc.teamcode.subsystems.Launcher;
import org.firstinspires.ftc.teamcode.subsystems.PollenLauncher;

@Autonomous
public class ShootBumpAuto extends OpMode {

    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    //Poses
    private final Pose start = poseFactory.of(62, 9, 90);
    private final Pose cross = poseFactory.of(62, 115, 90);
    private final Pose set = poseFactory.of(48, 130, 0);
    private final Pose bump = poseFactory.of(46, 130, 0);
    private final Pose loop = poseFactory.of(48, 130, 0);
    private final Pose loopControl1 = poseFactory.of(47, 125, 0);
    private final Pose park = poseFactory.of(9, 120, 0);
    private final Pose parkControl1 = poseFactory.of(48, 120, 0);


    //Paths
    public Path cross() {
        return Paths.line(start, cross).constant(cross);
    }

    public Path set() {
        return Paths.line(cross, set).linear(cross, set);
    }

    public Path bump() {
        return Paths.line(set, bump).constant(bump);
    }

    public Path wrap() {
        return Paths.curve(set, loopControl1, loop).constant(loop);
    }

    public Path park() {
        return Paths.curve(loop, parkControl1, park).constant(park);
    }





    PollenLauncher launcherClass;
    FlowerBumper bumper;

    public double[] odometryConstants = {0, 0, 0};

    private double[] pollenTurretPower;


    //Commands
    Command spinUpPollen = Command.build()
            .setExecute(() -> launcherClass.toggleLauncher(pollenTurretPower, launcherClass.globalEpsilon, true))
            .setDone(() -> (launcherClass.isLauncherPowered(launcherClass.targetRPMList[0], launcherClass.globalEpsilon)));

    Command shootPollen = sequential(
            instant(() -> launcherClass.feedLauncher(launcherClass.targetRPMList, launcherClass.globalEpsilon, true, true)),
            Commands.waitMs(2000),
            instant(() -> launcherClass.feedLauncher(launcherClass.targetRPMList, launcherClass.globalEpsilon, false, false))
    );

    Command stopPollen = instant(() -> launcherClass.toggleLauncher(pollenTurretPower, launcherClass.globalEpsilon, false));

    Command extend = instant(() -> bumper.extend());

    Command retract = instant(() -> bumper.retract());


    private Command autoRoutine() {
        return sequential(

                spinUpPollen,
                shootPollen,
                stopPollen,
                //Shoot preloaded

                follow(follower, cross()),

                extend,

                follow(follower, set()),

                repeat(sequential(follow(follower, bump()), follow(follower, wrap())),4),

                retract,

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

        launcherClass = new PollenLauncher();
        launcherClass.init(hardwareMap);

        bumper = new FlowerBumper();
        bumper.init(hardwareMap);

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
        follower.update();
        Scheduler.execute();

    }


}
