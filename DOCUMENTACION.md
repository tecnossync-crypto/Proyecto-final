# Documentación del Sistema de Gestión de Productos de Almacén

Este documento explica qué hace el sistema, cómo está organizado el código, qué diagramas lo describen y cómo se aplicaron la programación orientada a objetos y los patrones de diseño.

## Contenido

1. [Descripción general](#1-descripción-general)
2. [Tecnologías usadas](#2-tecnologías-usadas)
3. [Estructura del proyecto](#3-estructura-del-proyecto)
4. [Diagramas](#4-diagramas)
5. [Explicación de cada archivo](#5-explicación-de-cada-archivo)
6. [Programación orientada a objetos](#6-programación-orientada-a-objetos)
7. [Patrones de diseño](#7-patrones-de-diseño)
8. [Validaciones implementadas](#8-validaciones-implementadas)
9. [Guía de instalación](#9-guía-de-instalación)

---

## 1. Descripción general

Es una aplicación de escritorio para administrar un almacén. Tiene dos módulos:

- **Gestión de usuarios:** inicio de sesión, registro, y una lista de usuarios donde se pueden crear, actualizar y eliminar.
- **Gestión de productos:** un CRUD (crear, leer, actualizar y eliminar) de los productos del almacén, con nombre, marca, categoría, precio y cantidad disponible.

Los datos se guardan en una base de datos MySQL.

## 2. Tecnologías usadas

| Tecnología | Para qué se usó |
|---|---|
| Java 21 | Lenguaje del proyecto |
| Swing / AWT | Ventanas, botones, tablas y dibujo de iconos |
| JDBC + MySQL Connector/J | Conexión y consultas a la base de datos |
| MySQL / MariaDB | Base de datos (remota del profesor o local) |
| Eclipse | Entorno de desarrollo |

## 3. Estructura del proyecto

```
SistemaAlmacen/
├── src/
│   ├── principal/
│   │   └── Main.java               -> punto de entrada del programa
│   ├── conexion/
│   │   └── ConexionBD.java         -> conexión a MySQL (Singleton)
│   ├── modelo/
│   │   ├── Entidad.java            -> clase abstracta base
│   │   ├── Persona.java            -> clase abstracta con datos personales
│   │   ├── Usuario.java            -> usuario del sistema
│   │   └── Producto.java           -> producto del almacén
│   ├── dao/
│   │   ├── Dao.java                -> interfaz del CRUD (patrón DAO)
│   │   ├── UsuarioDAO.java         -> SQL de la tabla usuarios
│   │   └── ProductoDAO.java        -> SQL de la tabla productos
│   └── vista/
│       ├── Estilo.java             -> colores, fuentes y botones comunes
│       ├── IconoUsuario.java       -> icono de persona dibujado
│       ├── IconoProducto.java      -> icono de caja dibujado
│       ├── VentanaLogin.java       -> pantalla de login
│       ├── VentanaRegistro.java    -> registro y edición de usuarios
│       ├── VentanaPrincipal.java   -> menú con Usuarios y Productos
│       ├── VentanaUsuarios.java    -> lista de usuarios
│       ├── VentanaProductos.java   -> lista de productos
│       └── FormularioProducto.java -> ventana emergente del producto
├── lib/
│   └── mysql-connector-j.jar       -> driver de MySQL
├── base_de_datos.sql               -> script para crear la base local
├── README.md
└── DOCUMENTACION.md
```

El código está dividido en **capas**: cada paquete tiene una sola responsabilidad.

| Capa | Paquete | Responsabilidad |
|---|---|---|
| Presentación | `vista` | Mostrar ventanas y reaccionar a los clics |
| Acceso a datos | `dao` | Ejecutar el SQL |
| Modelo | `modelo` | Representar los datos como objetos |
| Infraestructura | `conexion` | Abrir la conexión a la base de datos |

---

## 4. Diagramas

> Los diagramas están hechos con Mermaid, así que GitHub los muestra como imagen directamente.

### 4.1 Diagrama de arquitectura (capas)

Muestra cómo se comunican las capas. Las ventanas nunca hablan directo con la base de datos: siempre pasan por los DAO.

```mermaid
flowchart TD
    V["vista<br/>(ventanas Swing)"] --> D["dao<br/>(UsuarioDAO, ProductoDAO)"]
    V --> M["modelo<br/>(Usuario, Producto)"]
    D --> M
    D --> C["conexion<br/>(ConexionBD - Singleton)"]
    C --> BD[("Base de datos MySQL")]
```

### 4.2 Diagrama de clases UML (modelo y DAO)

Muestra la herencia (flechas con triángulo), la implementación de interfaces (línea punteada) y los atributos y métodos de cada clase. El símbolo `-` significa privado y `+` público.

```mermaid
classDiagram
    class Entidad {
        <<abstract>>
        -int id
        +getId() int
        +setId(int id)
        +getDescripcion()* String
    }
    class Persona {
        <<abstract>>
        -String nombre
        -String apellido
        -String telefono
        -String email
        +getNombreCompleto() String
    }
    class Usuario {
        -String userName
        -String password
        +getDescripcion() String
    }
    class Producto {
        -String nombre
        -String marca
        -String categoria
        -int precio
        -int cantidad
        +getDescripcion() String
    }
    class Dao~T~ {
        <<interface>>
        +listar() List~T~
        +insertar(T objeto) boolean
        +actualizar(T objeto) boolean
        +eliminar(int id) boolean
    }
    class UsuarioDAO {
        +login(String user, String pass) Usuario
        +existeUserName(String user, int idIgnorar) boolean
    }
    class ProductoDAO
    class ConexionBD {
        <<Singleton>>
        -ConexionBD instancia$
        -Connection conexion
        -ConexionBD()
        +getInstancia()$ ConexionBD
        +getConexion() Connection
    }

    Entidad <|-- Persona
    Persona <|-- Usuario
    Entidad <|-- Producto
    Dao <|.. UsuarioDAO
    Dao <|.. ProductoDAO
    UsuarioDAO ..> Usuario : usa
    ProductoDAO ..> Producto : usa
    UsuarioDAO ..> ConexionBD : usa
    ProductoDAO ..> ConexionBD : usa
```

### 4.3 Diagrama de clases de la vista

Todas las ventanas heredan de clases de Swing. Los iconos implementan la interfaz `Icon`.

```mermaid
classDiagram
    class JFrame
    class JDialog
    class Icon {
        <<interface>>
        +paintIcon()
        +getIconWidth() int
        +getIconHeight() int
    }
    JFrame <|-- VentanaLogin
    JFrame <|-- VentanaPrincipal
    JFrame <|-- VentanaUsuarios
    JFrame <|-- VentanaProductos
    JDialog <|-- VentanaRegistro
    JDialog <|-- FormularioProducto
    Icon <|.. IconoUsuario
    Icon <|.. IconoProducto
    VentanaPrincipal ..> IconoUsuario
    VentanaPrincipal ..> IconoProducto
```

### 4.4 Diagrama entidad-relación (base de datos)

Las dos tablas que usa el sistema. No tienen relación entre sí.

```mermaid
erDiagram
    USUARIOS {
        int idUser PK
        varchar UserName
        varchar Nombre
        varchar Apellido
        varchar Telefono
        varchar Email
        varchar Password
    }
    PRODUCTOS {
        int idProducto PK
        varchar NombreProducto
        varchar MarcaProducto
        varchar CategoriaProducto
        int PrecioProducto
        int StockProducto
    }
```

### 4.5 Diagrama de navegación entre ventanas

Cómo se pasa de una pantalla a otra.

```mermaid
flowchart LR
    L[Login] -- "Registrarse" --> R[Registro]
    R -- "Registrar" --> L
    L -- "Entrar (datos correctos)" --> P[Menú principal]
    P -- "Usuarios" --> U[Gestión de usuarios]
    P -- "Productos" --> PR[Gestión de productos]
    U -- "Nuevo / Actualizar" --> FU[Formulario de usuario]
    FU -- "Guardar" --> U
    PR -- "Nuevo / clic en fila" --> FP[Formulario de producto]
    FP -- "Guardar / Eliminar" --> PR
    U -- "Volver" --> P
    PR -- "Volver" --> P
    P -- "Cerrar sesión" --> L
```

### 4.6 Diagrama de secuencia: inicio de sesión

Paso a paso de lo que ocurre al pulsar **Entrar**.

```mermaid
sequenceDiagram
    actor Usuario
    participant VL as VentanaLogin
    participant DAO as UsuarioDAO
    participant C as ConexionBD
    participant BD as Base de datos

    Usuario->>VL: escribe usuario y contraseña, pulsa Entrar
    alt algún campo vacío
        VL-->>Usuario: "Debe ingresar su usuario y contraseña..."
    else campos llenos
        VL->>DAO: login(usuario, clave)
        DAO->>C: getInstancia().getConexion()
        C-->>DAO: Connection
        DAO->>BD: SELECT * FROM usuarios WHERE UserName=? AND Password=?
        BD-->>DAO: fila o nada
        alt usuario encontrado
            DAO-->>VL: objeto Usuario
            VL->>VL: dispose() (cierra el login)
            VL-->>Usuario: abre VentanaPrincipal
        else no encontrado
            DAO-->>VL: null
            VL-->>Usuario: "Usuario o contraseña incorrectos"
        end
    end
```

### 4.7 Diagrama de secuencia: editar un producto

Muestra cómo la lista se actualiza sola al cerrar el formulario.

```mermaid
sequenceDiagram
    actor Usuario
    participant VP as VentanaProductos
    participant FP as FormularioProducto
    participant DAO as ProductoDAO

    Usuario->>VP: clic en una fila de la tabla
    VP->>FP: new FormularioProducto(producto) y setVisible(true)
    Note over VP: el formulario es modal,<br/>VentanaProductos espera aquí
    Usuario->>FP: cambia datos y pulsa Guardar
    FP->>DAO: actualizar(producto)
    DAO-->>FP: true
    FP->>FP: dispose() (se cierra)
    VP->>VP: isHuboCambios() es true, entonces cargarTabla()
    VP->>DAO: listar()
    DAO-->>VP: lista actualizada
    VP-->>Usuario: tabla con los cambios
```

---

## 5. Explicación de cada archivo

### Paquete `principal`

#### `Main.java`
Es el punto de entrada. Abre la ventana de login usando `SwingUtilities.invokeLater`, que es la forma correcta de crear ventanas en Swing: así se crean en el hilo de eventos de la interfaz.

### Paquete `conexion`

#### `ConexionBD.java`
Se encarga de conectarse a MySQL.

- Guarda dos configuraciones: la **base remota** del profesor y una **base local**. El atributo `usarBaseLocal` decide cuál se usa.
- Aplica el patrón **Singleton** (ver sección 7): el constructor es privado y solo existe un objeto, que se obtiene con `ConexionBD.getInstancia()`.
- `getConexion()` abre la conexión con `DriverManager.getConnection(url, usuario, clave)`. Si la conexión se cerró o se cayó, la abre de nuevo.
- La URL remota lleva `?sslMode=REQUIRED` porque ese servidor exige conexión cifrada.

### Paquete `modelo`

Son las clases que representan los datos. No saben nada de ventanas ni de SQL.

#### `Entidad.java`
Clase **abstracta** que es la base de todo registro de la base de datos.
- Atributo privado `id` con su `getId()` y `setId()`.
- Método abstracto `getDescripcion()`: no tiene código aquí, cada clase hija lo implementa.

#### `Persona.java`
Clase **abstracta** que hereda de `Entidad`. Agrega `nombre`, `apellido`, `telefono` y `email`, con sus getters y setters, y el método `getNombreCompleto()`.

#### `Usuario.java`
Hereda de `Persona`, así que ya tiene id, nombre, apellido, teléfono y email. Solo agrega `userName` y `password`. Tiene dos constructores: uno vacío y otro con todos los datos. Implementa `getDescripcion()` y devuelve, por ejemplo, *"el usuario ana01 (Ana López)"*.

#### `Producto.java`
Hereda de `Entidad`. Tiene `nombre`, `marca`, `categoria`, `precio` y `cantidad`. Su `getDescripcion()` devuelve, por ejemplo, *"el producto Arroz (La Garza)"*.

### Paquete `dao`

Aquí está todo el SQL del proyecto (patrón **DAO**, ver sección 7).

#### `Dao.java`
Interfaz genérica `Dao<T>` con las cuatro operaciones del CRUD: `listar()`, `insertar()`, `actualizar()` y `eliminar()`. La `T` se reemplaza por `Usuario` o por `Producto`.

#### `UsuarioDAO.java`
Implementa `Dao<Usuario>` para la tabla `usuarios`.
- `leerUsuario(ResultSet)`: convierte una fila de la base de datos en un objeto `Usuario`.
- `login(userName, password)`: busca un usuario con ese nombre y esa contraseña. Si existe lo devuelve; si no, devuelve `null`.
- `existeUserName(userName, idIgnorar)`: revisa si el nombre de usuario ya está ocupado. El `idIgnorar` sirve para que, al editar un usuario, no se compare consigo mismo.
- `listar`, `insertar`, `actualizar` y `eliminar`: las operaciones del CRUD.

Detalles técnicos:
- Se usa `PreparedStatement` con `?` en lugar de unir texto al SQL. Esto evita la **inyección SQL** y problemas con nombres que llevan comillas.
- Se usa `try (...)` (*try-with-resources*), que cierra solo el `PreparedStatement` y el `ResultSet` al terminar.
- Si ocurre un error de base de datos, se muestra un mensaje en pantalla.

#### `ProductoDAO.java`
Igual que `UsuarioDAO`, pero para la tabla `productos`, con sus columnas `NombreProducto`, `MarcaProducto`, `CategoriaProducto`, `PrecioProducto` y `StockProducto`.

### Paquete `vista`

Todas las pantallas. Se usó **posicionamiento absoluto** (`setLayout(null)` y `setBounds`) para que el diseño sea igual al de los mockups del enunciado.

#### `Estilo.java`
Guarda los colores (los azules del mockup) y las fuentes como constantes `static final`. Sus métodos `boton()`, `titulo()`, `etiqueta()` y `tabla()` crean componentes ya estilizados, para que todas las ventanas se vean iguales sin repetir código.

#### `IconoUsuario.java` e `IconoProducto.java`
Dibujan los iconos de los botones del menú (una persona y una caja) con `Graphics2D`: círculos, arcos y líneas. Así no hace falta incluir imágenes en el proyecto. Las dos clases implementan la interfaz `Icon` de Swing.

#### `VentanaLogin.java`
Pantalla de inicio de sesión.
- `JTextField` para el usuario y `JPasswordField` para la contraseña, que oculta lo que se escribe.
- Botón **Entrar**: llama a `iniciarSesion()`, que valida los campos, consulta `usuarioDAO.login()` y, si los datos son correctos, cierra el login con `dispose()` y abre `VentanaPrincipal`.
- Botón **Registrarse**: abre `VentanaRegistro`.
- `getRootPane().setDefaultButton(...)` permite entrar con la tecla Enter.

#### `VentanaRegistro.java`
Formulario de usuario. Se usa en tres lugares:
1. **Registrarse** desde el login.
2. **Nuevo** desde la gestión de usuarios.
3. **Actualizar** desde la gestión de usuarios: en este caso recibe el usuario y rellena los campos.

Es un `JDialog` **modal**: bloquea la ventana de atrás hasta que se cierra. Su método `guardar()`:
1. Recorre los campos junto a sus nombres (dos arreglos paralelos) y, si uno está vacío, dice exactamente cuál falta.
2. Compara la contraseña con la confirmación.
3. Revisa que el nombre de usuario no esté repetido.
4. Inserta o actualiza según el caso y cierra la ventana.

`isGuardado()` le avisa a la ventana que lo abrió si hubo cambios y hay que recargar la lista.

#### `VentanaPrincipal.java`
Menú principal.
- Muestra "Bienvenido, *nombre*".
- Dos botones grandes con icono arriba y texto abajo: **Usuarios** y **Productos**.
- Al abrir una gestión, el menú se oculta (`setVisible(false)`) y se pasa a sí mismo a la nueva ventana para que el botón **Volver** lo pueda mostrar otra vez.
- **Cerrar sesión** pide confirmación, cierra el menú y abre el login.
- `setUsuarioActual()` actualiza el saludo si el usuario edita sus propios datos.

#### `VentanaUsuarios.java`
Lista de usuarios registrados con los botones **Nuevo**, **Actualizar**, **Eliminar** y **Volver**.
- `JTable` con un `DefaultTableModel` en el que `isCellEditable` devuelve `false`, para que no se escriba directo en la tabla.
- `listaUsuarios` guarda los objetos en el mismo orden que las filas: la fila 2 de la tabla es `listaUsuarios.get(2)`.
- `cargarTabla()` vacía la tabla y la vuelve a llenar desde la base de datos. Se llama después de cada cambio; por eso la lista se actualiza sola.
- No permite eliminar al usuario que inició sesión.
- Cerrar con la X hace lo mismo que **Volver**.

#### `VentanaProductos.java`
Lista de productos con todos sus datos y los botones **Nuevo** y **Volver**.
- Un `MouseListener` en la tabla detecta el clic en una fila y abre `FormularioProducto` con ese producto.
- Como el formulario es modal, el código que va después de `form.setVisible(true)` solo se ejecuta cuando el formulario se cierra. Ahí se recarga la tabla si hubo cambios.

#### `FormularioProducto.java`
Ventana emergente del producto.
- **Producto nuevo:** solo muestra **Guardar**.
- **Producto existente:** muestra sus datos y los botones **Guardar** y **Eliminar**.
- Valida que no haya campos vacíos y que precio y cantidad sean números enteros no negativos (`Integer.parseInt` dentro de `try/catch`).
- Al guardar o eliminar, se cierra con `dispose()`.

### Otros archivos

#### `base_de_datos.sql`
Crea la base `almacenitlafinal`, las tablas `usuarios` y `productos` con la misma estructura de la base remota, y un usuario `almacen` que solo puede conectarse desde la misma PC.

#### `.project` y `.classpath`
Archivos de Eclipse. Permiten importar el proyecto directamente e indican que el driver está en `lib/mysql-connector-j.jar`.

---

## 6. Programación orientada a objetos

| Pilar | Dónde se aplica | Explicación |
|---|---|---|
| **Abstracción** | `Entidad`, `Persona`, `Dao<T>` | `Entidad` y `Persona` son abstractas: representan una idea general y no se pueden instanciar. `Dao<T>` es una interfaz que define qué hace un DAO sin decir cómo. |
| **Encapsulamiento** | Todas las clases del modelo y `ConexionBD` | Los atributos son `private` y se accede a ellos con getters y setters. Los datos de conexión no se ven desde afuera de `ConexionBD`. |
| **Herencia** | `Usuario → Persona → Entidad`, `Producto → Entidad`, ventanas `→ JFrame / JDialog` | `Usuario` recibe id, nombre, apellido, teléfono y email sin repetir código. Las ventanas heredan todo el comportamiento de Swing. |
| **Polimorfismo** | `getDescripcion()`, `Dao<T>`, `Icon` | `getDescripcion()` se llama igual en `Usuario` y en `Producto`, pero cada uno devuelve un texto distinto. Se usa en los mensajes de confirmación al eliminar. `UsuarioDAO` y `ProductoDAO` implementan la misma interfaz. Los dos iconos implementan `Icon` y el `JButton` los dibuja sin saber cuál es. |

Cada uno de estos puntos está marcado en el código con un comentario (`ABSTRACCION`, `ENCAPSULAMIENTO`, `HERENCIA`, `POLIMORFISMO`).

## 7. Patrones de diseño

### Singleton: `conexion/ConexionBD.java`
**Problema que resuelve:** no abrir una conexión nueva a la base de datos cada vez que se hace una consulta.

**Cómo se aplicó:**
- El constructor es `private`, así que nadie puede hacer `new ConexionBD()`.
- Hay un atributo `static` llamado `instancia` que guarda el único objeto.
- `getInstancia()` crea el objeto la primera vez y después siempre devuelve el mismo.

```java
public static ConexionBD getInstancia() {
    if (instancia == null) {
        instancia = new ConexionBD();
    }
    return instancia;
}
```

### DAO (Data Access Object): paquete `dao`
**Problema que resuelve:** separar el SQL de las ventanas. Si mañana cambia la base de datos, solo se modifican los DAO y las ventanas quedan igual.

**Cómo se aplicó:**
- La interfaz `Dao<T>` define las operaciones del CRUD.
- `UsuarioDAO` y `ProductoDAO` la implementan con el SQL de su tabla.
- Las ventanas solo llaman métodos como `productoDAO.listar()` o `usuarioDAO.login(...)`; nunca escriben SQL.

Los dos patrones están comentados en el código, en las clases donde se usan.

## 8. Validaciones implementadas

| Pantalla | Validación | Mensaje |
|---|---|---|
| Login | Usuario o contraseña vacíos | "Debe ingresar su usuario y contraseña, si no está registrado debe registrarse" |
| Login | Datos que no existen | "Usuario o contraseña incorrectos" |
| Registro | Campo vacío | "Falta llenar el campo: *nombre del campo*" |
| Registro | Contraseñas distintas | "La contraseña y la confirmación no coinciden" |
| Registro | Nombre de usuario repetido | "Ese nombre de usuario ya existe, elija otro" |
| Usuarios | Actualizar o eliminar sin seleccionar | "Seleccione un usuario de la lista" |
| Usuarios | Eliminar el usuario de la sesión | "No puede eliminar el usuario con el que inició sesión" |
| Usuarios y productos | Eliminar | Pide confirmación antes de borrar |
| Producto | Campo vacío | "Todos los campos son obligatorios" |
| Producto | Precio o cantidad con letras | "El precio y la cantidad deben ser números enteros" |
| Producto | Precio o cantidad negativos | "El precio y la cantidad no pueden ser negativos" |

## 9. Guía de instalación

Pasos para ejecutar el proyecto en una computadora nueva. Están pensados para Windows.

### 9.1 Qué se necesita

| Programa | Versión | Dónde se descarga | ¿Obligatorio? |
|---|---|---|---|
| Java JDK | 17 o superior | adoptium.net o microsoft.com/openjdk | Sí |
| Eclipse IDE for Java Developers | Cualquiera reciente | eclipse.org/downloads | Sí |
| MySQL Community Server **o** MariaDB | MySQL 8 o MariaDB 10 en adelante | dev.mysql.com/downloads o mariadb.org | Solo si se usa la base local |
| MySQL Workbench | Cualquiera reciente | dev.mysql.com/downloads/workbench | No, pero facilita crear la base |

El driver de MySQL **no hay que descargarlo**: ya viene en `lib/mysql-connector-j.jar`.

### 9.2 Descargar el proyecto

Cualquiera de estas dos formas:

- **Sin Git:** entrar a https://github.com/tecnossync-crypto/Proyecto-final, pulsar el botón verde **Code > Download ZIP** y descomprimirlo.
- **Con Git:**
  ```
  git clone https://github.com/tecnossync-crypto/Proyecto-final.git
  ```

### 9.3 Instalar Java

1. Descargar el instalador del JDK para Windows (archivo `.msi`) e instalarlo con las opciones por defecto.
2. Para comprobarlo, abrir una terminal (PowerShell o Símbolo del sistema) y escribir:
   ```
   java -version
   ```
   Debe mostrar la versión 17 o superior.

### 9.4 Instalar Eclipse

1. Descargar el **Eclipse Installer** y elegir **Eclipse IDE for Java Developers**.
2. Al abrirlo por primera vez, pedirá una carpeta de trabajo (*workspace*): se puede dejar la que propone.

### 9.5 Instalar la base de datos (solo para la base local)

Si se va a usar la base remota del profesor, este paso y el siguiente se pueden saltar.

**Con MySQL:**
1. Descargar **MySQL Community Server** para Windows (instalador `.msi`) e instalarlo.
2. Durante la instalación o en la configuración que se abre al final, escribir una contraseña para el usuario **root** y **anotarla**: se necesita en el paso siguiente.
3. Dejar el puerto en **3306** y marcar que MySQL se inicie con Windows.

**Con MariaDB** (alternativa compatible):
1. Descargar el instalador `.msi` de mariadb.org, o en PowerShell:
   ```
   winget install MariaDB.Server
   ```
2. Durante la instalación, poner una contraseña para **root**, dejar el puerto en **3306** y marcar que se instale como servicio.

### 9.6 Crear la base de datos local

El archivo `base_de_datos.sql` crea todo de una vez:
- la base `almacenitlafinal`,
- las tablas `usuarios` y `productos`,
- el usuario `almacen`, que es el que usa el programa para conectarse.

Hay que ejecutarlo **con el usuario root**, porque crea otro usuario.

**Opción A, con MySQL Workbench:**
1. Conectarse a *Local instance* con el usuario root.
2. **File > Open SQL Script** y elegir `base_de_datos.sql`.
3. Pulsar el botón del rayo ⚡ (*Execute*).

**Opción B, desde la terminal** (abierta en la carpeta del proyecto):

En PowerShell con MySQL:
```
Get-Content base_de_datos.sql | mysql -u root -p
```
En PowerShell con MariaDB:
```
Get-Content base_de_datos.sql | mariadb -u root -p
```
Pedirá la contraseña de root. Si dice que no encuentra `mysql` o `mariadb`, hay que usar la ruta completa; por ejemplo `& "C:\Program Files\MySQL\MySQL Server 8.4\bin\mysql.exe"` (el número cambia según la versión instalada).

Para comprobar que funcionó:
```
mysql -u root -p -e "SHOW TABLES FROM almacenitlafinal;"
```
Debe mostrar `productos` y `usuarios`.

### 9.7 Abrir el proyecto en Eclipse

1. **File > Import > General > Existing Projects into Workspace** y pulsar **Next**.
2. En *Select root directory*, elegir la carpeta del proyecto (la que contiene `src` y `lib`) y pulsar **Finish**.
3. El proyecto `SistemaAlmacen` aparece a la izquierda. No debería mostrar errores en rojo; si los muestra, ver la sección 9.10.

### 9.8 Configurar la conexión: qué hay que cambiar en el código

Todo se configura en un solo archivo: `src/conexion/ConexionBD.java`.

| Situación | Qué cambiar |
|---|---|
| Usar la **base local** creada con `base_de_datos.sql` | Dejar `usarBaseLocal = true`. **No hay que cambiar nada más**: el script crea el usuario `almacen` con la misma contraseña que ya tiene el código. |
| Usar la **base remota** del profesor | Poner `usarBaseLocal = false`. No hace falta instalar MySQL. |
| Usar **otro usuario** de MySQL (por ejemplo root) en lugar de `almacen` | Cambiar `usuarioLocal` y `claveLocal` por ese usuario y su contraseña. |
| MySQL instalado en **otro puerto** (no 3306) | Cambiar el número en `urlLocal`, por ejemplo `localhost:3307`. |
| La base remota cambió de dirección o contraseña | Cambiar `urlRemota`, `usuarioRemoto` y `claveRemota` con los datos nuevos. |

Después de cualquier cambio hay que guardar el archivo (Ctrl + S).

### 9.9 Ejecutar el programa

1. Abrir `src/principal/Main.java`.
2. Clic derecho > **Run As > Java Application** (o el botón verde ▶).
3. Se abre el login. Como la base está vacía, pulsar **Registrarse**, crear el primer usuario y después iniciar sesión con él.

### 9.10 Problemas comunes

| Mensaje o síntoma | Causa | Solución |
|---|---|---|
| `Communications link failure` | MySQL no está encendido, o la base remota no responde | Encender el servicio de MySQL o MariaDB (en Windows: **Servicios**, buscar *MySQL80* o *MariaDB* y pulsar **Iniciar**). Si se usa la remota, probar con la local. |
| `Access denied for user 'almacen'@'localhost'` | No se ejecutó `base_de_datos.sql`, o se cambió la contraseña | Ejecutar el script (sección 9.6) o revisar `usuarioLocal` y `claveLocal`. |
| `Unknown database 'almacenitlafinal'` | No se creó la base | Ejecutar `base_de_datos.sql`. |
| `No suitable driver found for jdbc:mysql` | Eclipse no encuentra el driver | Revisar que exista `lib/mysql-connector-j.jar`. Si existe: clic derecho en el proyecto > **Build Path > Configure Build Path > Libraries > Add JARs** y elegirlo. |
| Errores en rojo en todo el proyecto al importarlo | Eclipse no tiene un JDK configurado | **Window > Preferences > Java > Installed JREs > Add** y elegir la carpeta del JDK instalado. |
| `UnsupportedClassVersionError` u otros errores de versión | Se está usando un Java más viejo que el 17 | Instalar el JDK 17 o superior y seleccionarlo en *Installed JREs*. |
