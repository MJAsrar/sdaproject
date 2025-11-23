-- ====================================
-- CampusCraves Database Creation Script
-- ====================================

-- Create Database
IF NOT EXISTS (SELECT name FROM sys.databases WHERE name = 'CampusCravesDB')
BEGIN
    CREATE DATABASE CampusCravesDB;
    PRINT '✓ Database CampusCravesDB created successfully';
END
ELSE
BEGIN
    PRINT '! Database CampusCravesDB already exists';
END
GO

USE CampusCravesDB;
GO

PRINT 'Using CampusCravesDB database';
GO

