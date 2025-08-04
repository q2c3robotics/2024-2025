package org.firstinspires.ftc.teamcode;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.telemetry;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion;

public class Ll{

    Limelight3A limelight3A;
    Servo twister = null;
    DcMotor sliderExtenderMotor = null;
    Servo pincher = null;
    double CLOSE_CLAW = 0.30;
    double OPEN_CLAW = 0.00;
    double RIGHT_TWIST = 0.00;
    double CENTER_TWIST = 0.50;
    double LEFT_TWIST = 1.00;
    public Ll(Main main) {
        limelight3A = main.hardwareMap.get(Limelight3A.class, "limelight");
        limelight3A.pipelineSwitch(0);
        limelight3A.start();
        twister = main.hardwareMap.get(Servo.class, "Twister");
        pincher = main.hardwareMap.get(Servo.class, "Pincher");
        sliderExtenderMotor = main.hardwareMap.get(DcMotor.class, "Slider_Extender_Motor");
    }
    public void moveLl (Gamepad gamepad2){
        limelight3A.pipelineSwitch(1);
        LLResult llResult = limelight3A.getLatestResult();
        if(gamepad2.right_trigger >= 1){
            //Yes
            if(llResult != null){
               //
                if(llResult.isValid()) {
                //
                    if (0 <= llResult.getTx()) {
                        pincher.setPosition(CLOSE_CLAW);
                        sliderExtenderMotor.setPower(0);
                    }
                    else{
                        sliderExtenderMotor.setPower(.2);
                        pincher.setPosition(OPEN_CLAW);
                    }
                }
            }
            else{
                sliderExtenderMotor.setPower(.2);
                pincher.setPosition(OPEN_CLAW);
            }
        }
    }
}
