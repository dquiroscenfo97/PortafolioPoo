CREATE DATABASE IF NOT EXISTS BDBuscaminas;
USE BDBuscaminas;

CREATE TABLE jugadores (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE
);

CREATE TABLE estadisticas (
    ID INT AUTO_INCREMENT PRIMARY KEY,
    idJugador INT NOT NULL UNIQUE,
    partidasJugadas INT DEFAULT 0,
    partidasGanadas INT DEFAULT 0,
    partidasPerdidas INT DEFAULT 0,
    FOREIGN KEY (idJugador) REFERENCES jugadores(ID) ON DELETE CASCADE
);