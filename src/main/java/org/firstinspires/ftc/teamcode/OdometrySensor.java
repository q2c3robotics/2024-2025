package org.firstinspires.ftc.teamcode;


import com.qualcomm.hardware.sparkfun.SparkFunOTOS;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class OdometrySensor {
    SparkFunOTOS sparkfunOTOS;
    private Main myMain;

    public OdometrySensor(Main main){
        myMain = main;
        sparkfunOTOS = main.hardwareMap.get(SparkFunOTOS.class, "Oddy");
        configureOTOS();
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
        myMain.telemetry.addData("Samples left to calibrate", sparkfunOTOS.getImuCalibrationProgress());
    }
}