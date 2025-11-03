-- db/clinica_init.sql
DROP DATABASE IF EXISTS clinica;
CREATE DATABASE clinica CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE clinica;
CREATE TABLE medicos (
  id VARCHAR(20) PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  especialidad ENUM('GENERAL','ESPECIALISTA') NOT NULL
);
CREATE TABLE citas (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  cedula_paciente VARCHAR(20) NOT NULL,
  id_medico VARCHAR(20) NOT NULL,
  fecha DATE NOT NULL,
  hora TIME NOT NULL,
  estado VARCHAR(20) NOT NULL,
  CONSTRAINT fk_cita_medico FOREIGN KEY (id_medico) REFERENCES medicos(id),
  CONSTRAINT uk_medico_fecha_hora UNIQUE (id_medico, fecha, hora)
);
INSERT INTO medicos (id, nombre, especialidad) VALUES
('M001','Dra. Carolina Suárez','GENERAL'),
('M002','Dr. Adrián Rivera','ESPECIALISTA');