-- ============================================================
-- SCRIPT DE DATOS DE PRUEBA
-- Sistema de Gestión de Colaboradores
-- ============================================================

-- 1. INSERTAR USUARIO PARA LOGIN
INSERT INTO t_usuario (username, password, rol) 
VALUES ('admin', '12345', 'ADMIN');

-- 2. INSERTAR ÁREAS
INSERT INTO t_area (nombre, descripcion, icono, color) VALUES
('Desarrollo', 'Desarrollo de software y tecnología', 'code', '#6366F1'),
('Recursos Humanos', 'Gestión de personal y talento', 'users', '#F59E0B'),
('Finanzas', 'Gestión financiera y contable', 'dollar-sign', '#EF4444'),
('Operaciones', 'Operaciones y logística', 'settings', '#10B981'),
('Marketing', 'Marketing y ventas', 'trending-up', '#8B5CF6');

-- 3. INSERTAR SEDES
INSERT INTO t_sede (nombre_sede, ciudad, pais, direccion) VALUES
('Sede Lima', 'Lima', 'Perú', 'Av. Javier Prado Este 4200, San Isidro'),
('Sede Piura', 'Piura', 'Perú', 'Av. Grau 123, Centro'),
('Sede Arequipa', 'Arequipa', 'Perú', 'Calle Mercaderes 456, Cercado');

-- 4. INSERTAR PUESTOS
INSERT INTO t_puesto (nombre, descripcion, area_id) VALUES
-- Desarrollo
('Desarrollador Senior', 'Desarrollo full-stack con más de 5 años de experiencia', 1),
('Desarrollador Junior', 'Desarrollo de aplicaciones web', 1),
('Arquitecto de Software', 'Diseño de arquitectura de sistemas', 1),
('Practicante de Desarrollo', 'Prácticas en desarrollo de software', 1),
-- Recursos Humanos
('Analista RRHH', 'Gestión de recursos humanos', 2),
('Reclutador', 'Reclutamiento y selección', 2),
-- Finanzas
('Contador', 'Gestión contable', 3),
('Analista Financiero', 'Análisis financiero y presupuesto', 3),
-- Operaciones
('Jefe de Operaciones', 'Gestión de operaciones', 4),
('Coordinador Logística', 'Coordinación logística', 4),
-- Marketing
('Especialista Marketing', 'Marketing digital', 5),
('Community Manager', 'Gestión de redes sociales', 5);

-- 5. INSERTAR COLABORADORES
INSERT INTO t_colaborador (nombre, apellido, dni, telefono, email, fecha_ingreso, estado, url_foto, puesto_id, sede_id) VALUES
-- Sede Lima
('Carlos', 'Araujo Rojas', '72345678', '987654321', 'carlos.araujo@empresa.com', '2023-01-15', 'Activo', NULL, 1, 1),
('Joshua', 'Vilela Calderón', '74567890', '987654323', 'joshua.vilela@empresa.com', '2022-03-10', 'Activo', NULL, 3, 1),
('María', 'López García', '71234567', '987654324', 'maria.lopez@empresa.com', '2023-06-20', 'Activo', NULL, 1, 1),
('Pedro', 'Sánchez Ruiz', '70123456', '987654325', 'pedro.sanchez@empresa.com', '2023-09-01', 'Activo', NULL, 2, 1),
('Lucía', 'Fernández Torres', '73456789', '987654326', 'lucia.fernandez@empresa.com', '2024-01-10', 'Activo', NULL, 4, 1),

-- Sede Piura
('Annie', 'López Martínez', '73456789', '987654322', 'annie.lopez@empresa.com', '2022-11-05', 'Activo', NULL, 5, 2),
('Roberto', 'García Pérez', '72345679', '987654327', 'roberto.garcia@empresa.com', '2023-02-15', 'Activo', NULL, 6, 2),
('Carmen', 'Díaz Flores', '71234568', '987654328', 'carmen.diaz@empresa.com', '2023-07-20', 'Activo', NULL, 9, 2),

-- Sede Arequipa
('Miguel', 'Torres Vega', '70123457', '987654329', 'miguel.torres@empresa.com', '2022-08-12', 'Activo', NULL, 7, 3),
('Patricia', 'Rojas Castro', '74567891', '987654330', 'patricia.rojas@empresa.com', '2023-04-18', 'Activo', NULL, 8, 3),
('Juan', 'Mendoza Silva', '73456780', '987654331', 'juan.mendoza@empresa.com', '2023-10-05', 'Activo', NULL, 10, 3);

-- 6. INSERTAR MODALIDAD
INSERT INTO t_modalidad (title, description) VALUES
('Presencial', 'Trabajo presencial en oficina'),
('Remoto', 'Trabajo 100% remoto'),
('Híbrido', 'Combinación de presencial y remoto');

-- 7. INSERTAR HISTORIAL LABORAL (Ejemplos)
INSERT INTO t_colaborador_puesto (fecha_inicio, fecha_fin, salario, responsabilidades, estado_puesto, colaborador_id, puesto_id, area_id, modalidad_id) VALUES
-- Carlos Araujo - Desarrollador Senior (Activo)
('2023-01-15', NULL, 5500.00, 'Desarrollo de aplicaciones web con React y Spring Boot. Mentoring de juniors.', 'Activo', 1, 1, 1, 3),

-- Joshua Vilela - Arquitecto de Software (Activo)
('2022-03-10', NULL, 7000.00, 'Diseño de arquitectura de microservicios. Revisión de código. Planificación técnica.', 'Activo', 2, 3, 1, 2),

-- Annie López - Analista RRHH (Activo)
('2022-11-05', NULL, 4000.00, 'Reclutamiento, evaluación de desempeño, gestión de nómina.', 'Activo', 6, 5, 2, 1);

-- 8. INSERTAR ASISTENCIAS (Ejemplos para hoy)
INSERT INTO t_asistencia (date, start_time, exit_time, colaborador_id) VALUES
(CURRENT_DATE, CURRENT_TIMESTAMP - INTERVAL '8 hours', CURRENT_TIMESTAMP - INTERVAL '30 minutes', 1),
(CURRENT_DATE, CURRENT_TIMESTAMP - INTERVAL '8 hours', CURRENT_TIMESTAMP - INTERVAL '30 minutes', 2),
(CURRENT_DATE, CURRENT_TIMESTAMP - INTERVAL '8 hours', CURRENT_TIMESTAMP - INTERVAL '30 minutes', 3),
(CURRENT_DATE, CURRENT_TIMESTAMP - INTERVAL '8 hours', CURRENT_TIMESTAMP - INTERVAL '30 minutes', 4),
(CURRENT_DATE, CURRENT_TIMESTAMP - INTERVAL '8 hours', CURRENT_TIMESTAMP - INTERVAL '30 minutes', 5),
(CURRENT_DATE, CURRENT_TIMESTAMP - INTERVAL '8 hours', CURRENT_TIMESTAMP - INTERVAL '30 minutes', 6),
(CURRENT_DATE, CURRENT_TIMESTAMP - INTERVAL '8 hours', CURRENT_TIMESTAMP - INTERVAL '30 minutes', 7),
(CURRENT_DATE, CURRENT_TIMESTAMP - INTERVAL '8 hours', CURRENT_TIMESTAMP - INTERVAL '30 minutes', 8);

-- 9. INSERTAR BONIFICACIONES (Ejemplos)
-- Nota: Si la tabla t_bonificacion no existe aún, omitir esta sección

-- ============================================================
-- VERIFICACIÓN DE DATOS INSERTADOS
-- ============================================================

-- Verificar usuarios
SELECT * FROM t_usuario;

-- Verificar áreas
SELECT * FROM t_area;

-- Verificar sedes
SELECT * FROM t_sede;

-- Verificar puestos
SELECT * FROM t_puesto;

-- Verificar colaboradores
SELECT c.id, c.nombre, c.apellido, c.dni, c.estado, 
       p.nombre as puesto, s.nombre_sede as sede
FROM t_colaborador c
LEFT JOIN t_puesto p ON c.puesto_id = p.id
LEFT JOIN t_sede s ON c.sede_id = s.id;

-- Verificar asistencias del día
SELECT COUNT(*) as total_asistencias_hoy FROM t_asistencia WHERE date = CURRENT_DATE;

-- ============================================================
-- NOTAS:
-- 1. Ejecutar este script después de que Hibernate cree las tablas
-- 2. Si usas spring.jpa.hibernate.ddl-auto=create-drop, 
--    los datos se perderán al reiniciar
-- 3. Para producción, cambiar a ddl-auto=validate o none
-- ============================================================
