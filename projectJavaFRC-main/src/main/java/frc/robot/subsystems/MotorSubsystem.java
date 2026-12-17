package frc.robot.subsystems;

import edu.wpi.first.wpilibj.motorcontrol.SparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class MotorSubsystem extends SubsystemBase {
    
    private final SparkMax OMER = new SparkMax(1);

    public MotorSubsystem() {}

    
    public void motoruCalistir(hiz) {
        OMER.set(0.8);
    }
}
