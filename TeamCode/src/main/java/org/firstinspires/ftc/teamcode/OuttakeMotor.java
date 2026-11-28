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
            flywheel.setPower(1.0);
        }
        // Stop: When released, continuous rotation servos return to stop (0.5)
        else {
            flywheel.setPower(0.0);
        }
    }
}
