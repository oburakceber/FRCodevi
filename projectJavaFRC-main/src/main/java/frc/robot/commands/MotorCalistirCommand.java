package frc.robot.commands;

import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.subsystems.MotorSubsystem;

public class MotorCalistirCommand extends Command {
    private final MotorSubsystem motorSubsystem;

    public MotorCalistirCommand(MotorSubsystem subsystem) {
        this.motorSubsystem = subsystem;
        addRequirements(motorSubsystem);
    }

    @Override
    public void execute() {
        // ARIF motorunu 0.8 (%80) hızla çalıştırır
        motorSubsystem.motoruCalistir(0.8);
    }

    @Override
    public void end(boolean interrupted) {
        // Komut bitince ARIF motorunu durdurur
        motorSubsystem.motoruCalistir(0.0);
    }
}
