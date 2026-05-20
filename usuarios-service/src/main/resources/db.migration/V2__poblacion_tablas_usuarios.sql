-- ==========================================
-- MICROSERVICIO: msvc-cuentas
-- VERSIÓN: V2
-- DESCRIPCIÓN: Población de datos de ejemplo
-- ==========================================

-- 1. INSERTAR USUARIOS
INSERT INTO usuarios (email, password, rol, activo) VALUES
                                                        ('admin@completos.cl', 'admin123', 'ADMIN', TRUE),
                                                        ('juan.perez@cliente.cl', 'cliente123', 'CLIENTE', TRUE),
                                                        ('maria.lopez@cliente.cl', 'cliente123', 'CLIENTE', TRUE),
                                                        ('carlos.gonzalez@cliente.cl', 'cliente123', 'CLIENTE', TRUE);

-- 2. INSERTAR CLIENTES (vinculados a usuarios)
INSERT INTO clientes (rut, nombre, telefono, direccion, usuario_id) VALUES
                                                                        ('11111111-1', 'Admin Principal', '912345678', 'Oficina Central',
                                                                         (SELECT id FROM usuarios WHERE email = 'admin@completos.cl')),
                                                                        ('22222222-2', 'Juan Perez', '987654321', 'Av. Siempre Viva 456',
                                                                         (SELECT id FROM usuarios WHERE email = 'juan.perez@cliente.cl')),
                                                                        ('33333333-3', 'Maria Lopez', '955556666', 'Calle Los Clientes 789',
                                                                         (SELECT id FROM usuarios WHERE email = 'maria.lopez@cliente.cl')),
                                                                        ('44444444-4', 'Carlos Gonzalez', '944443333', 'Pasaje Los completos 123',
                                                                         (SELECT id FROM usuarios WHERE email = 'carlos.gonzalez@cliente.cl'));

-- 3. VERIFICAR DATOS INSERTADOS (opcional, solo para referencia)
SELECT '===== USUARIOS =====' AS '';
SELECT id, email, rol, activo FROM usuarios;

SELECT '===== CLIENTES =====' AS '';
SELECT c.id, c.rut, c.nombre, c.telefono, u.email
FROM clientes c
         JOIN usuarios u ON u.id = c.usuario_id;