package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;


@TeleOp(name="HangingMechanism",group="Test")
@Disabled
public class HangingMechanismPrototype extends OpMode {

    DcMotor rightPullUpMotor;
    DcMotor leftPullUpMotor;

    @Override
    public void init() {
        rightPullUpMotor = hardwareMap.get(DcMotor.class,"right_pullup_motor");
        leftPullUpMotor = hardwareMap.get(DcMotor.class,"left_pullup_motor");

        rightPullUpMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        leftPullUpMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        rightPullUpMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftPullUpMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        rightPullUpMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        leftPullUpMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
    }

    @Override
    public void loop() {
        rightPullUpMotor.setPower(gamepad1.left_stick_y);
        leftPullUpMotor.setPower(gamepad1.right_stick_y);

        telemetry.addData("RightPulluUpPosition: ", rightPullUpMotor.getCurrentPosition());
        telemetry.addData("LeftPullUpPosition: ", leftPullUpMotor.getCurrentPosition());

        telemetry.update();
    }
}
