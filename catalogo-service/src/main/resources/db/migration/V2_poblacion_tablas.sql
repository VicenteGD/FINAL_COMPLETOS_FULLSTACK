-- ==========================================
-- MICROSERVICIO: msvc-catalogo
-- VERSIÓN: V2
-- DESCRIPCIÓN: Población de datos de ejemplo
-- ==========================================

-- 1. POBLAR CATEGORIAS
INSERT INTO categorias (nombre, descripcion, activo) VALUES
                                                         ('Completos', 'Completos tradicionales y especiales', TRUE),
                                                         ('Bebidas', 'Bebidas gaseosas, jugos y aguas', TRUE),
                                                         ('Acompañamientos', 'Papas fritas, aros de cebolla y otros', TRUE),
                                                         ('Postres', 'Postres caseros', TRUE),
                                                         ('Salsas', 'Salsas adicionales', TRUE);

-- 2. POBLAR PRODUCTOS
INSERT INTO productos (nombre, descripcion, precio, disponible, categoria_id) VALUES
                                                                                  ('Completo Italiano', 'Tomate, palta y mayo', 3500, TRUE, 1),
                                                                                  ('Completo Dinámico', 'Chucrut, palta y mayo', 3800, TRUE, 1),
                                                                                  ('Completo Alemán', 'Chucrut y mostaza', 3400, TRUE, 1),
                                                                                  ('Completo Americano', 'Tocino, queso cheddar y salsa BBQ', 4200, TRUE, 1),
                                                                                  ('Completo Vegano', 'Tofu, lechuga, tomate y salsa vegana', 3900, TRUE, 1),
                                                                                  ('Coca-Cola 500cc', 'Bebida gaseosa', 1500, TRUE, 2),
                                                                                  ('Sprite 500cc', 'Bebida gaseosa lima limón', 1500, TRUE, 2),
                                                                                  ('Fanta Naranja 500cc', 'Bebida gaseosa sabor naranja', 1500, TRUE, 2),
                                                                                  ('Agua Mineral 500cc', 'Agua mineral sin gas', 1200, TRUE, 2),
                                                                                  ('Jugo Natural de Naranja', 'Jugo recién exprimido', 2000, TRUE, 2),
                                                                                  ('Papas Fritas', 'Porción mediana', 2500, TRUE, 3),
                                                                                  ('Aros de Cebolla', 'Porción mediana', 2800, TRUE, 3),
                                                                                  ('Papas Fritas con Cheddar', 'Porción mediana con queso cheddar', 3500, TRUE, 3),
                                                                                  ('Brownie', 'Brownie de chocolate con nueces', 2000, TRUE, 4),
                                                                                  ('Helado de Vainilla', 'Bola de helado artesanal', 1800, TRUE, 4),
                                                                                  ('Salsa BBQ', 'Salsa barbacoa 50cc', 500, TRUE, 5),
                                                                                  ('Salsa Ranch', 'Salsa ranch 50cc', 500, TRUE, 5),
                                                                                  ('Salsa Picante', 'Salsa picante 50cc', 500, TRUE, 5);

-- 3. ACTUALIZAR CONTADOR DE PRODUCTOS POR CATEGORÍA (opcional, para referencia)
-- Esto es solo informativo, no afecta la funcionalidad
SELECT
    c.nombre AS categoria,
    COUNT(p.id) AS cantidad_productos
FROM categorias c
         LEFT JOIN productos p ON p.categoria_id = c.id
GROUP BY c.id;