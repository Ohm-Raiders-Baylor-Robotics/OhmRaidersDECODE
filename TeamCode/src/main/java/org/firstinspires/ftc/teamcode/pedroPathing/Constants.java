package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.control.FilteredPIDFCoefficients;
import com.pedropathing.control.PIDFCoefficients;
import com.pedropathing.follower.Follower;
import com.pedropathing.follower.FollowerConstants;
import com.pedropathing.ftc.FollowerBuilder;
import com.pedropathing.ftc.drivetrains.MecanumConstants;
import com.pedropathing.ftc.localization.constants.PinpointConstants;
import com.pedropathing.paths.PathConstraints;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Global;

public class Constants {
    public static FollowerConstants followerConstants = new FollowerConstants()
            .centripetalScaling(0.005)
            .translationalPIDFCoefficients(new PIDFCoefficients(0.1, 0, 0.01, 0.025))
            //.secondaryTranslationalPIDFCoefficients(new PIDFCoefficients(0.0525, 0, 0.005, 0.025))
            .useSecondaryTranslationalPIDF(false)
            //1. increase p until doesn't help anymore (0.1 is decent. We want ~0 overshoot, but fast to point. increasing p increases speed to point & overshoot)
            //d == "damping" so less oscilations
            //2. increase d until oscilations stop (still won't always reach target)
            //3. increase p and k preportionally to make them closer
            //i is like, how much it moves toward the target over a longer period, can cause overshoot but not long term oscilations as much
            //p can cause long term oscilations, should be stopped with d
            //order is tune p, then d, then i
            //other tuning instructions:
            //1. set p,i,d to 0 and increase f until robot starts to move (want it just bearly not moving)
            //2. tune p. should be around 0.1
            //3. tune d. should be 0.01, want no oscilations but not lethargic (increase makes more lethargic, less oscilations)
            //.secondaryHeadingPIDFCoefficients(new PIDFCoefficients(1.30, 0.01, 0.05, 0.025))
            .headingPIDFCoefficients(new PIDFCoefficients(2.25, 0, 0.15, 0.015))//secondary is for small error
            .useSecondaryHeadingPIDF(false)
            .useSecondaryHeadingPIDF(false)
            .drivePIDFCoefficients(new FilteredPIDFCoefficients(0.020, 0, 0.0001, 0.9,0.045))
            .forwardZeroPowerAcceleration(-40.126049875552276)
            .lateralZeroPowerAcceleration(-54.95330763205889)
            .mass(9.979032);

    //bStrength seems to decrease jerk, = how hard it breaks. bStart > = earlier breaking
    public static PathConstraints pathConstraints = new PathConstraints(0.99, 100, 2.0, 0.75);
    public static MecanumConstants driveConstants = new MecanumConstants()
            .maxPower(1)
            .xVelocity(68.07783856729823)
            .yVelocity(57.10451910063978)
            .rightFrontMotorName(Global.INSTANCE.getFRONT_RIGHT_MOTOR_NAME())
            .rightRearMotorName(Global.INSTANCE.getBACK_RIGHT_MOTOR_NAME())
            .leftRearMotorName(Global.INSTANCE.getBACK_LEFT_MOTOR_NAME())
            .leftFrontMotorName(Global.INSTANCE.getFRONT_LEFT_MOTOR_NAME())
            .leftFrontMotorDirection(DcMotorSimple.Direction.REVERSE)
            .leftRearMotorDirection(DcMotorSimple.Direction.REVERSE)
            .rightFrontMotorDirection(DcMotorSimple.Direction.FORWARD)
            .rightRearMotorDirection(DcMotorSimple.Direction.FORWARD);
    public static PinpointConstants localizerConstants = new PinpointConstants()
            .forwardPodY(3.5)//was +
            .strafePodX(3.625)//was -
            .distanceUnit(DistanceUnit.INCH)
            .hardwareMapName("pinpoint")
            .encoderResolution(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD)
            .forwardEncoderDirection(GoBildaPinpointDriver.EncoderDirection.REVERSED)//was r
            .strafeEncoderDirection(GoBildaPinpointDriver.EncoderDirection.REVERSED);//was f
    //first: get enc directions correct (just test forward/backward, left/right)
    //second: set PodY and PodX correct (get turning)
    public static Follower createFollower(HardwareMap hardwareMap) {
        return new FollowerBuilder(followerConstants, hardwareMap)
                .pathConstraints(pathConstraints)
                .mecanumDrivetrain(driveConstants)
                .pinpointLocalizer(localizerConstants)
                .build();
    }
}
