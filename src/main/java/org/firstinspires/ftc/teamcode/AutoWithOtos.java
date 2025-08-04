package org.firstinspires.ftc.teamcode;

import com.qualcomm.hardware.sparkfun.SparkFunOTOS;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

@Autonomous(name="Comp_Auto_Otos", group="Comp")
public class AutoWithOtos extends LinearOpMode {

    private static double CLOSE_CLAW = 0.30;
    private static double OPEN_CLAW = 0.00;

    private DcMotor leftFrontMotor = null;
    private DcMotor leftRearMotor = null;
    private DcMotor rightFrontMotor = null;
    private DcMotor rightRearMotor = null;
    ElapsedTime timer = new ElapsedTime();
    private DcMotor sliderExtenderMotor = null;
    private DcMotor sliderInclinerMotor = null;
    private Servo twister = null;
    private Servo pincher = null;
    double correctXPlacement;
    double correctYPlacement;
    double correctHeading;
    OdometrySensorAuto myOdometrySensorAuto;
    // private SparkFunOTOS sparkfunOTOS;

    static final double     COUNTS_PER_MOTOR_REV    = 537.7 ;    // eg: TETRIX Motor Encoder
    static final double     DRIVE_GEAR_REDUCTION    = 1.0 ;     // No External Gearing.
    static final double     WHEEL_DIAMETER_INCHES   = 5.51181102 ;     // For figuring circumference
    static final double     COUNTS_PER_INCH         = (COUNTS_PER_MOTOR_REV * DRIVE_GEAR_REDUCTION) /
                                                        (WHEEL_DIAMETER_INCHES * 3.1415);

    @Override
    public void runOpMode() {
        leftFrontMotor = hardwareMap.get(DcMotor.class, "Left_Front_Motor");
        leftRearMotor = hardwareMap.get(DcMotor.class, "Left_Rear_Motor");
        rightFrontMotor = hardwareMap.get(DcMotor.class, "Right_Front_Motor");
        rightRearMotor = hardwareMap.get(DcMotor.class, "Right_Rear_Motor");
        sliderExtenderMotor = hardwareMap.get(DcMotor.class, "Slider_Extender_Motor");
        sliderInclinerMotor = hardwareMap.get(DcMotor.class, "Slider_Incliner_Motor");
        twister = hardwareMap.get(Servo.class, "Twister");
        pincher = hardwareMap.get(Servo.class, "Pincher");
        myOdometrySensorAuto = new OdometrySensorAuto(this);

//        sparkfunOTOS = hardwareMap.get(SparkFunOTOS.class, "Oddy");
//        configureOTOS();

        leftRearMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        leftFrontMotor.setDirection(DcMotorSimple.Direction.REVERSE);
        sliderInclinerMotor.setDirection(DcMotorSimple.Direction.REVERSE);

        leftFrontMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        leftRearMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightFrontMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        rightRearMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);

        leftFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        leftRearMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightFrontMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);
        rightRearMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        sliderExtenderMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        sliderExtenderMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        sliderInclinerMotor.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        sliderInclinerMotor.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

        leftFrontMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        leftRearMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightFrontMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        rightRearMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);


        telemetry.addData("Starting at", "%7d :%7d",
                leftRearMotor.getCurrentPosition(),
                rightRearMotor.getCurrentPosition(),
                leftFrontMotor.getCurrentPosition(),
                rightFrontMotor.getCurrentPosition());
        telemetry.update();
        myOdometrySensorAuto.init_loop();

        waitForStart();
           myOdometrySensorAuto.loop();

            //twister is centered and pincher is closed
            extenderMove(.3, 150, 10, .5, CLOSE_CLAW);
            //extenderMove(.3, 150, 10, 0, 1);
            // The lead screw rotates the slide to face the high bucket
            inclinerMove(.3, 3000, 10);
            // We extend the linear slide so that we can move over the high bucket
            extenderMove(.5, 2000, 5, .5, CLOSE_CLAW);
            //extenderMove(.5, 2000, 5, .5, 1);
            // Move over the high bucket
            encoderDrive(.075, -8, -8, -8, -8, 10);
            //encoderDrive(.075, -6, -6, -6, -6, 10);
            // Releases the sample into the high bucket
            extenderMove(.3, 2000, 3, .5, OPEN_CLAW);
            // Back up to get another sample
            encoderDrive(.3,4,4,4,4,10);
            // Bring the linear slide in
            extenderMove(.3,200,5,.5,OPEN_CLAW);
            // get the slide ready to pick up the next sample
            inclinerMove(.3,100,10);
            // strafe to pick up the next sample
            encoderDrive(.2,10,-10,-10,10,10);
            // turn to pick up the next sample
            encoderDrive(.2,20,20,-20,-20,5);

        // strafe left to move over the next sample
        //encoderDrive(.2,-13.5,13.5,13.5,-13.5,10);
            encoderDrive(.2,-16,16,16,-16,10);

            // move forward to move over the sample
            encoderDrive(.2,-7,-7,-7,-7,10);

            checkPlacement(-32,-11,-90);//This is the location of the first yellow block

//            encoderDrive(.3, correctXPlacement - correctYPlacement,
//                                    correctXPlacement + correctYPlacement,
//                                    -correctXPlacement - correctYPlacement,
//                                    -correctXPlacement + correctYPlacement, 3);
            //encoderDrive(.2,-8,-8,-8,-8,10);

            // lower the claw
            // inclinerMove(.3,60,5);
            inclinerMove(.3,10,5);

            // close the claw
            // extenderMove(.3,200,10,.5, CLOSE_CLAW);
            extenderMove(.3,10,10,.5, OPEN_CLAW);

            myOdometrySensorAuto.loop();


            // Reset slider and incliner for TeleOp

        //
        // pick up slider
            //inclinerMove(.3, 3000, 10);

        try {
            Thread.sleep((7000));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // turn to pick up the next sample
        //encoderDrive(.2,20,20,-20,-20,5);




    }

//    private void configureOTOS() {
//        sparkfunOTOS.setLinearUnit(DistanceUnit.INCH);
//        sparkfunOTOS.setAngularUnit(AngleUnit.DEGREES);
//        sparkfunOTOS.setOffset(new SparkFunOTOS.Pose2D(0, 0, 0));
//        sparkfunOTOS.setLinearScalar(1.0);
//        sparkfunOTOS.setAngularScalar(1.0);
//        sparkfunOTOS.resetTracking();
//        sparkfunOTOS.setPosition(new SparkFunOTOS.Pose2D(0,0,0));
//        // sparkfunOTOS.calibrateImu(255, false);
//        sparkfunOTOS.calibrateImu(255, true);
//    }


    public void encoderDrive(double speed,
                             double leftFrontInches, double leftBackInches, double rightFrontInches, double rightBackInches,
                             double timeoutS) {
        int newLeftFrontTarget;
        int newLeftBackTarget;
        int newRightFrontTarget;
        int newRightBackTarget;

        // Ensure that the OpMode is still active
        if (opModeIsActive()) {

            // Determine new target position, and pass to motor controller
            newLeftFrontTarget = leftFrontMotor.getCurrentPosition() + (int) (leftFrontInches * COUNTS_PER_INCH);
            newLeftBackTarget = leftRearMotor.getCurrentPosition() + (int) (leftBackInches * COUNTS_PER_INCH);
            newRightFrontTarget = rightFrontMotor.getCurrentPosition() + (int) (rightFrontInches * COUNTS_PER_INCH);
            newRightBackTarget = rightRearMotor.getCurrentPosition() + (int) (rightBackInches * COUNTS_PER_INCH);
            leftFrontMotor.setTargetPosition(newLeftFrontTarget);
            leftRearMotor.setTargetPosition(newLeftBackTarget);
            rightFrontMotor.setTargetPosition(newRightFrontTarget);
            rightRearMotor.setTargetPosition(newRightBackTarget);

            // Turn On RUN_TO_POSITION
            leftFrontMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            leftRearMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            rightFrontMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            rightRearMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);

            // reset the timeout time and start motion.
            timer.reset();
            leftFrontMotor.setPower(Math.abs(speed));
            leftRearMotor.setPower(Math.abs(speed));
            rightFrontMotor.setPower(Math.abs(speed));
            rightRearMotor.setPower(Math.abs(speed));

            // keep looping while we are still active, and there is time left, and both motors are running.
            // Note: We use (isBusy() && isBusy()) in the loop test, which means that when EITHER motor hits
            // its target position, the motion will stop.  This is "safer" in the event that the robot will
            // always end the motion as soon as possible.
            // However, if you require that BOTH motors have finished their moves before the robot continues
            // onto the next step, use (isBusy() || isBusy()) in the loop test.
            while (opModeIsActive() &&
                    (timer.seconds() < timeoutS) &&
                    (leftFrontMotor.isBusy() && leftRearMotor.isBusy() && rightFrontMotor.isBusy() && rightRearMotor.isBusy())) {

                // Display it for the driver.
                telemetry.addData("Running to", " %7d :%7d", newLeftFrontTarget, newLeftBackTarget, newRightFrontTarget, newRightBackTarget);
                telemetry.addData("Currently at", " at %7d :%7d",
                        leftFrontMotor.getCurrentPosition(), leftRearMotor.getCurrentPosition(), rightFrontMotor.getCurrentPosition(), rightRearMotor.getCurrentPosition());
//                SparkFunOTOS.Pose2D pos = sparkfunOTOS.getPosition();
//                telemetry.addData("Otos:    X (inch)", pos.x);
//                telemetry.addData("         Y (inch)", pos.y);
//                telemetry.addData("         Heading (degrees)", pos.h);
                telemetry.update();
            }
        }
    }

    public void inclinerMove(double speed, int position, double timeoutS) {
        if (opModeIsActive()) {
        sliderInclinerMotor.setTargetPosition(position);
        sliderInclinerMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
        sliderInclinerMotor.setPower(Math.abs(speed));

            while (opModeIsActive() &&
                (timer.seconds() < timeoutS) &&
                (sliderInclinerMotor.isBusy())) {

                // Display it for the driver.
                telemetry.addData("inclinerMove:    Running to: ", position);
                telemetry.addData("                 Currently at: ", sliderInclinerMotor.getCurrentPosition());
//                SparkFunOTOS.Pose2D pos = sparkfunOTOS.getPosition();
//                telemetry.addData("Otos:    X (inch)", pos.x);
//                telemetry.addData("         Y (inch)", pos.y);
//                telemetry.addData("         Heading (degrees)", pos.h);
                telemetry.update();
            }
        }
    }

    public void extenderMove(double speed, int position, double timeoutS, double twisterPosition, double pincherPosition){
        if (opModeIsActive()){
            sliderExtenderMotor.setTargetPosition(position);
            sliderExtenderMotor.setMode(DcMotor.RunMode.RUN_TO_POSITION);
            sliderExtenderMotor.setPower(Math.abs(speed));
            twister.setPosition(twisterPosition);
            pincher.setPosition(pincherPosition);
            while (opModeIsActive() && (timer.seconds() < timeoutS) && (sliderExtenderMotor.isBusy())) {

                // Display it for the driver.
                telemetry.addData("extenderMove:    Running to: ", position);
                telemetry.addData("                 Currently at: ", sliderExtenderMotor.getCurrentPosition());
//                SparkFunOTOS.Pose2D pos = sparkfunOTOS.getPosition();
//                telemetry.addData("Otos:    X (inch)", pos.x);
//                telemetry.addData("         Y (inch)", pos.y);
//                telemetry.addData("         Heading (degrees)", pos.h);
                telemetry.update();
            }
        }
    }

    public void checkPlacement(double targetXInches, double targetYInches, double targetHeading){

            correctXPlacement = targetXInches - myOdometrySensorAuto.getCurrentPositionX();
            correctYPlacement = targetYInches - myOdometrySensorAuto.getCurrentPositionY();
            correctHeading = targetHeading - myOdometrySensorAuto.getCurrentHeading();

//            encoderDrive(.3, -correctXPlacement, -correctXPlacement, -correctXPlacement, -correctXPlacement,5);
//            encoderDrive(.3, -correctYPlacement, correctYPlacement, correctYPlacement, -correctYPlacement,5);
//            encoderDrive(.3, -correctHeading, -correctHeading, correctHeading, correctHeading,5);
            telemetry.addData("correctHeading", correctHeading);
            telemetry.addData("correctYPlacement", correctYPlacement);
            telemetry.addData("correctXPlacement", correctYPlacement);
    }
}