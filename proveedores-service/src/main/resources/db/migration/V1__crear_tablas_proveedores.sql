CREATE TABLE IF NOT EXISTS proveedores (
                                           id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                           rut VARCHAR(12) UNIQUE NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    contacto VARCHAR(100),
    telefono VARCHAR(15),
    email VARCHAR(100),
    direccion VARCHAR(200),
    activo BOOLEAN DEFAULT TRUE
    );

CREATE TABLE IF NOT EXISTS insumos (
                                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                       nombre VARCHAR(100) NOT NULL,
    categoria VARCHAR(50),
    unidad_medida VARCHAR(20),
    precio_unitario DECIMAL(10,2),
    proveedor_id BIGINT,
    FOREIGN KEY (proveedor_id) REFERENCES proveedores(id) ON DELETE CASCADE
    );

CREATE INDEX idx_proveedores_rut ON proveedores(rut);
CREATE INDEX idx_insumos_proveedor ON insumos(proveedor_id);
CREATE INDEX idx_insumos_categoria ON insumos(categoria);