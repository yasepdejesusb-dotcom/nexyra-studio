# 💈 NEXYRA STUDIO - Sistema Profesional de Gestión de Citas

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker&logoColor=white)
![Swing](https://img.shields.io/badge/Java_Swing-GUI-007396?style=for-the-badge)

Sistema completo para la gestión de citas, clientes, empleados y servicios, desarrollado en **Java Swing** con **MySQL** y desplegable con **Docker** en 1 solo clic.

> **Desarrollado por:** Yasep de Jesus Briñez Perez
> **Institución:** Instituto Tecnológico San Agustín
> **Proyecto:** Trabajo de Fin de Semestre - Conexiones con Java

---

## ✨ ¿Qué hace NEXYRA STUDIO?

### 📅 Gestión de Citas

- Crear, editar, eliminar y buscar citas
- Asignar cliente, empleado, servicio, fecha y hora
- Cambiar estado: Pendiente, Confirmada, Completada, Cancelada
- Vista de agenda del día

### 👥 Gestión de Clientes

- Registro completo: nombre, teléfono, correo, documento
- Búsqueda rápida por nombre o documento
- Historial de citas por cliente

### 👨‍💼 Gestión de Empleados

- Registro de empleados y su especialidad
- Asignación de empleados a citas y servicios

### 💈 Gestión de Servicios

- Catálogo de servicios: corte, color, manicure, etc.
- Precio, duración y descripción por servicio
- Activar / desactivar servicios

### 👤 Gestión de Usuarios y Seguridad

- Login con usuario y contraseña
- Sesión activa por usuario
- Roles: Administrador
- Usuario por defecto: `admin` / `admin123`

### ⚙️ Configuración

- Nombre del negocio, logo, datos de contacto
- Personalización de la empresa

---

## 🚀 Instalación Rápida - 1 Clic

### En Linux (Parrot OS / Ubuntu / Debian)

```bash
git clone https://github.com/yasepdejesusb-dotcom/nexyra-studio.git
cd nexyra-studio
./install.sh
```

### En Windows

Doble clic en `install.bat`

**¡Listo!**

- **Usuario:** `admin`
- **Clave:** `admin123`

---

## 🛠️ Instalación Manual

Si no quieres usar el instalador automático:

```bash
git clone https://github.com/yasepdejesusb-dotcom/nexyra-studio.git
cd nexyra-studio
docker compose up --build -d
docker ps
```

Para detenerlo:

```bash
docker compose down
```

---

## 📁 Estructura del Proyecto

```
nexyra-studio/
├── src/gestor_citas/
│   ├── login.java
│   ├── principal.java
│   ├── sesion.java
│   ├── paginas/
│   │   ├── formCitas.java
│   │   ├── formClientes.java
│   │   ├── formServicios.java
│   │   ├── formUsuarios.java
│   │   └── formVentanaPrincipal.java
│   ├── formEmpleados.java
│   ├── formConfiguracion.java
│   ├── coneccion/coneccion.java
│   └── imagenes/
├── database/
│   └── iniciar.sql
├── Dockerfile
├── compose.yml
├── install.sh
├── install.bat
└── README.md
```

---

## 🗄️ Base de Datos

- **Archivo:** `database/iniciar.sql`
- **Motor:** MySQL 8.0
- **Base de datos:** `gestor_citas`
- **Tablas principales:** `usuarios`, `clientes`, `empleados`, `servicios`, `citas`, `configuracion`

**Restaurar manualmente:**

```bash
docker exec -i nexyra-mysql mysql -uroot -proot123 gestor_citas < database/iniciar.sql
```

**Conexión desde Java:**

```java
// src/gestor_citas/coneccion/coneccion.java
String url = "jdbc:mysql://localhost:3306/gestor_citas";
String user = "root";
String password = "root123";
```

---

## 🧩 Tecnologías Utilizadas

| Tecnología | Uso |
| :--- | :--- |
| **Java 17** | Lenguaje principal |
| **Java Swing** | Interfaz gráfica (GUI) |
| **MySQL 8.0** | Base de datos |
| **JDBC** | Conexión Java -> MySQL |
| **Docker** | Contenerización |
| **Docker Compose** | Orquestación App + DB |
| **NetBeans** | IDE de desarrollo |
| **Git / GitHub** | Control de versiones |

---

## 📸 ¿Cómo se ve?

1. Abre el sistema con `admin` / `admin123`
2. Entra a **Citas** y crea una cita nueva
3. Ve a **Clientes** y registra un cliente
4. Ve a **Servicios** y revisa el catálogo

> *Próximamente: capturas de pantalla del sistema aquí.*

---

## 👨‍💻 Autor

**Yasep de Jesus Briñez Perez**

- GitHub: https://github.com/yasepdejesusb-dotcom
- Institución: Instituto Tecnológico San Agustín
- Proyecto: Trabajo de Fin de Semestre - Conexiones con Java

---

## 📄 Licencia

Proyecto académico - Uso educativo.

© 2026 NEXYRA STUDIO. Todos los derechos reservados.
