package frc.robot;

import swervelib.SwerveDrive;
import swervelib.parser.SwerveParser;

import java.io.File;

import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.kinematics.SwerveModuleState;

public class SwerveDriveWrapper {

    private final SwerveDrive swerve;

    public SwerveDriveWrapper() {
        try {
            File json = new File("/home/lvuser/deploy/yagsl/");
            swerve = new SwerveParser(json).createSwerveDrive(3);
        } catch (Exception e) {
            throw new RuntimeException("Erro carregando configuração YAGSL!", e);
        }
    }

    public void drive(Translation2d translation, double rot, boolean fieldCentric, boolean isOpenLoop) {
        swerve.drive(translation, rot, fieldCentric, isOpenLoop);
    }

    public void zeroGyro() {
        swerve.zeroGyro();
    }

    public void setModuleStates(SwerveModuleState[] states, boolean isOpenLoop) {
        swerve.setModuleStates(states, isOpenLoop);
    }
}
