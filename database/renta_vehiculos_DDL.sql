-- Base de Datos Sistema de Renta de Vehículos
-- Ejecutar en una base vacía: psql -v ON_ERROR_STOP=1 -d renta_vehiculos -f renta_vehiculos.sql

BEGIN;

CREATE EXTENSION IF NOT EXISTS btree_gist;  -- para impedir rentas traslapadas

CREATE TABLE cliente (
    id               INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre           VARCHAR(150) NOT NULL,
    fecha_nacimiento DATE         NOT NULL,
    telefono         VARCHAR(15)  NOT NULL
);

CREATE TABLE empleado (
    id               INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    numero_empleado  VARCHAR(20)  NOT NULL UNIQUE,
    nombre_completo  VARCHAR(150) NOT NULL,
    fecha_nacimiento DATE         NOT NULL,
    telefono         VARCHAR(15)  NOT NULL,
    usuario          VARCHAR(50)  NOT NULL UNIQUE,
    contrasenia      VARCHAR(100) NOT NULL
);

CREATE TABLE categoria_vehiculo (
    id     INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    nombre VARCHAR(30) NOT NULL UNIQUE
);

CREATE TABLE vehiculo (
    id           INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    marca        VARCHAR(50) NOT NULL,
    modelo       VARCHAR(50) NOT NULL,
    id_categoria INTEGER     NOT NULL REFERENCES categoria_vehiculo (id)
);

CREATE TABLE renta (
    id               INTEGER GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    id_cliente       INTEGER       NOT NULL REFERENCES cliente (id),
    id_vehiculo      INTEGER       NOT NULL REFERENCES vehiculo (id),
    id_empleado      INTEGER       NOT NULL REFERENCES empleado (id),
    fecha_inicio     DATE          NOT NULL,
    fecha_devolucion DATE,                    -- NULL mientras no se devuelva
    tarifa           NUMERIC(10,2) CHECK (tarifa > 0),  -- total de los días rentados
    estado           VARCHAR(10)   NOT NULL DEFAULT 'ACTIVA'
                     CHECK (estado IN ('ACTIVA', 'FINALIZADA')),
    CONSTRAINT ck_renta_fechas
        CHECK (fecha_devolucion >= fecha_inicio),
    -- ACTIVA: sin fecha de devolución. FINALIZADA: con fecha de devolución
    CONSTRAINT ck_renta_estado_devolucion
        CHECK ((estado = 'ACTIVA') = (fecha_devolucion IS NULL)),
    CONSTRAINT ck_renta_tarifa
        CHECK (estado = 'ACTIVA' OR tarifa IS NOT NULL),
    -- Un vehículo no puede tener dos rentas en periodos que se crucen
    CONSTRAINT ex_renta_vehiculo_periodo
        EXCLUDE USING gist (
            id_vehiculo WITH =,
            daterange(fecha_inicio, fecha_devolucion, '[]') WITH &&
        )
);