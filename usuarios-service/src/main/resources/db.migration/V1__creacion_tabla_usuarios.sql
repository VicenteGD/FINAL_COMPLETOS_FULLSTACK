-- ==========================================
-- MICROSERVICIO: msvc-cuentas
-- VERSIÓN: V1
-- DESCRIPCIÓN: Creación de tablas Usuario y Cliente
-- ==========================================

-- 1. TABLA USUARIOS
CREATE TABLE IF NOT EXISTS usuarios (
                                        id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                        email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(20) DEFAULT 'CLIENTE',
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );

-- 2. TABLA CLIENTES
CREATE TABLE IF NOT EXISTS clientes (
                                        id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                        rut VARCHAR(12) UNIQUE NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(15),
    direccion VARCHAR(200),
    usuario_id BIGINT UNIQUE,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE SET NULL
    );

-- 3. ÍNDICES PARA BÚSQUEDAS RÁPIDAS
CREATE INDEX idx_usuario_email ON usuarios(email);
CREATE INDEX idx_cliente_rut ON clientes(rut);
CREATE INDEX idx_cliente_nombre ON clientes(nombre);