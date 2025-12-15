package frc.robot;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;
import edu.wpi.first.wpilibj.PS5Controller;
import edu.wpi.first.wpilibj.TimedRobot;

public class Robot extends TimedRobot {

    private SwerveDriveWrapper swerve;
    private PS5Controller ps5;

    @Override
    public void robotInit() {
        swerve = new SwerveDriveWrapper();
        ps5 = new PS5Controller(0);
    }

    @Override
    public void teleopPeriodic() {

        double x = ps5.getLeftX();  
        double y = ps5.getLeftY();  
        double x2 = ps5.getRightX(); 

        // deadband
        if (Math.abs(y) < 0.05) y = 0;
        if (Math.abs(x)  < 0.05) x  = 0;
        if (Math.abs(x2)  < 0.05) x2  = 0;

        swerve.drive(new Translation2d(x, y), x2,true, true);
    }

    @Override
    public void disabledInit() {}
}