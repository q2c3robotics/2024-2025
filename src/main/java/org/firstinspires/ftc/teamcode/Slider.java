package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.TouchSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

/**
 * This class contains the slider essentials.  It does not contain the claw.
 */
public class Slider {

    // declare and initialize objects and variables.
    private DcMotor sliderExtenderMotor = null;
    private DcMotor sliderInclinerMotor = null;
    private TouchSensor sliderZeroSensor = null;
    private TouchSensor inclineZeroSensor = null;
    ElapsedTime inclineTimer = new ElapsedTime();
    ElapsedTime extenderTimer = new ElapsedTime();
    boolean extend = true;
    boolean retract = true;
    boolean raise = true;
    boolean decline = true;
    private double ticks = 145.1;
    private Main myMain;
    int sliderInclinerPosition;
    int sliderExtenderPosition;
    private static int INCLINER_TOP_BUCKET_POSITION = -3000;
    private static double INCLINER_AUTO_UP_POWER = 1.0;
    private static int EXTENDER_TOP_BUCKET_POSITION = 1100;
    private static double EXTENDER_AUTO_UP_POWER = -0.8;
    private String string = "This is a String!!";

    // Constructor
    public Slider(Main main) {

        // Using Main for telemetry.
        myMain = main;

        // Set up motors.  Name strings must match up with the config activated on the Robot Controller.
        sliderExtenderMotor = main.hardwareMap.get(DcMotor.class, "Slider_Extender_Motor");
        sliderInclinerMotor = main.hardwareMap.get(DcMotor.class, "Slider_Incliner_Motor");
//        sliderZeroSensor = main.hardwareMap.get(TouchSensor.class, "Slider_Zero_Sensor");
//        inclineZeroSensor = main.hardwareMap.get(TouchSensor.class, "Incline_Zero_Sensor");

        // Set up base positions for motors.
        // Extender motor.
        sliderExtenderMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        sliderExtenderMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        // Incliner motor.
        sliderInclinerMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        sliderInclinerMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    public void moveSlider(Gamepad gamepad) {

        // Temporary telemetry for design help.
        myMain.telemetry.addData("Slider Position : ", sliderExtenderMotor.getCurrentPosition());
        myMain.telemetry.addData("Incline Position: ", sliderInclinerMotor.getCurrentPosition());
        myMain.telemetry.update();

        // Maybe here is where we put in and 'auto' extend and incline to position claw at correct
        // height for top basket drop.
//        if(gamepad.y) {
//            myMain.telemetry.addData("gamepad : ", "y pressed");
//            myMain.telemetry.update();
//            sliderInclinerMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            sliderExtenderMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
//            myMain.telemetry.addData("Slider RunMode set to: ", "RUN_USING_ENCODER");
//            myMain.telemetry.addData("Incline RunMode set to: ", "RUN_USING_ENCODER");
//
//            sliderInclinerMotor.setTargetPosition(INCLINER_TOP_BUCKET_POSITION);
//            sliderInclinerMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//            sliderInclinerMotor.setPower(INCLINER_AUTO_UP_POWER);
//
//            while (sliderInclinerMotor.isBusy()) {
//                // Display it for the driver.
//                myMain.telemetry.addData("inclinerMove:    Running to: ", INCLINER_TOP_BUCKET_POSITION);
//                myMain.telemetry.addData("                 Currently at: ", sliderInclinerMotor.getCurrentPosition());
//                myMain.telemetry.update();
//            }
//                if(sliderInclinerMotor.getCurrentPosition() < -2800) {
//                    extenderTimer.reset();
//                    sliderExtenderMotor.setTargetPosition(EXTENDER_TOP_BUCKET_POSITION);
//                    sliderExtenderMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                    sliderExtenderMotor.setPower(EXTENDER_AUTO_UP_POWER);

//                    while ((extenderTimer.seconds() < 5) && (sliderExtenderMotor.isBusy())) {
//                        // Display it for the driver.
//                        myMain.telemetry.addData("extenderMove:    Running to: ", EXTENDER_TOP_BUCKET_POSITION);
//                        myMain.telemetry.addData("                 Currently at: ", sliderExtenderMotor.getCurrentPosition());
//                        myMain.telemetry.update();
//                    }
//
//            if(sliderInclinerMotor.getCurrentPosition() < -2800) {
//                extenderTimer.reset();
//                sliderExtenderMotor.setTargetPosition(EXTENDER_TOP_BUCKET_POSITION);
//                sliderExtenderMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
//                sliderExtenderMotor.setPower(EXTENDER_AUTO_UP_POWER);
//
//                while ((extenderTimer.seconds() < 5) && (sliderExtenderMotor.isBusy())) {
//                    // Display it for the driver.
//                    myMain.telemetry.addData("extenderMove:    Running to: ", EXTENDER_TOP_BUCKET_POSITION);
//                    myMain.telemetry.addData("                 Currently at: ", sliderExtenderMotor.getCurrentPosition());
//                    myMain.telemetry.update();
//                }
//            }
//
//            try {
//                Thread.sleep(5000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
//
//            sliderInclinerMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//            sliderExtenderMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
//            myMain.telemetry.addData("Slider RunMode set to: ", "RUN_WITHOUT_ENCODER");
//            myMain.telemetry.addData("Incline RunMode set to: ", "RUN_WITHOUT_ENCODER");
//            myMain.telemetry.update();
//        }

        // Just move the motors with default inputs for now.
        sliderInclinerMotor.setPower(gamepad.right_stick_y);

        if(sliderInclinerMotor.getCurrentPosition() < -2600){
            sliderExtenderMotor.setPower(gamepad.left_stick_y * -.75);
        }
        else{
            if(sliderExtenderMotor.getCurrentPosition() < 500){
                sliderExtenderMotor.setPower(gamepad.left_stick_y *-.5);
            }
            else {
                sliderExtenderMotor.setPower(0);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                sliderExtenderMotor.setPower(gamepad.left_stick_y * 0.30);
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        if(gamepad.dpad_right){
            sliderExtenderMotor.setPower(.5);
        }
        if(gamepad.dpad_left){
            sliderExtenderMotor.setPower(-.5);
        }
        if(gamepad.dpad_up){
            sliderInclinerMotor.setPower(-.5);
        }
        if(gamepad.dpad_down){
            sliderInclinerMotor.setPower(.5);
        }
    }
}