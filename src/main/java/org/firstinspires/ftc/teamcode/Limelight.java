package org.firstinspires.ftc.teamcode;

import static java.lang.Thread.sleep;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.hardware.limelightvision.LLResultTypes;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;
import java.util.List;


@TeleOp
 public class Limelight extends OpMode {
 Limelight3A limelight3A;
    private Servo twister = null;
    private DcMotor sliderExtenderMotor = null;
    private Servo pincher = null;
    private static double CLOSE_CLAW = 0.30;
    private static double OPEN_CLAW = 0.00;
    private static double RIGHT_TWIST = 0.00;
    private static double CENTER_TWIST = 0.50;
    private static double LEFT_TWIST = 1.00;

 @Override
 public void init() {
     limelight3A = hardwareMap.get(Limelight3A.class, "limelight");
 }
 public void start(){
     limelight3A.pipelineSwitch(0);
     limelight3A.start();
     twister = hardwareMap.get(Servo.class, "Twister");
     pincher = hardwareMap.get(Servo.class, "Pincher");
     sliderExtenderMotor = hardwareMap.get(DcMotor.class, "Slider_Extender_Motor");

     sliderExtenderMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
     sliderExtenderMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
 }
 @Override
 public void loop() {
     limelight3A.pipelineSwitch(1);
     LLResult llResult = limelight3A.getLatestResult();
     if(llResult != null) {
         telemetry.addData("Pipeline Num", llResult.getPipelineIndex());
         if (llResult.isValid()) {
             telemetry.addData("Tx", llResult.getTx());
             telemetry.addData("Ty", llResult.getTy());
             telemetry.addData("Ta", llResult.getTa());

             if (7.3 < llResult.getTx()) {
                 pincher.setPosition(CLOSE_CLAW);
                 sliderExtenderMotor.setPower(0);

             }
         }
         else{
             pincher.setPosition(OPEN_CLAW);
//             int new_position = sliderExtenderMotor.getCurrentPosition() + 15;
             sliderExtenderMotor.setPower(.2);
//             sliderExtenderMotor.setTargetPosition(new_position);
//             sliderExtenderMotor.setPower(.2);
//             sliderExtenderMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
         }
     }
//     int new_position = sliderExtenderMotor.getCurrentPosition() + 15;
//     sliderExtenderMotor.setTargetPosition(new_position);
//     sliderExtenderMotor.setPower(.2);
//     sliderExtenderMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
 }
}