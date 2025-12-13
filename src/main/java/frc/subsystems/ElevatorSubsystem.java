package frc.subsystems;

import frc.subsystems.GenericSubsystem

import com.ctre.phoenix6.controls.VoltageOut;
import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotMap;

public class ElevatorSubsystem extends SubsystemBase{
    private TalonFX ElevatorMotor = new TalonFX(RobotMap.ElevatorCanID);
     public ElevatorSubsystem() {
        ElevatorMotor = new TalonFX(RobotMap.ElevatorPort);
        
    }

    public void setSpeed(double ElevatorSpeed){
        ElevatorMotor1.setControl(new VoltageOut(ElevatorSpeed));
        ElevatorMotor2.setControl(new VoltageOut(-ElevatorSpeed));
    }
    public void stop(){
        ElevatorMotor1.setControl(new VoltageOut(0));
        ElevatorMotor2.setControl(new VoltageOut(0));

    }
}
