package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;

/**
 * This class contains the dirve essentials.
 */
public class Drive {

    // declare and initialize the drive base motors.
    private DcMotor leftFrontMotor = null;
    private DcMotor leftRearMotor = null;
    private DcMotor rightFrontMotor = null;
    private DcMotor rightRearMotor = null;
    private Main myMain;

    // Constructor
    public Drive(Main main) {

        // Set up motors.  Name strings must match up with the config activated on the Robot Controller.
        leftFrontMotor = main.hardwareMap.get(DcMotor.class, "Left_Front_Motor");
        leftRearMotor = main.hardwareMap.get(DcMotor.class, "Left_Rear_Motor");
        rightFrontMotor = main.hardwareMap.get(DcMotor.class, "Right_Front_Motor");
        rightRearMotor = main.hardwareMap.get(DcMotor.class,"Right_Rear_Motor");
        myMain = main;

        leftFrontMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftRearMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightRearMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftRearMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightRearMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
    }

    public void MoveDriveBase(Gamepad gamepad1) {

        double drive = -gamepad1.left_stick_y;
        double strafe = gamepad1.left_stick_x;
        double twist = -gamepad1.right_stick_x;


//        if((Math.abs(drive) < 0.05 ) && (Math.abs(strafe) < 0.05) && (Math.abs(twist) < 0.05)) {
//            if(gamepad1.dpad_up){
//                drive = 0.7;
//            } else if (gamepad1.dpad_down) {
//                drive = -0.7;
//            }
//
//            if(gamepad1.dpad_left){
//                strafe = -0.9;
//            } else if (gamepad1.dpad_right) {
//                strafe = 0.9;
//            }
//        }
//
//        double[] speeds = {
//                (drive - strafe + twist),
//                (-drive - strafe + twist),
//                (drive + strafe + twist),
//                (-drive + strafe + twist)
//        };
//
//        double speeds0 = speeds[0] * Math.abs(speeds[0])*.4;
//        double speeds1 = speeds[1] * Math.abs(speeds[1])*.4;
//        double speeds2 = speeds[2] * Math.abs(speeds[2])*.4;
//        double speeds3 = speeds[3] * Math.abs(speeds[3])*.4;
//
//        double max = Math.abs(speeds[0]);
//        for(int i = 0; i < speeds.length; i++) {
//            if ( max < Math.abs(speeds[i]) ) max = Math.abs(speeds[i]);
//        }
//
//        if (max > 1) {
//            for (int i = 0; i < speeds.length; i++) speeds[i] /= max;
//        }
//
//        leftFrontMotor.setPower(speeds0);
//        rightFrontMotor.setPower(speeds1);
//        leftRearMotor.setPower(speeds2);
//        rightRearMotor.setPower(speeds3);

    }

}