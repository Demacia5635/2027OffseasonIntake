// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.util.sendable.SendableBuilder;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeSubsystem;

public class IntakeCommand extends Command {

  private final IntakeSubsystem intake;

  private double testDeployAngle = 0;
  private double testRollersDuty = 0;
  private double testAlignerDuty = 0;

  public IntakeCommand(IntakeSubsystem intake) {
    this.intake = intake;
    addRequirements(intake);
    intake.setIntakeCommand(this);
  }

  public void resetTestValues() {
    testAlignerDuty = 0;
    testRollersDuty = 0;
    testDeployAngle = 0
;  }

  @Override
  public void initSendable(SendableBuilder builder) {
      super.initSendable(builder);
    builder.addDoubleProperty("Target Deploy Angle (Degrees)",() -> Math.toDegrees(testDeployAngle), (angle) -> testDeployAngle = Math.toRadians(angle));
    builder.addDoubleProperty("Target Rollers Duty",() -> testRollersDuty, (duty) -> testRollersDuty = duty);
    builder.addDoubleProperty("Target Aligner Duty",() -> testAlignerDuty, (duty) -> testAlignerDuty = duty);
  }
  @Override
  public void initialize() {
  }

  @Override
  public void execute() {
    switch (intake.getState()) {
      case INTAKING, EJECTING, DEPLOYED_IDLE, CLOSED:
      if (!intake.getIsCalibrated()) {
        intake.stopAll();
        break;
      }
      intake.setDeployAngle(intake.getState().deployAngle);

      if (!intake.isIntakeReady(intake.getState().deployAngle)) {
        intake.setRollersDuty(0);
        intake.setAlignerDuty(0);
      }
      intake.setRollersDuty(intake.getState().rollersDuty);
      intake.setAlignerDuty(intake.getState().alignerDuty);
      break;

      case TESTING:
        intake.setDeployAngle(testDeployAngle);
        intake.setRollersDuty(testRollersDuty);
        intake.setAlignerDuty(testAlignerDuty);
        break;

      case IDLE:
        intake.stopAll();
        break;
    }
  }

  @Override
  public void end(boolean interrupted) {
    intake.stopAll();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
