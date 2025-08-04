package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.DcMotor;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import com.qualcomm.hardware.sparkfun.SparkFunOTOS;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class FieldOrientator {
    SparkFunOTOS sparkfunOTOS;
    private DcMotor leftFrontMotor = null;
    private DcMotor leftRearMotor = null;
    private DcMotor rightFrontMotor = null;
    private DcMotor rightRearMotor = null;
    Main myMain;

    public FieldOrientator(Main main){
        myMain = main;
        sparkfunOTOS = main.hardwareMap.get(SparkFunOTOS.class, "Oddy");
        configureOTOS();

        leftFrontMotor = main.hardwareMap.get(DcMotor.class, "Left_Front_Motor");
        leftRearMotor = main.hardwareMap.get(DcMotor.class, "Left_Rear_Motor");
        rightFrontMotor = main.hardwareMap.get(DcMotor.class, "Right_Front_Motor");
        rightRearMotor = main.hardwareMap.get(DcMotor.class,"Right_Rear_Motor");


//        leftFrontMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        leftRearMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        rightFrontMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
//        rightRearMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

//        leftFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        leftRearMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        rightFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//        rightRearMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }
    private void configureOTOS() {
        sparkfunOTOS.setLinearUnit(DistanceUnit.INCH);
        sparkfunOTOS.setAngularUnit(AngleUnit.DEGREES);
        sparkfunOTOS.setOffset(new SparkFunOTOS.Pose2D(0, 0, 0));
        sparkfunOTOS.setLinearScalar(1.0);
        sparkfunOTOS.setAngularScalar(1.0);
        sparkfunOTOS.resetTracking();
        sparkfunOTOS.setPosition(new SparkFunOTOS.Pose2D(0,0,0));
        sparkfunOTOS.calibrateImu(255, false);
        //myMain.telemetry.addData("Samples left to calibrate", sparkfunOTOS.getImuCalibrationProgress());
    }

    public void OrientAndDrive(Gamepad gamepad1) {

        //double forward = gamepad1.left_stick_y; // for backup robot
        double forward = -gamepad1.left_stick_y; // for comp robot
        double strafe = gamepad1.left_stick_x;
        double twist = -gamepad1.right_stick_x;

        if((Math.abs(forward) < 0.05 ) && (Math.abs(strafe) < 0.05) && (Math.abs(twist) < 0.05)) {
            if(gamepad1.dpad_up){
                forward = 0.7;
            } else if (gamepad1.dpad_down) {
                forward = -0.7;
            }

            if(gamepad1.dpad_left){
                strafe = -0.9;
            } else if (gamepad1.dpad_right) {
                strafe = 0.9;
            }
        }

        SparkFunOTOS.Pose2D position = sparkfunOTOS.getPosition();
        double heading = position.h;

        /* double temp = forward * Math.cos(heading) + strafe * Math.sin(heading);
        strafe = forward * Math.sin(heading) + strafe * Math.cos(heading);
        forward = temp;
        */

        double[] speeds = {
                (forward - strafe + twist),
                (-forward - strafe + twist),
                (forward + strafe + twist),
                (-forward + strafe + twist)
        };

        double speeds0 = speeds[0] * Math.abs(speeds[0]) * .5;
        double speeds1 = speeds[1] * Math.abs(speeds[1]) * .5;
        double speeds2 = speeds[2] * Math.abs(speeds[2]) * .5;
        double speeds3 = speeds[3] * Math.abs(speeds[3]) * .5;

        double max = Math.abs(speeds[0]);
        for(int i = 0; i < speeds.length; i++) {
            if ( max < Math.abs(speeds[i]) ) max = Math.abs(speeds[i]);
        }

        if (max > 1) {
            for (int i = 0; i < speeds.length; i++) speeds[i] /= max;
        }

        leftFrontMotor.setPower(speeds0);
        rightFrontMotor.setPower(speeds1);
        leftRearMotor.setPower(speeds2);
        rightRearMotor.setPower(speeds3);

        SparkFunOTOS.Pose2D pos = sparkfunOTOS.getPosition();
        myMain.telemetry.addData("X (inch)", position.x);
        myMain.telemetry.addData("Y (inch)", position.y);
        myMain.telemetry.addData("Heading (degrees)", position.h);
        myMain.telemetry.update();
    }
}