-- 1. TABLA: USUARIOS
-- Contraseña 'Dieg_025'
INSERT INTO usuarios (id_usuario, nombre, correo, password, telefono, fecha_registro) VALUES (1, 'Diego León', 'diegoleon6431@gmail.com', '$2a$10$CtjyjszppENk0c4UbH93MumUIEPJDm6S4jvLywNsn.YPiabcmm7z6', '987654321', NOW()) ON CONFLICT DO NOTHING;
-- Contraseña 'Thirsa_18'
INSERT INTO usuarios (id_usuario, nombre, correo, password, telefono, fecha_registro) VALUES (2, 'Thirsa Alvarez', 'thirsa18utp@gmail.com', '$2a$10$r0MEAoQXBUzPxngcmMux2uJor0osBnO/bbCYaFpS7ORcqqVbxAIKC', '999888777', NOW()) ON CONFLICT DO NOTHING;
-- Contraseña 'Danae_26'
INSERT INTO usuarios (id_usuario, nombre, correo, password, telefono, fecha_registro) VALUES (3, 'Dana Quiñones', 'dana@gmail.com', '$2a$10$Qv9whsuC2MDRjnwvSCaUsO3P5aV0OGeaJi2dei4GoCZ6XHikLXRke', '987654567', NOW()) ON CONFLICT DO NOTHING;

-- 2. TABLA: PERFILES_PREMIUM
INSERT INTO perfiles_premium (id_usuario, cantidad_puntos, fecha_vencimiento) VALUES (2, 100, '2026-10-06') ON CONFLICT DO NOTHING;
INSERT INTO perfiles_premium (id_usuario, cantidad_puntos, fecha_vencimiento) VALUES (3, 200, '2026-10-07') ON CONFLICT DO NOTHING;

-- 3. TABLA: CATEGORIAS
INSERT INTO categorias (id_categoria, nombre, color) VALUES (1, 'Tecnología', '#d5e6f3') ON CONFLICT DO NOTHING;
INSERT INTO categorias (id_categoria, nombre, color) VALUES (2, 'Ropa y Accesorios', '#d2ece4') ON CONFLICT DO NOTHING;
INSERT INTO categorias (id_categoria, nombre, color) VALUES (3, 'Hogar y Cocina', '#f5eed3') ON CONFLICT DO NOTHING;
INSERT INTO categorias (id_categoria, nombre, color) VALUES (4, 'Belleza y Salud', '#e8dbfd') ON CONFLICT DO NOTHING;
INSERT INTO categorias (id_categoria, nombre, color) VALUES (5, 'Juguetes', '#fadcd9') ON CONFLICT DO NOTHING;

-- 4. TABLA: IMPORTADORES
INSERT INTO importadores (id_importador, nombre_empresa, correo, telefono, direccion, estado) VALUES (1, 'Asia Import Perú S.A.C.', 'ventas@asiaimport.pe', '+51999888777', 'Av. Garcilaso de la Vega 1234, Lima', 'Activo') ON CONFLICT DO NOTHING;
INSERT INTO importadores (id_importador, nombre_empresa, correo, telefono, direccion, estado) VALUES (2, 'Logística Global del Pacífico', 'contacto@loglobal.pe', '+51999111222', 'Calle Los Pinos 456, San Isidro', 'Activo') ON CONFLICT DO NOTHING;
INSERT INTO importadores (id_importador, nombre_empresa, correo, telefono, direccion, estado) VALUES (3, 'Importaciones Hiraoka S.A.', 'soporte@hiraoka.com.pe', '+5114113000', 'Av. Abancay 483, Lima', 'Activo') ON CONFLICT DO NOTHING;
INSERT INTO importadores (id_importador, nombre_empresa, correo, telefono, direccion, estado) VALUES (4, 'MegaDistribuidora Lima', 'info@megadistribuidora.pe', '+51988777666', 'Jr. Cuzco 567, Cercado de Lima', 'Activo') ON CONFLICT DO NOTHING;
INSERT INTO importadores (id_importador, nombre_empresa, correo, telefono, direccion, estado) VALUES (5, 'Inversiones Alpa S.A.C.', 'ventas@inversionesalpa.pe', '+51955444333', 'Av. Larco 789, Miraflores', 'Activo') ON CONFLICT DO NOTHING;

-- 5. TABLA: PRODUCTOS
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (1, 1, 'Audífonos Inalámbricos SoundPro X1', 'Audio de alta resolución con cancelación activa de ruido.', '/img/p1.webp') ON CONFLICT DO NOTHING;
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (2, 1, 'Reloj Inteligente FitTrack Pro', 'Smartwatch con monitoreo de frecuencia cardíaca y pasos.', '/img/p2.webp') ON CONFLICT DO NOTHING;
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (3, 3, 'Olla Arrocera Digital ChefMax', 'Olla arrocera inteligente con panel de control digital.', '/img/p3.webp') ON CONFLICT DO NOTHING;
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (4, 3, 'Set de Ollas Antiadherentes 5 Piezas', 'Juego de ollas de aluminio con revestimiento de alta resistencia.', '/img/p4.webp') ON CONFLICT DO NOTHING;
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (5, 2, 'Casaca Impermeable Unisex', 'Casaca térmica ligera y resistente al agua.', '/img/p5.webp') ON CONFLICT DO NOTHING;
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (6, 2, 'Pack de 3 Polos Básicos Algodón', 'Polos de algodón 100% peruano, disponibles en varias tallas.', '/img/p6.webp') ON CONFLICT DO NOTHING;
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (7, 4, 'Set de Cuidado Facial', 'Set de productos para la limpieza e hidratación facial.', '/img/p7.webp') ON CONFLICT DO NOTHING;
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (8, 4, 'Loción Hidratante Corporal', 'Loción corporal para el cuidado e hidratación diaria de la piel.', '/img/p8.webp') ON CONFLICT DO NOTHING;
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (9, 5, 'Figura de Acción Iron Man', 'Figura articulada coleccionable de Iron Man.', '/img/p9.webp') ON CONFLICT DO NOTHING;
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (10, 5, 'Figura de Acción Doctor Doom', 'Figura articulada coleccionable de Doctor Doom.', '/img/p10.webp') ON CONFLICT DO NOTHING;
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (11, 5, 'Figura de Acción Capitán América', 'Figura articulada de Capitán América con escudo.', '/img/p11.webp') ON CONFLICT DO NOTHING;
INSERT INTO productos (id_producto, id_categoria, nombre, descripcion, imagen) VALUES (12, 5, 'Muñeca Coleccionable', 'Muñeca coleccionable con diseño colorido y accesorios.', '/img/p12.webp') ON CONFLICT DO NOTHING;

-- REINICIO DE SECUENCIAS PARA ESTA PRIMERA PARTE
SELECT setval(pg_get_serial_sequence('usuarios', 'id_usuario'), COALESCE(MAX(id_usuario), 1)) FROM usuarios;
SELECT setval(pg_get_serial_sequence('categorias', 'id_categoria'), COALESCE(MAX(id_categoria), 1)) FROM categorias;
SELECT setval(pg_get_serial_sequence('importadores', 'id_importador'), COALESCE(MAX(id_importador), 1)) FROM importadores;
SELECT setval(pg_get_serial_sequence('productos', 'id_producto'), COALESCE(MAX(id_producto), 1)) FROM productos;


-- 6. TABLA INTERMEDIA: PROD_IMPORTADOR
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (1, 1, 1, 79.9, 50) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (2, 2, 1, 85.0, 20) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (3, 3, 1, 82.5, 15) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (4, 1, 2, 145.0, 30) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (5, 4, 2, 139.9, 100) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (6, 5, 2, 142.5, 45) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (7, 2, 3, 289.9, 12) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (8, 3, 3, 295.0, 40) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (9, 5, 3, 292.5, 18) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (10, 2, 4, 120.0, 25) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (11, 4, 4, 115.9, 60) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (12, 1, 5, 59.9, 80) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (13, 4, 5, 55.0, 200) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (14, 4, 6, 35.0, 150) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (15, 5, 6, 39.9, 90) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (16, 1, 7, 89.9, 50) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (17, 2, 7, 85.0, 35) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (18, 5, 7, 92.5, 60) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (19, 1, 8, 29.9, 80) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (20, 4, 8, 25.9, 120) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (21, 1, 9, 69.9, 40) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (22, 4, 9, 65.0, 65) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (23, 5, 9, 72.5, 25) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (24, 2, 10, 79.9, 30) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (25, 4, 10, 75.0, 45) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (26, 1, 11, 64.9, 55) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (27, 4, 11, 59.9, 70) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (28, 5, 11, 62.5, 40) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (29, 2, 12, 49.9, 60) ON CONFLICT DO NOTHING;
INSERT INTO prod_importador (id_prod_importador, id_importador, id_producto, precio, stock) VALUES (30, 5, 12, 45.9, 90) ON CONFLICT DO NOTHING;

-- REINICIO DE SECUENCIA PARA PROD_IMPORTADOR
SELECT setval(pg_get_serial_sequence('prod_importador', 'id_prod_importador'), COALESCE(MAX(id_prod_importador), 1)) FROM prod_importador;
