package frc.robot.subsystems;

import edu.wpi.first.wpilibj.motorcontrol.PWMSparkMax;
import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class MotorSubsystem extends SubsystemBase {
    // 1. Motor tanımlaması (Adı: ARIF, Port: 0)
    private final PWMSparkMax ARIF = new PWMSparkMax(1);

    public MotorSubsystem() {}

    // 2. Motoru çalıştıran fonksiyon
    public void motoruCalistir(double hiz) {
        ARIF.set(0.8);
    }
}
