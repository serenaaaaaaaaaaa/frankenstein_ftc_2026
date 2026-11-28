package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Gamepad;

public class OuttakeServo {
    private final CRServo outservo;

    public OuttakeServo(CRServo outservo) {
        this.outservo = outservo;
    }
    public void update(Gamepad gamepad) {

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

