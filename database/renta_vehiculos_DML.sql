INSERT INTO categoria_vehiculo (nombre) VALUES
    ('Económico'), ('Sedán'), ('SUV');

INSERT INTO empleado (numero_empleado, nombre_completo, fecha_nacimiento, telefono, usuario, contrasenia) VALUES
    ('EMP001', 'Laura Martínez Ruiz',   '1992-03-14', '5512345678', 'lmartinez', 'PENDIENTE_BCRYPT'),
    ('EMP002', 'Carlos Hernández Soto', '1988-11-02', '5587654321', 'chernandez', 'PENDIENTE_BCRYPT');

INSERT INTO cliente (nombre, fecha_nacimiento, telefono) VALUES
    ('Ana López García',   '1995-07-21', '5511112222'),
    ('Miguel Torres Díaz', '1990-01-30', '5533334444');

INSERT INTO vehiculo (marca, modelo, id_categoria) VALUES
    ('Chevrolet', 'Aveo',   (SELECT id FROM categoria_vehiculo WHERE nombre = 'Económico')),
    ('Nissan',    'Sentra', (SELECT id FROM categoria_vehiculo WHERE nombre = 'Sedán')),
    ('Mazda',     'CX-5',   (SELECT id FROM categoria_vehiculo WHERE nombre = 'SUV'));

COMMIT;
