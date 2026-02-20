-- Insertar users de prueba
INSERT INTO users (id, name, email, created_at) VALUES
(1, 'Juan Pérez', 'juan.perez@example.com', CURRENT_TIMESTAMP()),
(2, 'María García', 'maria.garcia@example.com', CURRENT_TIMESTAMP()),
(3, 'Carlos López', 'carlos.lopez@example.com', CURRENT_TIMESTAMP());

-- Insertar slots de prueba para Juan Pérez
INSERT INTO slots (id, user_id, start_time, end_time, status, meeting_id, created_at, updated_at) VALUES
(1, 1, DATEADD('DAY', 1, CURRENT_TIMESTAMP()), DATEADD('HOUR', 1, DATEADD('DAY', 1, CURRENT_TIMESTAMP())), 'FREE', NULL, CURRENT_TIMESTAMP(), CURRENT_TIMESTAMP()),
(2, 1, DATEADD('HOUR', 2, DATEADD('DAY', 1, CURRENT_TIMESTAMP())), DATEADD('HOUR', 3, DATEADD('DAY', 1, CURRENT_TIMESTAMP())), 'FREE', NULL, CURRENT_TIMESTAMP(), CURRENT_TIMESTAMP()),
(3, 1, DATEADD('HOUR', 4, DATEADD('DAY', 1, CURRENT_TIMESTAMP())), DATEADD('HOUR', 5, DATEADD('DAY', 1, CURRENT_TIMESTAMP())), 'FREE', NULL, CURRENT_TIMESTAMP(), CURRENT_TIMESTAMP());

-- Insertar slots de prueba para María García
INSERT INTO slots (id, user_id, start_time, end_time, status, meeting_id, created_at, updated_at) VALUES
(4, 2, DATEADD('DAY', 2, CURRENT_TIMESTAMP()), DATEADD('HOUR', 1, DATEADD('DAY', 2, CURRENT_TIMESTAMP())), 'FREE', NULL, CURRENT_TIMESTAMP(), CURRENT_TIMESTAMP()),
(5, 2, DATEADD('HOUR', 2, DATEADD('DAY', 2, CURRENT_TIMESTAMP())), DATEADD('HOUR', 3, DATEADD('DAY', 2, CURRENT_TIMESTAMP())), 'FREE', NULL, CURRENT_TIMESTAMP(), CURRENT_TIMESTAMP());

-- Insertar una reunión de prueba asignada al slot 6
INSERT INTO meetings (id, title, description, user_count,  created_at) VALUES
(1, 'Reunión de Planning', 'Reunión para planificar el sprint',  1, CURRENT_TIMESTAMP());


