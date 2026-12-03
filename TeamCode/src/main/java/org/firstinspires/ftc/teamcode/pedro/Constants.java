package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.pedropathing.tuning.autotune.Procedure;
import com.pedropathing.tuning.autotune.Tuner;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.pedro.procedures.MecanumTuner;

public class Constants {

    //uncomment when constants are done

    public static Follower create(HardwareMap h) {
//       return new Follower(
////                new PinpointLocalizer(h, localizerConfig),
////////                new Mecanum(h, drivetrainConfig),
////////                new Foresight(foresightConfig)
////        );
        return null;
    }

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("frontLeft");
        c.frontRightName.set("frontRight");
        c.backLeftName.set("backLeft");
        c.backRightName.set("backRight");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("pinpoint");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(-3.4029980156365345);
        c.yPodOffset.set(0.2533885813134862);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.8371753217203521);
                Controller secondaryTranslationalForward = Controller.proportional(0.3093139116390844);
                Controller primaryTranslationalLateral = Controller.proportional(-3080793.7257115985);
                Controller secondaryTranslationalLateral = Controller.proportional(-1138270.9613259698);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.015605055089979796));
                c.brake.set(Controller.proportionalFeedforward(0.013264296826482827));

                c.headingFeedback.set(Controller.proportional(26.848312078554866));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.07715414940331837, 0.010980650767147215));

                c.linearBrakeCoefficients.set(Matrix.diag(0.06724021847382863, 0.0568449601156529));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.004505248126717957, 0.0030496458686359207));

                c.maxAchievableForwardVelocity.set(56.75251826953691);
                c.maxAchievableStrafeVelocity.set(38.32875941282731);
                c.naturalForwardDeceleration.set(54.524231364643605);
                c.naturalStrafeDeceleration.set(81.74632277328006);
            }
    );

}