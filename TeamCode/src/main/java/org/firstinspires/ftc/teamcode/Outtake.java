package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;

public class Outtake {
    private final DcMotor flywheel;
    private final CRServo outservo;

    public Outtake(DcMotor flywheel, CRServo outservo) {
        this.flywheel = flywheel;
        this.outservo = outservo;
    }
    public void update(Gamepad gamepad) {
        if (gamepad.dpad_left) {
            flywheel.setPower(0.5);
        }
        else if (gamepad.dpad_right) {
            flywheel.setPower(-0.5);
        }
        else {
            flywheel.setPower(0.0);
        }

        if (gamepad.dpad_up) {
            outservo.setPower(0.5);
        }
        else if (gamepad.dpad_down) {
            outservo.setPower(-0.5);
        }
        else {
            outservo.setPower(0.0);
        }
    }
}

