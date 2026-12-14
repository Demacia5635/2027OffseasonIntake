// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.commands;

import edu.wpi.first.util.sendable.SendableBuilder;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.IntakeSubsystem;

public class IntakeCommand extends Command {

  private final IntakeSubsystem intake;

  private double testRollersDuty = 0;

  public IntakeCommand(IntakeSubsystem intake) {
    this.intake = intake;
    addRequirements(intake);
    intake.setIntakeCommand(this);
  }

  public void resetTestValues() {
    testRollersDuty = 0;
;  }

  @Override
  public void initSendable(SendableBuilder builder) {
      super.initSendable(builder);
    builder.addDoubleProperty("Target Rollers Duty",() -> testRollersDuty, (duty) -> testRollersDuty = duty);
  }
  @Override
  public void initialize() {
  }

  @Override
  public void execute() {
    switch (intake.getState()) {
      case INTAKING, EJECTING, DEPLOYED_IDLE, CLOSED:
      intake.setRollersDuty(intake.getState().rollersDuty);
      break;

      case TESTING:
        intake.setRollersDuty(testRollersDuty);
        break;

      case IDLE:
        intake.stopRollers();
        break;
    }
  }

  @Override
  public void end(boolean interrupted) {
    intake.stopRollers();
  }

  @Override
  public boolean isFinished() {
    return false;
  }
}
