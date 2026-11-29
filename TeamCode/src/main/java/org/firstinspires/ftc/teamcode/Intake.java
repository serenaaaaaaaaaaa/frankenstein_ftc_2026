package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

public class Intake {
    private final DcMotor centreIntake;
    private CRServo leftIntake;
    private CRServo rightIntake;

    public Intake(DcMotor centreIntake, CRServo leftIntake, CRServo rightIntake){
        this.centreIntake = centreIntake;
        this.leftIntake = leftIntake;
        this.rightIntake = rightIntake;
    }

    public void update(Gamepad gamepad1) {
        // Intake when the left trigger is held.
        if (gamepad1.left_trigger > 0.1) {
            centreIntake.setPower(-0.9);
            leftIntake.setPower(0.9);
            rightIntake.setPower(-0.9);
        }
        // Reverse the intake when the right trigger is held.
        else if (gamepad1.right_trigger > 0.1) {
            centreIntake.setPower(0.9);
            leftIntake.setPower(-0.9);
            rightIntake.setPower(0.9);
        }
        // Stop: When released, continuous rotation servos return to stop (0.5)
        else {
            centreIntake.setPower(0.0);
            leftIntake.setPower(0.0);
            rightIntake.setPower(0.0);
        }
    }
}
