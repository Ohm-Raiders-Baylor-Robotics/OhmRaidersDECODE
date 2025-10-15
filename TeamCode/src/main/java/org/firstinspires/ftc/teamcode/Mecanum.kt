package org.firstinspires.ftc.teamcode

import com.qualcomm.robotcore.hardware.DcMotor
import com.qualcomm.robotcore.hardware.DcMotorEx
import com.qualcomm.robotcore.hardware.DcMotorSimple
import com.qualcomm.robotcore.hardware.Gamepad
import com.qualcomm.robotcore.hardware.HardwareMap
import org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion
import org.firstinspires.ftc.robotcore.external.Telemetry
import kotlin.math.pow

class Mecanum(hardwareMap: HardwareMap) {
    //sudo modprobe g_ether
    //sudo dhcpcd enp0s20f0u2
    //http://172.29.0.1:5801/
    private val flMotor: DcMotorEx
    private val frMotor: DcMotorEx
    private val blMotor: DcMotorEx
    private val brMotor: DcMotorEx
    private var s: Double = 1.0
    private var y: Float = 0.0F
    private var x: Float = 0.0F
    private var turn: Float = 0.0F

    init {
        flMotor = hardwareMap.get(DcMotorEx::class.java, Global.FRONT_LEFT_MOTOR_NAME)
        blMotor = hardwareMap.get(DcMotorEx::class.java, Global.BACK_LEFT_MOTOR_NAME)
        frMotor = hardwareMap.get(DcMotorEx::class.java, Global.FRONT_RIGHT_MOTOR_NAME)
        brMotor = hardwareMap.get(DcMotorEx::class.java, Global.BACK_RIGHT_MOTOR_NAME)

        blMotor.direction = DcMotorSimple.Direction.REVERSE
        flMotor.direction = DcMotorSimple.Direction.REVERSE

        brMotor.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.BRAKE
        frMotor.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.BRAKE
        blMotor.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.BRAKE
        flMotor.zeroPowerBehavior = DcMotor.ZeroPowerBehavior.BRAKE
    }

    fun telemetry(telemetry: Telemetry) {
        telemetry.addData("Front Left Power", flMotor.power)
        telemetry.addData("Front Right Power", frMotor.power)
        telemetry.addData("Back Left Power", blMotor.power)
        telemetry.addData("Back Right Power", brMotor.power)
    }

    fun softwareDefinedLoop(forward: Float, leftRight: Float, turn: Float, fast: Boolean) {
        y = forward
        x = (leftRight * 1.1).toFloat()
        this.turn = turn
        s = if (fast)
            1.0
        else
            0.4
        power()
    }

    fun mecanumLoop(gamepad1: Gamepad){
        y = gamepad1.left_stick_y
        x = -gamepad1.left_stick_x
        turn = gamepad1.right_stick_x

        if (gamepad1.right_bumper)
            s = 0.4
        else if (gamepad1.left_bumper)
            s = 1.0
        power()
    }

    fun power() {
        flMotor.power = (y + x + turn) * s
        blMotor.power = (y - x + turn) * s
        frMotor.power = (y - x - turn) * s
        brMotor.power = (y + x - turn) * s
    }
}