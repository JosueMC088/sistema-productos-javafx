## Funcion Principal del proyecto

Este es un proyecto de laboratorio personal diseñado para dominar la arquitectura de software MVC + DAO, utilizando Java como lenguaje principal.
El sistema implementa el registro de productos y el control de accesos, respaldado por una base de datos en Docker y un manejo de excepciones personalizadas.

Características principales:

- Gestión de Productos: Captura, modificación y eliminación (CRUD) de inventario.

- Control de Usuarios (RBAC): Sistema de login con validación mediante JavaFX.

- Seguridad Proactiva: Bloqueo automático de cuentas tras ingresar contraseñas incorrectas.

- Privilegios de Administrador: Capacidad exclusiva para agregar nuevos usuarios y desbloquear cuentas comprometidas.

## 📸 Capturas de Pantalla del Sistema

### 1. Banner Principal

<p align="center">
  <img src="src/main/resources/img/Banners.png" width="600" alt="Banner Principal">
</p>

### 2. Pantalla de Login

<p align="center">
  <img src="src/main/resources/img/Loggin.png" width="500" alt="Pantalla de Login">
</p>

### 3. Vista de Administrador

<p align="center">
  <img src="src/main/resources/img/vista_administrador.png" width="500" alt="Vista Administrador">
</p>

### 4. Vista de Usuario General

<p align="center">
  <img src="src/main/resources/img/vista_usuario_general.png" width="500" alt="Vista Usuario General">
</p>

Las tablas usada en esta BD de prueba es:

-- public.usuarios definition

-- Drop table

-- DROP TABLE public.usuarios;

CREATE TABLE public.usuarios (
id serial4 NOT NULL,
nombre varchar(50) NOT NULL,
"password" varchar(50) NOT NULL,
"admin" bool DEFAULT false NULL,
intentos int4 DEFAULT 0 NULL,
bloqueado bool DEFAULT false NULL,
CONSTRAINT usuarios_pkey PRIMARY KEY (id),
CONSTRAINT usuarios_username_key UNIQUE (nombre)
);

-- public.productos definition

-- Drop table

-- DROP TABLE public.productos;

CREATE TABLE public.productos (
id serial4 NOT NULL,
nombre varchar(100) NOT NULL,
precio numeric(6, 2) NOT NULL,
cantidad int4 NOT NULL,
usuario_id int4 NOT NULL,
CONSTRAINT productos_pkey PRIMARY KEY (id),
CONSTRAINT fk_productos_usuario FOREIGN KEY (usuario_id) REFERENCES public.usuarios(id)
);
