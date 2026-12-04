CREATE DATABASE IF NOT EXISTS sistema_citas;
USE sistema_citas;

CREATE TABLE IF NOT EXISTS roles (id INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(50) NOT NULL);
CREATE TABLE IF NOT EXISTS usuarios (id INT AUTO_INCREMENT PRIMARY KEY, usuario VARCHAR(50) NOT NULL UNIQUE, contrasena VARCHAR(100) NOT NULL, id_rol INT, FOREIGN KEY (id_rol) REFERENCES roles(id));
CREATE TABLE IF NOT EXISTS clientes (id INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100) NOT NULL, telefono VARCHAR(20), email VARCHAR(100), cedula VARCHAR(20) UNIQUE);
CREATE TABLE IF NOT EXISTS empleados (id INT AUTO_INCREMENT PRIMARY KEY, id_usuario INT, nombre VARCHAR(100) NOT NULL, especialidad VARCHAR(100), telefono VARCHAR(20), FOREIGN KEY (id_usuario) REFERENCES usuarios(id));
CREATE TABLE IF NOT EXISTS servicios (id INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(100) NOT NULL, descripcion TEXT, precio DECIMAL(10,2) NOT NULL, duracion_minutos INT NOT NULL);
CREATE TABLE IF NOT EXISTS estados_cita (id INT AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(30) NOT NULL);
CREATE TABLE IF NOT EXISTS citas (id INT AUTO_INCREMENT PRIMARY KEY, id_cliente INT NOT NULL, id_empleado INT NOT NULL, id_servicio INT NOT NULL, id_estado INT NOT NULL DEFAULT 1, fecha DATE NOT NULL, hora TIME NOT NULL, notas TEXT, fecha_creacion DATETIME DEFAULT CURRENT_TIMESTAMP, FOREIGN KEY (id_cliente) REFERENCES clientes(id), FOREIGN KEY (id_empleado) REFERENCES empleados(id), FOREIGN KEY (id_servicio) REFERENCES servicios(id), FOREIGN KEY (id_estado) REFERENCES estados_cita(id));
CREATE TABLE IF NOT EXISTS configuracion (id INT PRIMARY KEY, nombre VARCHAR(100) NOT NULL DEFAULT 'NEXYRA STUDIO', telefono VARCHAR(30) DEFAULT '310 123 4567', direccion VARCHAR(200) DEFAULT 'Monteria, Cordoba', apertura VARCHAR(10) DEFAULT '08:00', cierre VARCHAR(10) DEFAULT '19:00', tema VARCHAR(30) DEFAULT 'Oscuro Elegante', notificaciones TINYINT(1) DEFAULT 1, evitar_cruce TINYINT(1) DEFAULT 1);

INSERT IGNORE INTO roles (id, nombre) VALUES (1,'Administrador'), (2,'Empleado'), (3,'Recepcionista');
INSERT IGNORE INTO usuarios (id, usuario, contrasena, id_rol) VALUES (1,'admin','admin123',1);
INSERT IGNORE INTO estados_cita (id, nombre) VALUES (1,'Pendiente'), (2,'Confirmada'), (3,'Cancelada'), (4,'Atendida');
INSERT IGNORE INTO configuracion (id, nombre, telefono, direccion, apertura, cierre, tema, notificaciones, evitar_cruce) VALUES (1,'NEXYRA STUDIO','310 123 4567','Monteria, Cordoba','08:00','19:00','Oscuro Elegante',1,1);
