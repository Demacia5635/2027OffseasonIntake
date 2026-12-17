// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.util.sendable.SendableBuilder;
import edu.wpi.first.wpilibj.smartdashboard.SendableChooser;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.demacia.utils.motors.TalonFXMotor;
import frc.robot.constants.IntakeConstants.IntakeState;
import frc.robot.commands.IntakeCommand;

import static frc.robot.constants.IntakeConstants.*;

public class IntakeSubsystem extends SubsystemBase {

  private final TalonFXMotor rollersMotor;

  // private final LimitSwitch deployLimitSwitch;

  private IntakeState state;
  private IntakeCommand intakeCommand;

  public IntakeSubsystem() {
    rollersMotor = new TalonFXMotor(ROLLERS_MOTOR_CONFIG);
    // deployLimitSwitch = new LimitSwitch(LIMIT_SWITCH_CONFIG);

    SmartDashboard.putData("Intake Subsystem", this);
    state = IntakeState.IDLE;
    addStateChooser();
  }

  public void addStateChooser() {
    SendableChooser<IntakeState> stateChooser = new SendableChooser<>();
    stateChooser.setDefaultOption(IntakeState.IDLE.name(), IntakeState.IDLE); // default
    for (IntakeState state : IntakeState.values()) {
      stateChooser.addOption(state.name(), state);
    }
    stateChooser.onChange(this::setState);
    SmartDashboard.putData("State Chooser", stateChooser);
  }

  public void setRollersDuty(double duty) {
    rollersMotor.setDuty(duty);
  }

  public void stopRollers() {
    rollersMotor.stop();
  }

  public void setIntakeCommand(IntakeCommand command) {
    this.intakeCommand = command;
  }

  public void setState(IntakeState newState) {
    if (this.state == IntakeState.TESTING && newState != IntakeState.TESTING) { // if you change a state after you're in
                                                                                // testing, it resets the test values
                                                                                // back to 0
      intakeCommand.resetTestValues();
    }
    state = newState;
  }

  // public boolean isDeployClosed() {
  //   return !deployLimitSwitch.get();
  // }

  public IntakeState getState() {
    return state;
  }

  @Override
  public void initSendable(SendableBuilder builder) {
    super.initSendable(builder);
    builder.setSmartDashboardType("IntakeSubsystem");
    // builder.addBooleanProperty("Deploy Closed", this::isDeployClosed, null);
    builder.addStringProperty("State", () -> state != null ? state.name() : "NONE", null);
  }

  @Override
  public void periodic() {
  }
}
