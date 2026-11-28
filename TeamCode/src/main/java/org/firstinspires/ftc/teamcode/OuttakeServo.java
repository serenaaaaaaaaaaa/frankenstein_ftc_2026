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

        if (gamepad.square) {
            outservo.setPower(0.5);
        }
        else {
            outservo.setPower(0.0);
        }
    }
}

