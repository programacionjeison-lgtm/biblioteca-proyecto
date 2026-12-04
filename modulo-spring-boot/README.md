# Módulo Spring Boot — Biblioteca (Evidencia GA7-220501096-AA3-EV01)

Este módulo implementa la **codificación de un módulo de software** utilizando el framework **Spring Boot**, aplicando los estándares de codificación y los artefactos del ciclo de software (diagrama de clases, casos de uso, historias de usuario, diseños, prototipos e informe técnico).

El módulo expone una **API REST** para la gestión de libros de la biblioteca y puede ser consumido por clientes web, móviles o stand-alone.

---

## 📋 Requisitos previos

| Herramienta | Versión sugerida | Notas |
|-------------|-----------------|-------|
| JDK | 17 o superior | Para compilar y ejecutar |
| Maven | 3.8+ | Gestor de dependencias y compilación |
| MySQL Server | 5.7, 8.0 o superior | Base de datos `biblioteca` |

---

## 📁 Estructura del módulo

```
modulo-spring-boot/
├── pom.xml                          # Configuración de Maven y dependencias
├── .gitignore                       # Archivos ignorados por Git
├── README.md                        # Documentación del módulo
└── src/
    └── main/
        ├── java/co/edu/biblioteca/springboot/
        │   ├── aplicacion/BibliotecaAplicacion.java     # Clase principal
        │   ├── controlador/LibroControlador.java        # Controlador REST (endpoints)
        │   ├── servicio/LibroServicio.java              # Lógica de negocio
        │   ├── repositorio/LibroRepository.java         # Acceso a datos (JPA)
        │   └── modelo/Libro.java                        # Entidad JPA
        └── resources/
            ├── application.properties                   # Configuración de la app
            └── schema.sql                               # Script SQL de base de datos
```

---

## 🛠️ Estándares de codificación aplicados

| Elemento | Convención | Ejemplo |
|----------|-----------|---------|
| Paquetes | minúsculas | `co.edu.biblioteca.springboot.controlador` |
| Clases | PascalCase | `LibroControlador`, `LibroServicio`, `Libro` |
| Interfaces | PascalCase | `LibroRepository` |
| Métodos | camelCase | `listarLibros`, `registrarLibro`, `actualizarLibro`, `eliminarLibro` |
| Variables | camelCase | `repositorio`, `servicio`, `libros`, `libro` |
| Constantes | UPPER_SNAKE_CASE | (ninguna en este módulo) |

Todos los métodos y clases incluyen **comentarios descriptivos** explicando su propósito, parámetros y valores de retorno.

---

## 🚀 Endpoints de la API REST

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/api/libros` | Listar todos los libros |
| GET | `/api/libros/{id}` | Consultar un libro por ID |
| POST | `/api/libros` | Registrar un nuevo libro |
| PUT | `/api/libros/{id}` | Actualizar un libro existente |
| DELETE | `/api/libros/{id}` | Eliminar un libro por ID |
| GET | `/api/libros/autor/{idAutor}` | Listar libros por autor |
| GET | `/api/libros/categoria/{idCategoria}` | Listar libros por categoría |

---

## ▶️ Pasos para ejecutar

### 1. Preparar la base de datos

Ejecutar en MySQL:

```bash
mysql -u root -p < src/main/resources/schema.sql
```

O crear la base de datos `biblioteca` y las tablas `autores`, `categorias`, `libros`.

### 2. Configurar credenciales

Editar `src/main/resources/application.properties` con tu usuario y contraseña de MySQL:

```properties
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

### 3. Compilar y ejecutar con Maven

```powershell
# Compilar
mvn clean compile

# Ejecutar la aplicación
mvn spring-boot:run
```

La aplicación iniciará en el puerto **8081** (configurado en `application.properties`).

### 4. Probar los endpoints

Abre en el navegador o usa Postman/cURL:

```
http://localhost:8081/api/libros
```

---

## 🧪 Ejemplo de uso con cURL

**Listar todos los libros:**
```bash
curl http://localhost:8081/api/libros
```

**Registrar un nuevo libro:**
```bash
curl -X POST http://localhost:8081/api/libros \
  -H "Content-Type: application/json" \
  -d '{"isbn":"978-0-123456-78-9","titulo":"Spring Boot en Acción","anioPublicacion":2020,"disponible":true,"idAutor":1,"idCategoria":1}'
```

**Actualizar un libro:**
```bash
curl -X PUT http://localhost:8081/api/libros/1 \
  -H "Content-Type: application/json" \
  -d '{"isbn":"978-0-123456-78-9","titulo":"Título Actualizado","anioPublicacion":2021,"disponible":false,"idAutor":1,"idCategoria":2}'
```

**Eliminar un libro:**
```bash
curl -X DELETE http://localhost:8081/api/libros/1
```

---

## 📦 Versionamiento con Git

El módulo se versiona junto con el resto del proyecto en el mismo repositorio Git:

```bash
git add modulo-spring-boot/
git commit -m "feat(EV03): agregar módulo Spring Boot con API REST para libros"
git push origin master
```

---

## ✅ Checklist de entrega

- [ ] Código con comentarios explicativos
- [ ] Estándares de nomenclatura (paquetes, clases, métodos, variables)
- [ ] Framework Spring Boot aplicado
- [ ] Operaciones CRUD implementadas (insertar, consultar, actualizar, eliminar)
- [ ] API REST expuesta
- [ ] Proyecto versionado con Git

---

> **Nota:** Este módulo es independiente del backend Node.js y del módulo Java Servlets ya creados. Se puede ejecutar en paralelo en un puerto diferente (8081) para no entrar en conflicto con el backend en el puerto 3001.
