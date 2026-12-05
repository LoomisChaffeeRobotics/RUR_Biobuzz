package org.firstinspires.ftc.teamcode.subsystems;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.vision.apriltag.AprilTagPoseFtc;
import org.openftc.apriltag.AprilTagPose;

import java.util.HashMap;
import java.util.Map;

public class Camera {
    //Class detects April Tags, finds robot's relative position, and determines which hive to shoot at. (team/tilt direction)
    public Limelight3A limelight;
//    Odometry odometry;
    HardwareMap hardwareMap;
    public double camera_height = 9;
    public double target_height = 50;

    public double camera_mounted_angle = 30;
    public double height_from_apriltag = target_height - camera_height;

    public int[] red_cluster_list = {30, 31, 32, 33, 34, 35, 36, 37};
    public int[] blue_cluster_list = {38, 39, 40, 41, 42, 43, 44, 45};


    public int[] red_audience_list = {30, 31, 32, 33};
    public int[] red_back_list = {34, 35, 36, 37};
    public int[] blue_audience_list = {38, 39, 40, 41};
    public int[] blue_back_list = {42, 43, 44, 45};

    public static int loopsSinceCheck = 0;
    //0 = Looking for april tags this loop

    public static double[] lastPos = new double[] {0, 0, 0};

    public static boolean canSeeTag = false;

    public void init(HardwareMap hardwareMap, double[] odometryParameters) {
        limelight = hardwareMap.get(Limelight3A.class, "limelight");
        limelight.setPollRateHz(100);
        limelight.pipelineSwitch(0);
        limelight.start();
//        odometry = new Odometry();
//        odometry.init(hardwareMap, odometryParameters);
    }

    public double getDistanceFromAprilTag(int[] cluster_list) {
//        double angleToGoalDegrees = camera_mounted_angle;
//        double angleToGoalRadians = Math.toRadians(angleToGoalDegrees);
//        double distance_from_apriltag = (target_height - camera_height) / Math.sin(angleToGoalRadians);

        double[] pos = getAprilTagPosition(cluster_list);


        if (Double.isNaN((pos[0] * pos[0]) + (pos[1] * pos[1]) + (pos[2] * pos[2])) || ((pos[0] * pos[0]) + (pos[1] * pos[1]) + (pos[2] * pos[2])) == 0) {
            pos = lastPos;
            return Math.sqrt((pos[0] * pos[0]) + (pos[1] * pos[1]) + (pos[2] * pos[2]));
        }
        else {
            lastPos = pos;
        }

        double distance_from_apriltag = Math.sqrt((pos[0] * pos[0]) + (pos[1] * pos[1]) + (pos[2] * pos[2]));

        return distance_from_apriltag;
    }

    public double[] getAprilTagPosition(int[] cluster_list) {

        if(loopsSinceCheck == 0){
            //only runs every couple of loops

            LLResult result = limelight.getLatestResult();
            if (result == null || !result.isValid()) {
                canSeeTag = false;
                return new double[]{0, 0, 0};
            }

            double x = 0;
            double y = 0;
            double z = 0;
            int matchingTagCount = 0;

            for (LLResultTypes.FiducialResult fr : result.getFiducialResults()) {
                for (int id : cluster_list) {
                    if (fr.getFiducialId() == id) {
                        Position p = fr.getTargetPoseCameraSpace().getPosition().toUnit(DistanceUnit.INCH);
                        x += p.x;
                        y += p.y;
                        z += p.z;
                        matchingTagCount++;
                        break;
                    }
                }
            }

            if (matchingTagCount > 0) {
                canSeeTag = true;
                return new double[]{
                        x / matchingTagCount,
                        y / matchingTagCount,
                        z / matchingTagCount
                };
            }

            canSeeTag = false;
        }
        return new double[]{0, 0, 0};
    }

    public double getAprilTagAngle(int[] cluster_list) {

        double[] pos = getAprilTagPosition(cluster_list);


        if (Double.isNaN((pos[0] * pos[0]) + (pos[1] * pos[1]) + (pos[2] * pos[2])) || ((pos[0] * pos[0]) + (pos[1] * pos[1]) + (pos[2] * pos[2])) == 0) {
            pos = lastPos;
        }
        else {
            lastPos = pos;
        }




        // angle assumes y is up/down, x is left/right
        double angle = Math.toDegrees(Math.atan2(pos[0], -pos[1]));

        return angle;

    }
}


// FUNCTIONALITY:
// needs to use Limelight camera sensor to get position of a specific aprilTag
// use aprilTagID to identify which april tag you are getting the distance from
// returns the April tag position [x, y, z]
