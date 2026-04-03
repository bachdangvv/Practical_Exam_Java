-- 1. Tạo Database
CREATE DATABASE IF NOT EXISTS HeroGame;
USE HeroGame;

-- 2. Tạo bảng National
CREATE TABLE National (
    NationalId INT AUTO_INCREMENT PRIMARY KEY,
    NationalName VARCHAR(100) NOT NULL
);

-- 3. Tạo bảng Player
CREATE TABLE Player (
    PlayerId INT AUTO_INCREMENT PRIMARY KEY,
    NationalId INT,
    PlayerName VARCHAR(255) NOT NULL,
    HighScore INT DEFAULT 0,
    Level INT DEFAULT 1,
    CONSTRAINT FK_National FOREIGN KEY (NationalId) 
    REFERENCES National(NationalId)
);