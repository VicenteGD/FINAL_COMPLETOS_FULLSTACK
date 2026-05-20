CREATE TABLE IF NOT EXISTS cupones (
                                       id BIGINT PRIMARY KEY AUTO_INCREMENT,
                                       codigo VARCHAR(50) UNIQUE NOT NULL,
    descripcion VARCHAR(255),
    porcentaje_descuento DECIMAL(5,2),
    monto_fijo_descuento DECIMAL(10,2),
    fecha_expiracion DATE NOT NULL,
    activo BOOLEAN DEFAULT TRUE,
    uso_maximo INT DEFAULT 1
    );

CREATE INDEX idx_cupones_codigo ON cupones(codigo);
CREATE INDEX idx_cupones_fecha_expiracion ON cupones(fecha_expiracion);