package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.ElapsedTime;

@Autonomous(name="Comp_Auto", group="Comp")
public class Auto2 extends LinearOpMode {

    private static double CLOSE_CLAW = 0.50;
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


        waitForStart();

            //twister is centered and pincher is closed
            extenderMove(.3, 150, 10, .5, CLOSE_CLAW);

            // Move the incliner Motor to a location so it can reach the high basket
            inclinerMove(1, 3000, 10);

            // We extend the linear slide so that we can move over the high bucket
            extenderMove(.5, 2000, 5, .5, CLOSE_CLAW);

            // Move over the high bucket
            encoderDrive(.075, -8, -8, -8, -8, 10);

            // Releases the sample into the high bucket
            extenderMove(.3, 2000, 3, .5, OPEN_CLAW);

            // Back up to get another sample
            encoderDrive(.3,2,2,2,2,10);

            // Bring the linear slide in
            extenderMove(.3,200,5,.5, OPEN_CLAW);

            // get the slide ready to pick up the next sample
            inclinerMove(1,85,10);

            // Move forward to line up for the next sample
            encoderDrive(.3,-3,-3,-3,-3,5);

            // strafe to pick up the next sample
            encoderDrive(.2,10,-10,-10,10,10);

            // turn to pick up the next sample
            encoderDrive(.2,20,23,-20,-23,5);

            // strafe left to move over the next sample
            encoderDrive(.2,-10,10,10,-10,10);

            // move forward to move over the sample
            encoderDrive(.2,-10,-10,-10,-10,10);

        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

            // close the claw on the sample
            extenderMove(.5,200,5,.5, CLOSE_CLAW);

        try {
            Thread.sleep(150);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // Turn and move back to the high bucket
            inclinerMove(1,3300,10);
            encoderDrive(.3,5,5,5,5,10);
            encoderDrive(.3,-24,-24,36.5,36.5,10);
            encoderDrive(.3,5,-5,-5,5,5);

            // get ready and drop in the high basket
            extenderMove(.5,1200,2,.5, CLOSE_CLAW);
            extenderMove(.5,1200,2,.5,OPEN_CLAW);
            extenderMove(.5,10,10,.5, OPEN_CLAW);
            inclinerMove(1,115,10);

            // turn to pick up the next sample
            //encoderDrive(.3,51,36.5,-36,-24,5);

            // drift to get over the next sample
            //encoderDrive(.3,-7,7,7,-7,5);

            // extend linear slide
            //extenderMove(.5,290,5,.5, OPEN_CLAW);

            // close the claw
            //extenderMove(.5,270,5,.5, CLOSE_CLAW);

//        try {
//            Thread.sleep(150);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//
//            // move the incliner up and linear slide back in
//            inclinerMove(1,3300,10);
//            extenderMove(.5,1200,5,.5, CLOSE_CLAW);
//
//
//            // turn to get over the high bucket
//            encoderDrive(.3,-45,-36.5,28,23,10);
//            extenderMove(.5,1200,2,.5,OPEN_CLAW);
//            encoderDrive(.3,49,36.5,-35,-24,5);

            // set back to 0,0
            extenderMove(.3,10,10,.5, OPEN_CLAW);
            inclinerMove(.8,10,10);

    }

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

}