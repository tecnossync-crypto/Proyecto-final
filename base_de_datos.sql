-- Base de datos local para el proyecto (misma estructura que la base remota del PDF)

CREATE DATABASE IF NOT EXISTS almacenitlafinal;
USE almacenitlafinal;

CREATE TABLE IF NOT EXISTS usuarios (
    idUser INT AUTO_INCREMENT PRIMARY KEY,
    UserName VARCHAR(140) NOT NULL,
    Nombre VARCHAR(140),
    Apellido VARCHAR(140),
    Telefono VARCHAR(140),
    Email VARCHAR(140),
    Password VARCHAR(140)
);

CREATE TABLE IF NOT EXISTS productos (
    idProducto INT AUTO_INCREMENT PRIMARY KEY,
    NombreProducto VARCHAR(140),
    MarcaProducto VARCHAR(140),
    CategoriaProducto VARCHAR(140),
    PrecioProducto INT,
    StockProducto INT
);

-- usuario que usa la aplicacion para conectarse (solo desde esta PC)
CREATE USER IF NOT EXISTS 'almacen'@'localhost' IDENTIFIED BY 'KVEc6L8VJTHcvMeN';
GRANT SELECT, INSERT, UPDATE, DELETE ON almacenitlafinal.* TO 'almacen'@'localhost';
FLUSH PRIVILEGES;