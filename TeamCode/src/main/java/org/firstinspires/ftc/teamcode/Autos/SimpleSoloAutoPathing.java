package org.firstinspires.ftc.teamcode.Autos;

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
import org.firstinspires.ftc.teamcode.subsystems.PollenLauncher;

@Autonomous
public class SimpleSoloAutoPathing extends OpMode {

    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    //Poses
    private final Pose start = poseFactory.of(56, 9, 90);
    private final Pose move = poseFactory.of(12, 65, 0);
    private final Pose park = poseFactory.of(9, 95, 0);


    //Paths
    public Path move() {
        return Paths.line(start, move).linear(start, move);
    }

    public Path park() {
        return Paths.line(move, park).constant(park);
    }



    private Command autoRoutine() {
        return sequential(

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
