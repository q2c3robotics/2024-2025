package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.Disabled;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;

import org.firstinspires.ftc.robotcore.external.hardware.camera.WebcamName;
 import org.firstinspires.ftc.vision.VisionPortal;
 import org.firstinspires.ftc.vision.apriltag.AprilTagDetection;
 import org.firstinspires.ftc.vision.apriltag.AprilTagProcessor;
import java.util.List;
@TeleOp()
@Disabled
    public class AprilTags extends OpMode {
        private AprilTagProcessor aprilTagProcessor;
        private VisionPortal visionPortal;
        @Override
        public void init() {
            WebcamName webcam1 = hardwareMap.get(WebcamName.class, "Webcam 1");
            aprilTagProcessor = AprilTagProcessor.easyCreateWithDefaults();
            visionPortal = VisionPortal.easyCreateWithDefaults(webcam1, aprilTagProcessor);
        }
        @Override
        public void init_loop() {
            List<AprilTagDetection> currentDetections = aprilTagProcessor.getDetections();
            StringBuilder idsFound = new StringBuilder();
            for (AprilTagDetection detection : currentDetections) {
                idsFound.append(detection.id);
                idsFound.append(' ');
            }
            telemetry.addData("April Tags", idsFound);
        }
        @Override
        public void start() {
            visionPortal.stopStreaming();
        }
        @Override
        public void loop() {
        }
 }

