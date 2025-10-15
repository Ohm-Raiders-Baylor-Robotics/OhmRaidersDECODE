package org.firstinspires.ftc.teamcode

import com.acmerobotics.dashboard.telemetry.MultipleTelemetry
import com.pedropathing.follower.Follower
import com.pedropathing.geometry.Pose
import com.pedropathing.geometry.BezierCurve
import com.pedropathing.geometry.BezierLine
import com.pedropathing.paths.Path
import com.pedropathing.paths.PathChain
//import com.pedropathing..Point
//import com.pedropathing.util.Drawing

class Driver(val follower: Follower, startPose: Pose) {
    init {
        follower.setStartingPose(startPose)
        //follower.poseUpdater.
        //follower.
    }
    fun runToAction(pathChain: PathChain): Action {
        return object : Action {
            override fun init() {
                follower.followPath(pathChain, true)
            }
            override fun update(): Boolean {
                follower.update()
                //Drawing.drawDebug(follower)
                return !isRunning()//if it's still running we're not done!
            }
        }
    }
    fun runToAction(path: Path): Action {
        return object : Action {
            override fun init() {
                follower.followPath(path, true)
            }
            override fun update(): Boolean {
                follower.update()
                //Drawing.drawDebug(follower)
                return !isRunning()//if it's still running we're not done!
            }
        }
    }
    fun genPath(pose: Pose, vararg bezier: Pose? = arrayOf()): Path {
        val nul = if (bezier.isEmpty()) {
            Path(BezierLine(Pose(follower.pose.x, follower.pose.y), Pose(pose.x, pose.y)))
        } else {
            Path(BezierCurve(Pose(follower.pose.x, follower.pose.y), *bezier.map { Pose(it!!.x, it.y) }.toTypedArray(), Pose(pose.x, pose.y)))
        }
        nul.setConstantHeadingInterpolation(pose.heading)
        return nul
    }
    fun runToAction(pose: Pose, vararg bezier: Pose? = arrayOf()): Action {
        return object : Action {
            override fun init() {
                val nul = if (bezier == null) {
                    Path(BezierLine(Pose(follower.pose.x, follower.pose.y), Pose(pose.x, pose.y)))
                } else {
                    Path(BezierCurve(Pose(follower.pose.x, follower.pose.y), *bezier.map { Pose(it!!.x, it.y) }.toTypedArray(), Pose(pose.x, pose.y)))
                }
                nul.setConstantHeadingInterpolation(pose.heading)
                follower.followPath(nul, true)
            }
            override fun update(): Boolean {
                follower.update()
                //Drawing.drawDebug(follower)
                return !isRunning()//if it's still running we're not done!
            }
        }
    }

    fun runTo(pose: Pose, async: Boolean = true) {
        if (!async) {
            followToEnd()
        }
    }
    fun runTo(pose: Pose, bezier: Pose, async: Boolean = true) {
        follower.breakFollowing()
        val nul = Path(BezierCurve(Pose(follower.pose.x, follower.pose.y), bezier, bezier, Pose(pose.x, pose.y)))
        nul.setConstantHeadingInterpolation(pose.heading)
        follower.followPath(nul, false)
        if (!async) {
            followToEnd()
        }
    }
    fun followToEnd(tm: MultipleTelemetry? = null) {
        while (isRunning()) {
            //is this bad?
            update()
            if (tm != null) {
                telemetryDebug(tm)
            }
        }
    }
    fun isRunning(): Boolean {
        return follower.isBusy
    }
    fun update() {
        follower.update()
    }

    fun telemetryDebug(telemetryA: MultipleTelemetry) {
        //follower.telemetryDebug(telemetryA)
    }

    fun holdPoint(ready0Pos: Pose) {
        follower.holdPoint(ready0Pos)
    }
    fun holdAction(): Action {
        return object : Action {
            override fun init() {}

            override fun update(): Boolean {
                follower.update()
                return false
            }

        }
    }
}