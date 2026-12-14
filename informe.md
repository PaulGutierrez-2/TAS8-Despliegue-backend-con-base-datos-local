# Informe de práctica - Semana 8

## 1. Título

**Despliegue de un backend con PostgreSQL usando Docker Compose**

Estado de la práctica: **parcial**.

## 2. Tiempo de duración

50 minutos.

## 3. Fundamentos

### 3.1 Contenedores Docker

Docker permite ejecutar la aplicación y sus servicios en contenedores separados.

### 3.2 Docker Compose

Docker Compose permite iniciar el backend, PostgreSQL y pgAdmin con una configuración común.

### 3.3 Nginx

Nginx no se configuró en esta práctica. El backend se puede consultar directamente desde el navegador.

### 3.4 Variables de entorno

Las variables permiten configurar las credenciales de PostgreSQL y pgAdmin sin escribirlas dentro del código.

### 3.5 Bases de datos en contenedores

PostgreSQL guarda los datos en un volumen para que se conserven al reiniciar los contenedores. pgAdmin permite administrar la base de datos desde el navegador.

## 4. Conocimientos previos

- Uso básico de la terminal.
- Conceptos básicos de backend y bases de datos.
- Manejo básico de Docker y archivos de configuración.

## 5. Objetivos a alcanzar

- Levantar PostgreSQL, pgAdmin y el backend en un entorno local.
- Mantener los datos de la base de datos mediante un volumen.
- Conectar el backend con PostgreSQL.
- Implementar las operaciones básicas para administrar usuarios.
- Usar un Dockerfile multi-stage para construir la imagen del backend.

## 6. Equipo necesario

- Docker Desktop.
- Editor de código.
- Navegador web.

## 7. Material de apoyo

- [Documentación de Docker](https://docs.docker.com/).
- [Documentación de PostgreSQL](https://www.postgresql.org/docs/).
- [Documentación de pgAdmin](https://www.pgadmin.org/docs/).

## 8. Procedimiento

### Paso 1: Configurar las variables

El proyecto incluye un archivo `.env` local y una plantilla `.env.example` con las variables necesarias para PostgreSQL y pgAdmin. El archivo local no se comparte como parte del control de versiones.

### Paso 2: Levantar los servicios

Desde la carpeta `tendencias-mar22-security`, ejecutar:

```powershell
docker compose up -d --build
```

### Paso 3: Probar el backend

- `http://localhost:8080/` muestra las rutas disponibles.
- `http://localhost:8080/users` muestra la lista de usuarios.
- El backend permite consultar, crear, actualizar y eliminar usuarios.

Las operaciones CRUD se probaron con PostgreSQL.

### Paso 4: Abrir pgAdmin

Ingresar a `http://localhost:5050`. Para ver la base de datos, se debe registrar PostgreSQL en pgAdmin usando el nombre de servicio `postgres` y las credenciales configuradas.

![Pantalla de inicio de sesión de pgAdmin](img/Screenshot6.png)

La captura muestra el acceso a pgAdmin; no demuestra que el servidor PostgreSQL ya esté registrado.

### Paso 5: Construir la imagen

El Dockerfile utiliza dos etapas: una prepara la aplicación y otra la ejecuta. Así, la imagen final no necesita incluir todas las herramientas usadas durante la preparación.

## 9. Resultados esperados

| Requisito | Resultado |
|---|---|
| PostgreSQL y pgAdmin en Docker Compose | Configurados. |
| Volúmenes y red para los servicios | Configurados. |
| Backend conectado a PostgreSQL | Probado localmente. |
| Operaciones CRUD de usuarios | Implementadas y probadas. |
| Construcción multi-stage | Aplicada en el Dockerfile. |
| Conexión registrada desde pgAdmin | Pendiente de demostrar. |
| Audio de reflexión de 60 segundos o más | Se adjuntará por separado. |

## 10. Bibliografía

- Docker. (s. f.). [Documentación de Docker](https://docs.docker.com/).
- PostgreSQL. (s. f.). [Documentación de PostgreSQL](https://www.postgresql.org/docs/).
- pgAdmin. (s. f.). [Documentación de pgAdmin](https://www.pgadmin.org/docs/).
