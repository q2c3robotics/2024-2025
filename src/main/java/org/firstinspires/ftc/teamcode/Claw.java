package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;

/**
 * This class contains the slider essentials.  It does not contain the claw.
 */
public class Claw {

    // declare and initialize the two slider motors.
    private Servo twister = null;
    private Servo pincher = null;
//    private Main myMain;
    private static double CLOSE_CLAW = 0.30;
    private static double OPEN_CLAW = 0.00;
    private static double RIGHT_TWIST = 0.00;
    private static double CENTER_TWIST = 0.50;
    private static double LEFT_TWIST = 1.00;


    // Constructor
    public Claw(Main main) {
        // Set up motors.  Name strings must match up with the config activated on the Robot Controller.
        twister = main.hardwareMap.get(Servo.class, "Twister");
        pincher = main.hardwareMap.get(Servo.class, "Pincher");
//        myMain = main;
    }

    public void moveClaw(Gamepad gamepad) {

        if(gamepad.left_bumper){
            pincher.setPosition(OPEN_CLAW);
        }
        if(gamepad.right_bumper){
            pincher.setPosition(CLOSE_CLAW);
        }
        if(gamepad.b){
            twister.setPosition(RIGHT_TWIST);
        }
        if(gamepad.a){
            twister.setPosition(CENTER_TWIST);
        }
        if(gamepad.x) {
            twister.setPosition(LEFT_TWIST);
        }
    }
}