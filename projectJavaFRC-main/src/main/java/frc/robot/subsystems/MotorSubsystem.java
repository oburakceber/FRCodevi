package frc.robot.subsystems;

import edu.wpi.first.wpilibj.motorcontrol.SparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class MotorSubsystem extends SubsystemBase {
    // 1. Motor tanımlaması (Adı: OMER, Port: 0)
    private final SparkMax OMER = new SparkMax(1);

    public MotorSubsystem() {}

    // 2. Motoru çalıştıran fonksiyon
    public void motoruCalistir(hiz) {
        OMER.set(0.8);
    }
}
