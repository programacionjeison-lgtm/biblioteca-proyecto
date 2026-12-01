# Módulo Java JDBC — Biblioteca (Evidencia GA7-220501096-AA2-EV01)

Este módulo implementa la **codificación de un módulo del software** de la
biblioteca, realizando la conexión a la base de datos mediante **JDBC** (Java
Database Connectivity) y exponiendo las funcionalidades de **inserción,
consulta, actualización y eliminación (CRUD)** sobre la entidad `libros`.

El módulo se ha creado dentro del repositorio del proyecto ya iniciado
(`biblioteca-main`, backend Node.js + frontend React) y está versionado con
**Git**.

---

## 1. Referencia a artefactos del ciclo de software

La implementación se basa en los artefactos previos del proyecto:

| Artefacto | Uso en este módulo |
|-----------|--------------------|
| Diagrama de clases | Define la entidad `Libro` y sus relaciones con `Autor` y `Categoria`. |
| Diagrama de casos de uso | Define las operaciones: registrar, consultar, actualizar y eliminar libro. |
| Historias de usuario | Guian el alcance de cada operación CRUD. |
| Diseños / prototipos | Establecen los campos del libro (isbn, titulo, anio_publicacion, disponible, autor_id, categoria_id). |
| Informe técnico de plan de trabajo | Selecciona MySQL como motor de persistencia y Java como lenguaje de implementación para este módulo. |

---

## 2. Estructura del módulo

```
modulo-java-jdbc/
├── README.md
├── .gitignore
├── compilar.bat              # Compila el código fuente con javac
├── ejecutar.bat              # Ejecuta la prueba CRUD
├── sql/
│   └── schema.sql            # Script de creación de BD y tablas (MySQL)
├── lib/
│   └── readme.txt            # Instrucciones para el conector MySQL (externo)
├── config/                   # (opcional) parámetros de entorno
└── src/
    └── main/
        ├── java/
        │   └── co/
        │       └── edu/
        │           └── biblioteca/
        │               ├── conexion/ConexionBD.java     # Gestión de conexión JDBC
        │               ├── modelo/Libro.java            # Entidad Libro
        │               ├── dao/LibroDAO.java            # CRUD con JDBC
        │               └── prueba/PruebaCrudLibro.java  # Clase de prueba (main)
        └── resources/
            └── bd.properties                            # Configuración de conexión
```

---

## 3. Estándares de codificación aplicados

Se respetan las convenciones de nomenclatura de Java en todo el código:

| Elemento | Convención | Ejemplo |
|----------|-----------|---------|
| **Paquetes** | minúsculas, separadas por puntos | `co.edu.biblioteca.dao` |
| **Clases** | PascalCase (Mayúscula inicial) | `LibroDAO`, `ConexionBD`, `Libro` |
| **Métodos** | camelCase, verbo en infinitivo | `insertarLibro`, `consultarLibroPorId`, `listarLibros`, `actualizarLibro`, `eliminarLibro` |
| **Variables** | camelCase | `conexion`, `sentencia`, `resultado`, `filasAfectadas` |
| **Constantes** | MAYÚSCULAS_GUION_BAJO | `SQL_INSERTAR`, `URL_BD`, `USUARIO_BD` |

---

## 4. Funcionalidades CRUD implementadas (LibroDAO)

| Operación | Método | Sentencia SQL |
|-----------|--------|---------------|
| Inserción | `insertarLibro(Libro)` | `INSERT INTO libros ...` |
| Consulta por ID | `consultarLibroPorId(int)` | `SELECT ... FROM libros WHERE id = ?` |
| Listado | `listarLibros()` | `SELECT ... FROM libros ORDER BY id DESC` |
| Actualización | `actualizarLibro(Libro)` | `UPDATE libros SET ... WHERE id = ?` |
| Eliminación | `eliminarLibro(int)` | `DELETE FROM libros WHERE id = ?` |

Todos los métodos cierran los recursos JDBC (`Connection`, `PreparedStatement`,
`ResultSet`) en bloques `finally` para evitar fugas de conexiones.

---

## 5. Requisitos previos

1. **JDK 8 o superior** instalado (`javac` y `java` disponibles en el PATH).
2. **MySQL Server** en ejecución.
3. **MySQL Connector/J** (JDBC driver): descargar el archivo
   `mysql-connector-java-8.x.jar` y colocarlo en la carpeta `lib/`.
   Ver `lib/readme.txt`.

---

## 6. Pasos para ejecutar

### 6.1 Preparar la base de datos

Ejecutar el script `sql/schema.sql` en MySQL para crear la base de datos
`biblioteca`, las tablas y datos de prueba:

```bash
mysql -u root -p < sql/schema.sql
```

### 6.2 Configurar la conexión

Copiar `src/main/resources/bd.properties` y ajustar `bd.usuario` y
`bd.clave` según el entorno local. El archivo `bd.properties` real no se
versiona (está en `.gitignore`); se incluye un ejemplo en el repositorio.

### 6.3 Compilar

```bash
compilar.bat
```

### 6.4 Ejecutar la prueba CRUD

```bash
ejecutar.bat
```

La clase `PruebaCrudLibro` ejecuta en secuencia: insertar, consultar por ID,
listar, actualizar e eliminar un libro, imprimiendo el resultado de cada
operación por consola.

---

## 7. Versionamiento con Git

El módulo se versiona junto con el resto del proyecto en el mismo repositorio
Git. Comandos sugeridos:

```bash
git add modulo-java-jdbc/
git commit -m "feat: agregar módulo Java JDBC con CRUD de libros"
git push origin main
```

---

## 8. Compatibilidad

El código fuente es compatible con **Java 8** (no usa `var` ni características
de versiones posteriores), por lo que puede compilarse y ejecutarse en el JDK
disponible en el entorno de formación (Java 1.8.0_111).
