# 📘 Guía Paso a Paso — Proyecto Biblioteca en Localhost

Esta guía te lleva desde cero hasta tener todo el proyecto funcionando en tu computadora.

---

## Resumen de lo que vamos a instalar

| Parte | Tecnología | Puerto | Para qué sirve |
|-------|-----------|--------|----------------|
| Base de datos | MySQL | 3306 | Almacena libros, socios, autores, préstamos |
| Backend | Node.js + Express | 3001 | API REST que conecta con MySQL |
| Frontend | React + Vite | 5173 | Interfaz web para gestionar la biblioteca |

---

## Paso 1: Instalar MySQL (opción recomendada: XAMPP)

Tu computadora **no tiene MySQL instalado**. La forma más fácil en Windows es instalar **XAMPP**, que incluye MySQL y phpMyAdmin.

### 1.1 Descargar XAMPP
1. Ve a: https://www.apachefriends.org/
2. Descarga la versión para **Windows** (PHP 8.x o superior).
3. Ejecuta el instalador.

### 1.2 Instalar XAMPP
1. En el asistente de instalación, marca solo estos componentes (los demás puedes desmarcarlos):
   - ✅ MySQL
   - ✅ phpMyAdmin
   - ❌ Apache (opcional, no lo necesita el backend de Node)
   - ❌ FileZilla, Mercury, Tomcat, Perl (no necesarios)
2. Siguiente > Siguiente > Instalar > Finalizar.

### 1.3 Iniciar MySQL
1. Abre el **XAMPP Control Panel** (busca "XAMPP" en el menú Inicio).
2. Busca la fila de **MySQL** y haz clic en el botón **Start**.
3. Cuando se ponga en verde, MySQL está corriendo.

### 1.4 Verificar que MySQL funciona
1. Abre tu navegador (Chrome, Edge, Firefox).
2. Ve a: `http://localhost/phpmyadmin`
3. Si carga una página con tablas y bases de datos, **MySQL está listo**.

> ⚠️ Si no instalas XAMPP, puedes instalar MySQL Community Server desde https://dev.mysql.com/downloads/mysql/, pero XAMPP es más rápido para empezar.

---

## Paso 2: Crear la base de datos y las tablas

Una vez MySQL esté corriendo, creamos la base de datos `biblioteca` con todas sus tablas.

### Opción A: Usando phpMyAdmin (recomendado)
1. Abre `http://localhost/phpmyadmin`
2. Haz clic en la pestaña **SQL** (arriba en el menú).
3. Abre el archivo: `modulo-java-jdbc/sql/schema.sql` (está en tu proyecto).
4. Copia TODO su contenido y pégalo en el cuadro de texto de phpMyAdmin.
5. Haz clic en el botón **Continuar** (o **Go**).
6. Deberías ver un mensaje como: "Esquema y datos de prueba creados correctamente".

### Opción B: Usando la consola de MySQL
Si tienes el cliente de MySQL instalado en la consola:
```bash
mysql -u root -p < modulo-java-jdbc/sql/schema.sql
```

### Verificar que se crearon las tablas
En phpMyAdmin, del lado izquierdo verás estas tablas:
- `autores`
- `categorias`
- `libros`
- `socios`
- `prestamos`

---

## Paso 3: Configurar variables de entorno

Ya creé los archivos `.env` para ti. Solo revisa que tu contraseña de MySQL esté correcta.

### Backend (`backend/.env`)
El archivo ya existe. Por defecto queda así:
```
PORT=3001
DB_HOST=localhost
DB_PORT=3306
DB_USER=root
DB_PASSWORD=
DB_NAME=biblioteca
```
- Si en XAMPP no pusiste contraseña a root, deja `DB_PASSWORD=` vacío.
- Si sí le pusiste contraseña, escríbela después del `=`.

### Frontend (`frontend/.env`)
El archivo ya existe:
```
VITE_API_URL=http://localhost:3001/api
```
No necesita cambios.

---

## Paso 4: Instalar dependencias y levantar el Backend

Abre una terminal (PowerShell o CMD) en la carpeta del proyecto:

```powershell
cd C:\Users\YIREH\Desktop\biblioteca-main\backend
npm install
npm run dev
```

### Qué debes ver
```
added 15 packages in Xs
...
Escuchando desde http://localhost:3001
revision desde http://localhost:3001/api/health
Conectado a mysql con 5
```

**✅ Backend corriendo en http://localhost:3001**

> Deja esta terminal abierta. Si la cierras, el backend se detiene.

---

## Paso 5: Levantar el Frontend

Abre una **nueva terminal** (no cierres la del backend):

```powershell
cd C:\Users\YIREH\Desktop\biblioteca-main\frontend
npm install
npm run dev
```

### Qué debes ver
```
VITE v6.x  ready in xxx ms
  ➜  Local:   http://localhost:5173/
  ➜  Network: use --host to expose
```

**✅ Frontend corriendo en http://localhost:5173**

> Deja esta terminal abierta también.

---

## Paso 6: Probar todo en el navegador

### 6.1 Probar el Backend (API)
Abre estas direcciones en tu navegador:

| URL | Qué debe mostrar |
|-----|-----------------|
| `http://localhost:3001/api/health` | `{"ok":true,"db":"conectado"}` |
| `http://localhost:3001/api/libros` | Lista de libros en JSON |
| `http://localhost:3001/api/autores` | Lista de autores en JSON |
| `http://localhost:3001/api/categorias` | Lista de categorías en JSON |
| `http://localhost:3001/api/socios` | Lista de socios en JSON |
| `http://localhost:3001/api/prestamos` | Lista de préstamos en JSON |

Si `api/health` muestra `{"ok":true,"db":"conectado"}`, el backend está conectado a MySQL correctamente.

### 6.2 Probar el Frontend (Interfaz web)
Abre:
```
http://localhost:5173/
```

Verás la aplicación de la biblioteca con las páginas:
- Inicio
- Libros
- Socios
- Préstamos
- Autores
- Categorías

Desde ahí puedes ver, agregar, editar y eliminar registros.

---

## Paso 7: El módulo Java JDBC (evidencia GA7-220501096-AA2-EV01)

El módulo Java (`modulo-java-jdbc/`) es un programa de consola separado. No es una página web, pero valida que el CRUD con JDBC funcione contra MySQL.

### Requisitos adicionales para Java
1. Tienes **Java 8** instalado (Runtime), pero necesitas el **JDK** (para compilar con `javac`).
   - Descarga JDK 8 o superior desde: https://www.oracle.com/java/technologies/downloads/
   - Instálalo y reinicia la terminal.

2. Descarga el conector MySQL JDBC:
   - Ve a: https://dev.mysql.com/downloads/connector/j/
   - Descarga `mysql-connector-java-8.x.jar`
   - Colócalo en: `modulo-java-jdbc\lib\mysql-connector-java-8.x.jar`

### Ejecutar la prueba CRUD
Desde la carpeta `modulo-java-jdbc`:
```powershell
compilar.bat
ejecutar.bat
```

Verás en consola los 5 pasos: INSERTAR → CONSULTAR → LISTAR → ACTUALIZAR → ELIMINAR.

---

## ✅ Checklist rápido — ¿Todo funcionó?

| Paso | Cómo verificarlo | Resultado esperado |
|------|-----------------|-------------------|
| 1. MySQL | `http://localhost/phpmyadmin` | Carga la interfaz de phpMyAdmin |
| 2. Base de datos | phpMyAdmin → tablas | Ver `libros`, `autores`, `categorias`, `socios`, `prestamos` |
| 3. Backend | `http://localhost:3001/api/health` | `{"ok":true,"db":"conectado"}` |
| 4. API Libros | `http://localhost:3001/api/libros` | JSON con datos |
| 5. Frontend | `http://localhost:5173/` | Carga la app de biblioteca |

---

## 🆘 Solución de problemas comunes

| Problema | Causa probable | Solución |
|----------|---------------|----------|
| `Error: connect ECONNREFUSED` | MySQL no está corriendo | Inicia MySQL en XAMPP Control Panel |
| `Access denied for user 'root'@'localhost'` | Contraseña incorrecta | Edita `backend/.env` y pone tu `DB_PASSWORD` |
| `npm: no se reconoce` | Node.js no está en el PATH | Reinstala Node.js desde https://nodejs.org/ |
| Puerto 3001 ocupado | Otra app usa ese puerto | Cambia `PORT=3000` en `backend/.env` |
| Frontend no carga datos | Typo en la URL del API | Ya corregido en `frontend/src/api.js` (`http` no `htttp`) |

---

## Comandos útiles

```powershell
# Detener backend (Ctrl+C en la terminal del backend)
# Detener frontend (Ctrl+C en la terminal del frontend)

# Verificar que MySQL responde
mysqladmin -u root -p ping

# Entrar a phpMyAdmin
http://localhost/phpmyadmin
```

---

## Estructura final del proyecto

```
biblioteca-main/
├── backend/                 # API Node.js/Express
│   ├── .env                 # Configuración local (ya creado)
│   ├── package.json
│   ├── src/
│   │   ├── server.js        # Entrada principal
│   │   ├── db.js            # Conexión MySQL
│   │   └── routes/          # Rutas de la API
├── frontend/                # App React + Vite
│   ├── .env                 # Configuración local (ya creado)
│   ├── src/
│   │   ├── api.js           # Conexión al backend (URL corregida)
│   │   └── pages/           # Páginas de la app
├── modulo-java-jdbc/        # Módulo Java JDBC (evidencia)
│   ├── sql/schema.sql       # Script de base de datos
│   ├── src/main/java/...    # Código Java
│   ├── compilar.bat
│   └── ejecutar.bat
└── GUIA_PASO_A_PASO.md      # Esta guía
```

---

¡Con esto ya tienes todo funcionando en `localhost`! Si te trabas en algún paso, dime en cuál y te ayudo a resolverlo.
