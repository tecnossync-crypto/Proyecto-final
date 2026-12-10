# Sistema de Gestión de Productos de Almacén

Proyecto final. Aplicación de escritorio en Java (Swing) con conexión a MySQL.

## Funciones
- Login con usuario y contraseña
- Registro de usuarios
- Gestión de usuarios (listar, crear, actualizar, eliminar)
- Gestión de productos (listar, crear, editar, eliminar)

## Estructura
- `conexion` - conexión a la base de datos (Singleton)
- `modelo` - clases Entidad, Persona, Usuario y Producto
- `dao` - consultas SQL (patrón DAO)
- `vista` - ventanas de Swing
- `principal` - clase Main

## Cómo ejecutarlo
La guía de instalación completa, paso a paso, está en [DOCUMENTACION.md](DOCUMENTACION.md#9-guía-de-instalación) (sección 9) y en `Documentacion.docx`. Resumen:

1. Importar el proyecto en Eclipse (File > Import > Existing Projects into Workspace).
2. Copiar el driver de MySQL en la carpeta `lib` con el nombre `mysql-connector-j.jar`.
3. Ejecutar `principal/Main.java`.

## Base de datos
En `conexion/ConexionBD.java` se elige la base con `usarBaseLocal`:
- `false`: base remota del profesor.
- `true`: base local. Se crea ejecutando `base_de_datos.sql` en MySQL o MariaDB.
