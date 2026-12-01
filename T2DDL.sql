-- APUNTES DDL

-- Muestra todas las bases de datos existentes en el servidor
SHOW DATABASES;

-- Crea una base de datos llamada ejemplo2 con el juego de caracteres UTF8
CREATE DATABASE ejemplo2 CHARACTER SET utf8;

-- Selecciona la base de datos ejemplo2
USE ejemplo2;

-- Muestra los valores de las variables del sistema character_set_database y collation_database
-- Estas variables muestran el código de caracteres y el cotejamiento que usa la base de datos
SELECT @@character_set_database, @@collation_database;

-- Visualiza la sentencia SQL que creó la base de datos ejemplo2
SHOW CREATE DATABASE ejemplo2;

-- Borra la base de datos ejemplo2
Drop DATABASE ejemplo2;

-- Borra la base de datos proveedores si existe
DROP DATABASE IF EXISTS proveedores;

-- Crea la base de datos proveedores con el juego de caracteres UTF8MB4
CREATE DATABASE proveedores CHARSET utf8mb4;

-- Selecciona la base de datos proveedores
USE proveedores;

-- Crea la tabla categoria
Create TABLE categoria (
	-- La columna id es una clave primaria entera sin signo con autoincremento
	id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
	-- La columna nombre es un varchar de longitud 100 que no admite valores nulos
	nombre VARCHAR(100) NOT NULL
);

CREATE TABLE pieza (
	-- La columna id es una clave primaria entera sin signo con autoincremento
    id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    -- La columna nombre es un varchar de longitud 100 que no admite valores nulos
    nombre VARCHAR(100) NOT NULL,
    -- La columna color es un varchar de longitud 50 que no admite valores nulos
    color VARCHAR(50) NOT NULL,
    -- La columna precio guarda valores decimales de 7 dígitos en total y 2 decimales.
    -- No admite valores nulos y estos valores serán mayores que 0.
    precio DECIMAL(7,2) NOT NULL CHECK (precio > 0),
    -- La columna id_categoria almacenará valores enteros sin signo.
    -- No admite valores nulos
    id_categoria INT UNSIGNED NOT NULL,
    -- La columna id_categoria es una clave foránea que referencia a la columna id de la tabla categoría,
    -- que es clave primaria
    FOREIGN KEY (id_categoria) REFERENCES categoria(id)
    );
    
    INSERT INTO categoria (nombre) VALUES ("Herramientas");
    SELECT * FROM categoria;
    INSERT INTO pieza (nombre, color, precio, id_categoria) VALUES ("Destornillador", "azul", "7.99", "1");
    SELECT * FROM pieza;
    
    -- Se crea la base de datos de una agencia de viajes
    DROP DATABASE IF EXISTS agencia;
    CREATE DATABASE agencia CHARSET utf8mb4;
    USE agencia;
    
    CREATE TABLE turista (
    id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    dirección VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL
    );
    INSERT INTO turista (nombre, apellidos, dirección, telefono) VALUES ("Ana", "Castillo Fernandez", "Calle Larios", "611132425"),
    ("Miguel", "Perez Fernandez", "Calle Ancla", "123456789");
    SELECT * FROM turista;
    
    CREATE TABLE hotel (
    id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50),
    direccion VARCHAR(100) NOT NULL,
    ciudad VARCHAR(25) NOT NULL,
    plazas INT UNSIGNED NOT NULL DEFAULT 0,
    telefono VARCHAR(9) NOT NULL
    );
    
    INSERT INTO hotel (nombre, direccion, ciudad, plazas, telefono)
    VALUES ("Mrador del mar", "Paseo Marítimo", "Marbella", 600, "952234567"),
    ("ACB Bookigs", "La Carihuela", "Torremolinos", 350, "952334567");
    SELECT * FROM hotel;
    
    CREATE TABLE reserva (
    id_turista INT UNSIGNED NOT NULL,
    id_hotel INT UNSIGNED NOT NULL,
    fecha_entrada DATETIME NOT NULL,
    fecha_salida DATETIME NOT NULL,
    regimen ENUM('MP', 'PC'),
    PRIMARY KEY (id_turista, id_hotel),
    FOREIGN KEY (id_turista) REFERENCES turista(id),
    FOREIGN KEY (id_hotel) REFERENCES hotel(id)
    );
    
    INSERT INTO reserva (id_turista, id_hotel, fecha_entrada, fecha_salida, regimen)
    VALUES (1, 1, "2026-10-05 12:00", "2026-10-08 12:00", "PC"),
    (2, 2, "2026-10-03 12:30", "2026-10-10 12:30", "MP");
    SELECT * FROM reserva;



 DROP DATABASE IF EXISTS agencia;
    CREATE DATABASE agencia CHARSET utf8mb4;
    USE agencia;
    
    CREATE TABLE turista (
    id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    dirección VARCHAR(100) NOT NULL,
    telefono VARCHAR(9) NOT NULL
    );
    INSERT INTO turista (nombre, apellidos, dirección, telefono) VALUES ("Ana", "Castillo Fernandez", "Calle Larios", "611132425"),
    ("Miguel", "Perez Fernandez", "Calle Ancla", "123456789");
    SELECT * FROM turista;
    
    CREATE TABLE hotel (
    id INT UNSIGNED AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50),
    direccion VARCHAR(100) NOT NULL,
    ciudad VARCHAR(25) NOT NULL,
    plazas INT UNSIGNED NOT NULL DEFAULT 0,
    telefono VARCHAR(9) NOT NULL
    );
    
    INSERT INTO hotel (nombre, direccion, ciudad, plazas, telefono)
    VALUES ("Mrador del mar", "Paseo Marítimo", "Marbella", 600, "952234567"),
    ("ACB Bookigs", "La Carihuela", "Torremolinos", 350, "952334567");
    SELECT * FROM hotel;
    
    CREATE TABLE reserva (
    id INT UNSIGNED auto_increment PRIMARY KEY,
    id_turista INT UNSIGNED NOT NULL,
    id_hotel INT UNSIGNED NOT NULL,
    fecha_entrada DATETIME NOT NULL,
    fecha_salida DATETIME NOT NULL,
    regimen ENUM('MP', 'PC'),   -- "Set" para asignar más de 1 solo valor
    PRIMARY KEY (id_turista, id_hotel),
    FOREIGN KEY (id_turista) REFERENCES turista(id) ON DELETE SET NULL,
    FOREIGN KEY (id_hotel) REFERENCES hotel(id) ON DELETE SET NULL
    );
    
  
    
    INSERT INTO reserva (id_turista, id_hotel, fecha_entrada, fecha_salida, regimen)
    VALUES (1, 1, "2026-10-05 12:00", "2026-10-08 12:00", "PC"),
    (2, 2, "2026-10-03 12:30", "2026-10-10 12:30", "MP");
    SELECT * FROM reserva;
    
    DELETE FROM turista WHERE id=1;
    
-- use agencia;
-- drop table agencia.turista;
-- la sentencia alter table permite modificaar la estructura de una tabla

alter table hotel modify nombre varchar(30) not null;

alter table hotel change nombre nombre_hotel varchar(30) not null;
-- se fija el valor por defecto de la columna regimen en 'MP'
alter table reserva alter regimen set default 'MP';

-- se elimina el valor por defecto de la columna regimen de la tabla reserva
alter table reserva alter regimen drop default;
-- se anade una columna nueva a la tabla hotel
alter table hotel add num_estrellas int check (num_estrellas > 0 and num_estrellas <= 5);

alter table hotel drop num_estrellas;
-- se anade la columna num_estrellas despues de la columna nombre
alter table hotel add num_estrellas int check (num_estrellas > 0 and num_estrellas <= 5) after nombre_hotel;

describe reserva;


insert into hotel(nombre_hotel, direccion, ciudad, plazas, telefono, num_estrellas)
values('Malaga palace', 'Larios 11', 'Malaga', '250', 952321234, 5);
select * from hotel;
-- se muestra las tablas de la base de datos
show tables;
-- muestra la estructura de la tabla hotel
describe hotel;
-- Muestra la sentencia create table que creo la tabla hotel
show create table hotel;