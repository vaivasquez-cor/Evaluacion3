CREATE DATABASE taller;

USE taller;

CREATE TABLE taller.bicicleta(
	id INT AUTO_INCREMENT PRIMARY KEY,
    tipo VARCHAR(50) NOT NULL,
    codigo VARCHAR(50) NOT NULL,
    anio_fabricacion INT NOT NULL,
    peso DECIMAL NOT NULL,
    autonomia_km INT NULL,
    bateria_certificada BOOLEAN NULL,
    garantia_extendida BOOLEAN NULL,
    suspenciones INT NULL
);