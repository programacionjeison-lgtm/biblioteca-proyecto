# Módulo Java Web — Servlets + JSP (Evidencia GA7-220501096-AA2-EV02)

Este módulo implementa la **codificación de un módulo de software enfocado a web** utilizando **Servlets**, **JSP**, **formularios HTML** y **JDBC** para la conexión con MySQL.

## 📋 Requisitos previos

| Herramienta | Versión sugerida | Notas |
|-------------|-----------------|-------|
| JDK | 8 o superior (se probó con JDK 27) | Para compilar con `javac` |
| Apache Tomcat | 10.x (recomendado) o 9.x | Servidor de Servlets/JSP |
| MySQL Server | 5.7, 8.0 o superior | Base de datos `biblioteca` |
| MySQL Connector/J | `mysql-connector-j-26.10.0.jar` | Controlador JDBC |

> ⚠️ Este módulo usa **Jakarta Servlet 6.0** (`jakarta.servlet.*`), compatible con **Tomcat 10+**. Si usa Tomcat 9, cambie las importaciones a `javax.servlet.*`.

## 📁 Estructura del módulo

```
modulo-java-web/
├── src/
│   ├── main/java/co/edu/biblioteca/web/
│   │   ├── modelo/Libro.java           # Entidad Libro
│   │   ├── dao/LibroDAO.java           # CRUD con JDBC
│   │   └── servlet/LibroServlet.java   # Servlet (GET y POST)
│   └── main/webapp/
│       ├── index.html                  # Página principal
│       ├── WEB-INF/
│       │   ├── web.xml                 # Descriptor de despliegue
│       │   ├── lib/                    # Librerías (JDBC driver, servlet API)
│       │   └── jsp/
│       │       ├── listar.jsp          # Vista: lista de libros
│       │       ├── formulario.jsp      # Vista: formulario HTML
│       │       └── error.jsp           # Vista: errores
├── build.bat                           # Compila el proyecto
├── deploy.bat                          # Despliega en Tomcat
├── .gitignore
└── README.md
```

## 🔧 Estándares de codificación aplicados

| Elemento | Convención | Ejemplo |
|----------|-----------|---------|
| Paquetes | minúsculas | `co.edu.biblioteca.web.servlet` |
| Clases | PascalCase | `LibroServlet`, `LibroDAO`, `Libro` |
| Métodos | camelCase | `doGet`, `doPost`, `insertarLibro`, `listarLibros` |
| Variables | camelCase | `conexion`, `sentencia`, `resultado` |
| Constantes | MAYÚSCULAS_GUION_BAJO | `SQL_INSERTAR`, `URL`, `USUARIO` |

## 🛠️ Funcionalidades implementadas

### Servlet `LibroServlet` (`/libros`)

| Método | Acción | Descripción |
|--------|--------|-------------|
| GET | `listar` | Obtiene todos los libros y los muestra en `listar.jsp` |
| GET | `nuevo` | Muestra el formulario vacío en `formulario.jsp` |
| GET | `editar?id=X` | Obtiene un libro y muestra el formulario con sus datos |
| GET | `eliminar?id=X` | Elimina un libro y redirige a la lista |
| POST | `insertar` | Lee datos del formulario HTML e inserta un libro |
| POST | `actualizar` | Lee datos del formulario HTML y actualiza un libro |

### JSP (JavaServer Pages)

| Archivo | Propósito |
|---------|-----------|
| `listar.jsp` | Muestra tabla dinámica de libros con acciones editar/eliminar |
| `formulario.jsp` | Formulario HTML para insertar o actualizar libros |
| `error.jsp` | Muestra errores de ejecución |

### Formularios HTML

- Método **POST** en `formulario.jsp` enviado a `libros`
- Campos: ISBN, Título, Año, ID Autor, ID Categoría, Disponible (checkbox)
- Método **GET** para navegar entre acciones (listar, nuevo, editar, eliminar)

## 🚀 Pasos para ejecutar

### 1. Preparar la base de datos (MySQL)

Ejecutar el script `modulo-java-jdbc/sql/schema.sql` en phpMyAdmin o consola MySQL:

```bash
mysql -u root -p < modulo-java-jdbc/sql/schema.sql
```

### 2. Instalar Apache Tomcat

1. Descargar Tomcat 10+: https://tomcat.apache.org/download-10.cgi
2. Instalar o descomprimir en `C:\Tomcat10` (por ejemplo)
3. Iniciar Tomcat (`bin\startup.bat`)

### 3. Colocar librerías necesarias

Copiar los siguientes archivos JAR en `modulo-java-web\lib\`:

- `servlet-api.jar` (o `jakarta.servlet-api.jar` de Tomcat)
- `mysql-connector-j-26.10.0.jar` (ya descargado)

### 4. Compilar

Desde la carpeta `modulo-java-web`:

```powershell
.\build.bat
```

Esto compila los `.java` en `build/classes` y copia los recursos web en `build/webapp`.

### 5. Desplegar en Tomcat

Editar `deploy.bat` y ajustar `TOMCAT_WEBAPPS` con la ruta real de su Tomcat:

```powershell
.\deploy.bat
```

O copiar manualmente el contenido de `build/webapp/` a `%TOMCAT_HOME%\webapps\biblioteca-web\`.

### 6. Acceder a la aplicación

```
http://localhost:8080/biblioteca-web/
```

## 🧪 Prueba de funcionalidades

1. **Listar libros**: `GET /biblioteca-web/libros?accion=listar`
2. **Nuevo libro**: `GET /biblioteca-web/libros?accion=nuevo` → formulario HTML → `POST`
3. **Editar libro**: `GET /biblioteca-web/libros?accion=editar&id=1` → formulario con datos → `POST`
4. **Eliminar libro**: `GET /biblioteca-web/libros?accion=eliminar&id=1`

## 📦 Versionamiento con Git

El módulo se versiona junto con el resto del proyecto en el mismo repositorio Git:

```bash
git add modulo-java-web/
git commit -m "feat(EV02): agregar módulo Java Web con Servlets y JSP"
git push origin master
```

## ✅ Checklist de entrega

- [ ] Servlet con métodos `doGet` y `doPost`
- [ ] Formularios HTML conectados al servlet
- [ ] Vistas JSP dinámicas (`listar.jsp`, `formulario.jsp`, `error.jsp`)
- [ ] Conexión JDBC a MySQL
- [ ] Operaciones CRUD completas
- [ ] Código versionado en Git
- [ ] Proyecto desplegado y probado en Tomcat
