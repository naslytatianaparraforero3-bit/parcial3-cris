CREATE DATABASE IF NOT EXISTS donAparato;
USE donAparato;

CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    edad INT NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    tipo CHAR(1)
);

CREATE TABLE IF NOT EXISTS compras (
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL,
    producto VARCHAR(100) NOT NULL,
    valor_unitario DOUBLE NOT NULL,
    cantidad INT NOT NULL,
    total DOUBLE NOT NULL,
    descuento DOUBLE NOT NULL,
    total_final DOUBLE NOT NULL,
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id)
);
