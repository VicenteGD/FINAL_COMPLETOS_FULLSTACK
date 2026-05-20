
-- 1. TABLA CATEGORIAS
CREATE TABLE IF NOT EXISTS categorias (
                                          id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                          nombre VARCHAR(50) NOT NULL UNIQUE,
    descripcion VARCHAR(200),
    activo BOOLEAN DEFAULT TRUE
    );

-- 2. TABLA PRODUCTOS
CREATE TABLE IF NOT EXISTS productos (
                                         id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                         nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion VARCHAR(500),
    precio DECIMAL(10,2) NOT NULL,
    disponible BOOLEAN DEFAULT TRUE,
    categoria_id BIGINT,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (categoria_id) REFERENCES categorias(id) ON DELETE SET NULL
    );