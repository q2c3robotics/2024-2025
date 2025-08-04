package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;


@TeleOp(name="Oddy_Mech_Test",group="Test")
@Disabled
public class OddyMechTest extends OpMode {

    SparkFunOTOS sparkfunOTOS;
    private Servo oddyServo;

    @Override
    public void init() {
        sparkfunOTOS = hardwareMap.get(SparkFunOTOS.class, "Oddy_Otos");
        oddyServo = hardwareMap.get(Servo.class, "Oddy_Servo");
        telemetry.addData("Test Started:  ","testing");
        configureOTOS();

    }

    private void configureOTOS()
    {
        sparkfunOTOS.setLinearUnit(DistanceUnit.INCH);
        sparkfunOTOS.setAngularUnit(AngleUnit.DEGREES);
        sparkfunOTOS.setOffset(new SparkFunOTOS.Pose2D(0,0,0));
        sparkfunOTOS.setLinearScalar(1.0);
        sparkfunOTOS.setAngularScalar(1.0);
        sparkfunOTOS.resetTracking();
        sparkfunOTOS.setPosition(new SparkFunOTOS.Pose2D(0,0,0));
        sparkfunOTOS.calibrateImu(255, true);
        telemetry.addData("Waiting for OTOS to finish calibrating", "...");
        telemetry.addData("seems to be done", ".");
        telemetry.update();
    }


    @Override
    public void loop() {
        SparkFunOTOS.Pose2D pos;
        if(gamepad2.a)
        {
            pos = sparkfunOTOS.getPosition();
            telemetry.addData("pressed:  ",  "gamepad2.a");
            telemetry.addData("X (inch)", pos.x);
            telemetry.addData("Y (inch)", pos.y);
            telemetry.addData("Yaw (degrees)", pos.h);
            telemetry.update();
            oddyServo.setPosition(0.4);
        }

        if(gamepad2.b)
        {
            pos = sparkfunOTOS.getPosition();
            telemetry.addData("pressed:  ",  "gamepad2.b");
            telemetry.addData("X (inch)", pos.x);
            telemetry.addData("Y (inch)", pos.y);
            telemetry.addData("Yaw (degrees)", pos.h);
            telemetry.update();
            oddyServo.setPosition(0.65);
        }
    }
}