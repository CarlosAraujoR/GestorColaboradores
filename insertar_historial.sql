-- Script para insertar datos de prueba en el historial
-- Ejecutar DESPUÉS de tener colaboradores, puestos, áreas y modalidades

-- Verificar que existen los datos necesarios
SELECT 'Colaboradores:' as tabla, COUNT(*) as total FROM t_colaborador
UNION ALL
SELECT 'Puestos:', COUNT(*) FROM t_puesto
UNION ALL
SELECT 'Áreas:', COUNT(*) FROM t_area
UNION ALL
SELECT 'Modalidades:', COUNT(*) FROM t_modalidad
UNION ALL
SELECT 'Historial:', COUNT(*) FROM t_colaborador_puesto;

-- Si no hay registros en t_colaborador_puesto, insertarlos
INSERT INTO t_colaborador_puesto (fecha_inicio, fecha_fin, salario, responsabilidades, estado_puesto, colaborador_id, puesto_id, area_id, modalidad_id) 
SELECT '2023-01-15', NULL, 5500.00, 'Desarrollo de aplicaciones web con React y Spring Boot. Mentoring de juniors.', 'Activo', 1, 1, 1, 3
WHERE NOT EXISTS (SELECT 1 FROM t_colaborador_puesto WHERE colaborador_id = 1 AND puesto_id = 1);

INSERT INTO t_colaborador_puesto (fecha_inicio, fecha_fin, salario, responsabilidades, estado_puesto, colaborador_id, puesto_id, area_id, modalidad_id) 
SELECT '2022-03-10', NULL, 7000.00, 'Diseño de arquitectura de microservicios. Revisión de código. Planificación técnica.', 'Activo', 2, 3, 1, 2
WHERE NOT EXISTS (SELECT 1 FROM t_colaborador_puesto WHERE colaborador_id = 2 AND puesto_id = 3);

INSERT INTO t_colaborador_puesto (fecha_inicio, fecha_fin, salario, responsabilidades, estado_puesto, colaborador_id, puesto_id, area_id, modalidad_id) 
SELECT '2022-11-05', NULL, 4000.00, 'Reclutamiento, evaluación de desempeño, gestión de nómina.', 'Activo', 6, 5, 2, 1
WHERE NOT EXISTS (SELECT 1 FROM t_colaborador_puesto WHERE colaborador_id = 6 AND puesto_id = 5);

-- Agregar más registros de ejemplo con historial
INSERT INTO t_colaborador_puesto (fecha_inicio, fecha_fin, salario, responsabilidades, estado_puesto, colaborador_id, puesto_id, area_id, modalidad_id) 
SELECT '2021-01-10', '2023-01-14', 4500.00, 'Desarrollo de aplicaciones web básicas.', 'Cesado', 1, 2, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM t_colaborador_puesto WHERE colaborador_id = 1 AND puesto_id = 2 AND fecha_inicio = '2021-01-10');

INSERT INTO t_colaborador_puesto (fecha_inicio, fecha_fin, salario, responsabilidades, estado_puesto, colaborador_id, puesto_id, area_id, modalidad_id) 
SELECT '2020-06-15', '2022-03-09', 6000.00, 'Desarrollo senior de aplicaciones.', 'Cesado', 2, 1, 1, 1
WHERE NOT EXISTS (SELECT 1 FROM t_colaborador_puesto WHERE colaborador_id = 2 AND puesto_id = 1 AND fecha_inicio = '2020-06-15');

-- Verificar los datos insertados
SELECT 
    cp.id,
    c.nombre,
    c.apellido,
    p.nombre as puesto,
    a.nombre as area,
    m.title as modalidad,
    cp.fecha_inicio,
    cp.fecha_fin,
    cp.salario,
    cp.estado_puesto
FROM t_colaborador_puesto cp
LEFT JOIN t_colaborador c ON cp.colaborador_id = c.id
LEFT JOIN t_puesto p ON cp.puesto_id = p.id
LEFT JOIN t_area a ON cp.area_id = a.id
LEFT JOIN t_modalidad m ON cp.modalidad_id = m.id
ORDER BY cp.fecha_inicio DESC;
