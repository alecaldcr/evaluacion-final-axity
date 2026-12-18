
BEGIN;

INSERT INTO categoria_vehiculo (nombre) VALUES
    ('Económico'), ('Sedán'), ('SUV');

INSERT INTO empleado (
    numero_empleado,
    nombre_completo,
    fecha_nacimiento,
    telefono,
    usuario,
    contrasenia
) VALUES
    ('EMP001', 'Laura Martínez Ruiz', '1992-03-14', '5512345678', 'lmartinez', '$2a$10$ub7PepPEEMsYs.Rl0SevDOG5/uSKsTLsBihIqnqqPZ1eOg5RdcZ0C'),
    ('EMP002', 'Carlos Hernández Soto', '1988-11-02', '5587654321', 'chernandez', '$2a$10$gsDD0yPL8srH4fKf7I1WmeFzz8lRjiUhybQLrjujAgT/Xt4QbD.wi'),
    ('EMP003', 'Administrador del sistema', '1990-01-01', '5500000000', 'admin', '$2a$10$m86LjBY5E/UQOP8ixR.x6egt7IyvIe1Z2QAM5xFgjQOT0EOJVG2PO');

INSERT INTO cliente (nombre, fecha_nacimiento, telefono) VALUES
    ('Ana López García', '1995-07-21', '5511112222'),
    ('Miguel Torres Díaz', '1990-01-30', '5533334444');

INSERT INTO vehiculo (marca, modelo, id_categoria) VALUES
    ('Chevrolet', 'Aveo', (SELECT id FROM categoria_vehiculo WHERE nombre = 'Económico')),
    ('Nissan', 'Sentra', (SELECT id FROM categoria_vehiculo WHERE nombre = 'Sedán')),
    ('Mazda', 'CX-5', (SELECT id FROM categoria_vehiculo WHERE nombre = 'SUV'));

COMMIT;
