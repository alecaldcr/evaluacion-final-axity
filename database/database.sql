-- =========================================
-- CREACION DEL USUARIO Y BASE DE DATOS
-- Ejecutar como usuario administrador
-- =========================================

DROP DATABASE IF EXISTS vehicle_rental;

CREATE USER vehicle_app
WITH PASSWORD 'VehicleApp_2026';

CREATE DATABASE vehicle_rental WITH OWNER = vehicle_app;