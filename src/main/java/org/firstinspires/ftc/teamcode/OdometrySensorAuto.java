package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class OdometrySensorAuto {
   SparkFunOTOS sparkfunOTOS;
   private AutoWithOtos myAuto;
   private double currentPositionY;
   private double currentPositionX;
   private double currentHeading;

   public OdometrySensorAuto(AutoWithOtos autoWithOtos){
       myAuto = autoWithOtos;
       sparkfunOTOS = autoWithOtos.hardwareMap.get(SparkFunOTOS.class, "Oddy");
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
   }

   public void init_loop(){
        myAuto.telemetry.addData("Samples left to calibrate", sparkfunOTOS.getImuCalibrationProgress());
   }

   public void loop() {
       SparkFunOTOS.Pose2D pos = sparkfunOTOS.getPosition();
       myAuto.telemetry.addData("X (inch)", pos.x);
       myAuto.telemetry.addData("Y (inch)", pos.y);
       myAuto.telemetry.addData("Heading (degrees)", pos.h);
       myAuto.telemetry.update();

       currentPositionX = pos.x;
       currentPositionY = pos.y;
       currentHeading = pos.h;
   }

   public double getCurrentPositionY()
   {
       return currentPositionY;
   }
    public double getCurrentPositionX(){
       return currentPositionX;
    }
    public double getCurrentHeading(){
       return currentHeading;
    }
}