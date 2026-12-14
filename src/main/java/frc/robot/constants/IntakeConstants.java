// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.constants;

import frc.demacia.utils.motors.BaseMotorConfig.Canbus;

import frc.demacia.utils.sensors.LimitSwitchConfig;
import frc.demacia.utils.motors.TalonFXConfig;

public final class IntakeConstants {

        // Adjust as needed
        public static final Canbus CANBUS = Canbus.Rio;

        // Rollers motor config
        public static final int ROLLERS_MOTOR_ID = 1;
        public static final String ROLLERS_MOTOR_NAME = "Rollers Motor";
        public static final boolean ROLLERS_BRAKE = true;
        public static final boolean ROLLERS_INVERT = false;
        public static final double ROLLERS_GEAR_RATIO = 1;
        public static final double ROLLERS_MAX_CURRENT = 40;

        public static final TalonFXConfig ROLLERS_MOTOR_CONFIG = new TalonFXConfig(ROLLERS_MOTOR_ID, CANBUS,
                        ROLLERS_MOTOR_NAME)
                        .withBrake(ROLLERS_BRAKE)
                        .withInvert(ROLLERS_INVERT)
                        .withCurrent(ROLLERS_MAX_CURRENT)
                        .withRadiansMotor(ROLLERS_GEAR_RATIO);

        // Limit Switch
        public static final int LIMIT_SWITCH_ID = 1;
        public static final String LIMIT_SWITCH_NAME = "Deploy Limit Switch";

        public static final LimitSwitchConfig LIMIT_SWITCH_CONFIG = new LimitSwitchConfig(LIMIT_SWITCH_ID,
                        LIMIT_SWITCH_NAME);

        // Other

        public static final double ROLLERS_POWER = 0.5;


        // States (only for rollers)
        public enum IntakeState {

                INTAKING(ROLLERS_POWER), // Deployed & rollers + aligner are on
                EJECTING(-ROLLERS_POWER), // Deployed and rollers + aligner are on
                                                                             // but reversed (spitting the coral out)
                CLOSED(0), // Inside the robot, rollers + aligner are off
                DEPLOYED_IDLE(0), // Deployed, rollers + aligner are off
                IDLE(0), // Default state, nothing is on
                TESTING(0); // Testing (can change values in elastic dashboard

                public final double rollersDuty;

                IntakeState(double rollersDuty) {
                        this.rollersDuty = rollersDuty;
                }
        }
}
