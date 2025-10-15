package org.firstinspires.ftc.teamcode.pedroPathing;

import com.pedropathing.ftc.localization.constants.PinpointConstants;
import com.pedropathing.ftc.localization.localizers.PinpointLocalizer;
import com.pedropathing.geometry.Pose;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class PinpointPassthroughLocalizer extends PinpointLocalizer {
    public PinpointPassthroughLocalizer(HardwareMap map, PinpointConstants constants) {
        super(map, constants);
    }

    @Override
    public Pose getPose() {
        return super.getPose();
    }
}
