package org.firstinspires.ftc.teamcode.Autos;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.commands.Commands.waitMs;
import static com.pedropathing.ivy.groups.Groups.deadline;
import static com.pedropathing.ivy.groups.Groups.race;
import static com.pedropathing.ivy.groups.Groups.sequential;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.api.Paths;
import com.pedropathing.api.PoseFactory;
import com.pedropathing.follower.Follower;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.teamcode.pedro.Constants;


// Robot Starting Position (from our drive team's perspective):
// Against the left wall (side of the lower starting hive)
// Near corner, not touching close wall
// Facing away from our drive team

// Function:
// Drives a little to the right to Park

// Purpose:
// Leave and park
// Stay out of alliance partner's way

// Red vs. Blue:
// No difference by alliance

@Autonomous
public class ComplexPathingTest extends OpMode {

    private Follower follower;
    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(56,9,90);
    private final Pose pose1 = poseFactory.of(12,30,255);
    private final Pose pose2 = poseFactory.of(9,9,270);
    private final Pose pose3 = poseFactory.of(24,87,270);
    private final Pose pose4 = poseFactory.of(63,135,270);
    private final Pose pose5 = poseFactory.of(56,120,0);
    private final Pose pose6 = poseFactory.of(12,124,0);
    public Path path1() {
        return Paths.line(start, pose1).linear(start, pose1);
    }
    public Path path2() {
        return Paths.line(pose1, pose2).linear(pose1, pose2);
    }
    public Path path3() {
        return Paths.line(pose2, pose3).linear(pose2, pose3);
    }
    public Path path4() {
        return Paths.line(pose3, pose4).linear(pose3, pose4);
    }
    public Path path5() {
        return Paths.line(pose4, pose5).linear(pose4, pose5);
    }
    public Path path6() {
        return Paths.line(pose5, pose6).linear(pose5, pose6);
    }
    private Command autoRoutine() {
        return sequential(
                follow(follower, path1()),
                race(
                    waitMs(4000),
                    follow(follower, path2())),
                follow(follower, path3()),
                follow(follower, path4()),
                follow(follower, path5()),
                follow(follower, path6())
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
