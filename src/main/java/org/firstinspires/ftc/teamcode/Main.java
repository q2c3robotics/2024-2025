package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


@TeleOp(name="Comp_Code", group="Comp")
public class Main extends OpMode {

    /*
     * This tests creating and using other classes.
     */

    // Declare objects
    Slider mySlider;
    Drive myDrive;
    Claw myClaw;
    Hanging myHanging;
    FieldOrientator myOrientator;
    Ll myLimelight;

    @Override
    public void init() {

        mySlider = new Slider(this);
        myDrive = new Drive(this);
        myClaw = new Claw(this);
        myHanging = new Hanging(this);
        myOrientator = new FieldOrientator( this);
        myLimelight = new Ll(this);
    }

    @Override
    public void loop() {
        myOrientator.OrientAndDrive(gamepad1);
        mySlider.moveSlider(gamepad2);
        myClaw.moveClaw(gamepad2);
        myHanging.beginHang(gamepad1,gamepad2);
        myHanging.finishHang(gamepad1,gamepad2);
        myLimelight.moveLl(gamepad2);
        try {
            Thread.sleep(30);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}