package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.hardware.TouchSensor;

/**
 * This class contains the slider essentials.  It does not contain the claw.
 */
public class Hanging {

    // declare and initialize objects and variables.
    private DcMotor leftHang;
    private DcMotor rightHang;
    private Main myMain;
    int beginHang = 10190;
    int finishHang = 60;
    ElapsedTime timer = new ElapsedTime();

    // Constructor
    public Hanging(Main main) {

        // Using Main for telemetry.
        myMain = main;

        // Set up motors.  Name strings must match up with the config activated on the Robot Controller.
        leftHang = main.hardwareMap.get(DcMotor.class, "Left_Hang");
        rightHang = main.hardwareMap.get(DcMotor.class, "Right_Hang");

        // Set up base positions for motors.
        // Extender motor.
        leftHang.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        // Incliner motor.
        rightHang.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
    }



    public void BeginHang(Gamepad gamepad) {

        // Temporary telemetry for design help.
        myMain.telemetry.addData("Left Hang Position ", leftHang.getCurrentPosition());
        myMain.telemetry.addData("Right Hang Position: ", rightHang.getCurrentPosition());
        myMain.telemetry.update();

        // Just move the motors with default inputs for now.
    }

    public void beginHang(Gamepad gamepad1, Gamepad gamepad2) {
        if(gamepad1.back && gamepad2.back){
            rightHang.setTargetPosition(beginHang);
            leftHang.setTargetPosition(beginHang);
            rightHang.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            leftHang.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            rightHang.setPower(1);
            leftHang.setPower(1);
        }
    }

    public void finishHang(Gamepad gamepad1, Gamepad gamepad2){
        if(gamepad1.start && gamepad2.start){
            rightHang.setTargetPosition(finishHang);
            leftHang.setTargetPosition(finishHang);
            rightHang.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            leftHang.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            rightHang.setPower(1);
            leftHang.setPower(1);
        }
    }
}
