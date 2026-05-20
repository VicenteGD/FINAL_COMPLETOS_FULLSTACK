INSERT INTO proveedores (rut, nombre, contacto, telefono, email, direccion, activo) VALUES
                                                                                        ('76123456-7', 'Panadería El Trigal', 'Juan Pérez', '+56912345678', 'ventas@trigal.cl', 'Av. Panadero 123', TRUE),
                                                                                        ('76234567-8', 'Carnes La Buena Carne', 'María González', '+56987654321', 'contacto@labuenacarne.cl', 'Calle Carnes 456', TRUE),
                                                                                        ('76345678-9', 'Verduras Don Tomate', 'Carlos López', '+56911223344', 'carlos@dontomate.cl', 'Mercado Central Local 12', TRUE),
                                                                                        ('76456789-0', 'Bebidas del Sur', 'Claudia Rojas', '+56999887766', 'claudia@bebidasdelsur.cl', 'Av. Bebidas 789', TRUE),
                                                                                        ('76567890-1', 'Salsas y Aderezos La Casera', 'Pedro Soto', '+56944556677', 'pedro@lacasera.cl', 'Pasaje Salsero 321', TRUE);

INSERT INTO insumos (nombre, categoria, unidad_medida, precio_unitario, proveedor_id) VALUES
                                                                                          ('Pan de completo', 'Pan', 'UNIDAD', 250, 1),
                                                                                          ('Marraqueta', 'Pan', 'UNIDAD', 200, 1),
                                                                                          ('Vienesa premium', 'Carne', 'UNIDAD', 350, 2),
                                                                                          ('Vienesa normal', 'Carne', 'UNIDAD', 280, 2),
                                                                                          ('Tomate', 'Verdura', 'KG', 1500, 3),
                                                                                          ('Palta', 'Verdura', 'KG', 4000, 3),
                                                                                          ('Lechuga', 'Verdura', 'UNIDAD', 500, 3),
                                                                                          ('Coca-Cola 500cc', 'Bebida', 'UNIDAD', 800, 4),
                                                                                          ('Sprite 500cc', 'Bebida', 'UNIDAD', 750, 4),
                                                                                          ('Mayonesa', 'Salsa', 'LITRO', 2500, 5),
                                                                                          ('Ketchup', 'Salsa', 'LITRO', 2200, 5),
                                                                                          ('Mostaza', 'Salsa', 'LITRO', 2100, 5);