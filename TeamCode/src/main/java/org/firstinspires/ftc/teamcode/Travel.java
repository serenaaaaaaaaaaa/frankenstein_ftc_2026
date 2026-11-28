package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

public class Travel {
    private final DcMotor travelmotor;

    public Travel(DcMotor travelmotor) {
        this.travelmotor = travelmotor;
    }

    public void update(Gamepad gamepad) {
        if (gamepad.circle) {
            travelmotor.setPower(-0.7);
        }
        else if (gamepad.cross) {
            travelmotor.setPower(0.7);
        }
        else {
            travelmotor.setPower(0.0);
        }
    }
}
