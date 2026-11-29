package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.CRServo;
import com.qualcomm.robotcore.hardware.DcMotor;

public class OuttakeMotor {
    private final DcMotor flywheel;

    public OuttakeMotor(DcMotor flywheel){
        this.flywheel = flywheel;
    }

    public void update(Gamepad gamepad) {
        // Intake when the left trigger is held.
        if (gamepad.triangle) {
            flywheel.setPower(0.8);
        }
        else{
            flywheel.setPower(0);
        }
    }
}
