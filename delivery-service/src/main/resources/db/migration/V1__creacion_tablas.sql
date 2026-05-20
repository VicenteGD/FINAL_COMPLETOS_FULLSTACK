CREATE TABLE repartidores (

                              id_repartidor INT PRIMARY KEY AUTO_INCREMENT,
                              nombre VARCHAR(100),
                              telefono VARCHAR(50),
                              patente_vehiculo VARCHAR(50),
                              disponible BOOLEAN
);

CREATE TABLE entregas (

                          id_entrega INT PRIMARY KEY AUTO_INCREMENT,
                          id_pedido INT,
                          direccion_entrega VARCHAR(255),
                          estado_entrega VARCHAR(100),
                          fecha_salida VARCHAR(100),
                          fecha_entrega VARCHAR(100),
                          id_repartidor INT,

                          CONSTRAINT fk_repartidor
                              FOREIGN KEY (id_repartidor)
                                  REFERENCES repartidores(id_repartidor)
);