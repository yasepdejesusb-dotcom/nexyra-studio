# 💈 NEXYRA STUDIO - Sistema Profesional de Gestión de Citas

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=java)
![MySQL](https://img.shields.io/badge/MySQL-8.0-4479A1?style=for-the-badge&logo=mysql)
![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?style=for-the-badge&logo=docker)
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

En Windows
Doble clic en install.bat
¡Listo!
Usuario: adminClave: admin123🛠️ Instalación Manual
Si no quieres usar el instalador automático:bashgit clone https://github.com/yasepdejesusb-dotcom/nexyra-studio.git
cd nexyra-studio
docker compose up --build -d
docker psPara detenerlo:bashdocker compose down📁 Estructura del Proyectojavascriptnexyra-studio/
├── src/gestor_citas/
│   ├── login.java                 # Pantalla de Login
│   ├── principal.java             # Ventana Principal
│   ├── sesion.java                # Manejo de sesión
│   ├── paginas/
│   │   ├── formCitas.java         # Módulo de Citas
│   │   ├── formClientes.java      # Módulo de Clientes
│   │   ├── formServicios.java     # Módulo de Servicios
│   │   ├── formUsuarios.java      # Módulo de Usuarios
│   │   └── formVentanaPrincipal.java
│   ├── formEmpleados.java         # Módulo de Empleados
│   ├── formConfiguracion.java     # Configuración del negocio
│   ├── coneccion/coneccion.java   # Conexión Java -> MySQL
│   └── imagenes/                  # Iconos e imágenes del sistema
├── database/
│   └── iniciar.sql                # Base de datos + datos de prueba
├── Dockerfile                     # Imagen Java
├── compose.yml                    # Docker: App + MySQL
├── install.sh                     # Instalador Linux
├── install.bat                    # Instalador Windows
└── README.md🗄️ Base de Datos
Archivo: database/iniciar.sqlMotor: MySQL 8.0Base de datos: gestor_citasTablas principales: usuarios, clientes, empleados, servicios, citas, configuracionRestaurar manualmente:bashdocker exec -i nexyra-mysql mysql -uroot -proot123 gestor_citas < database/iniciar.sqlConexión desde Java:java// src/gestor_citas/coneccion/coneccion.java
String url = "jdbc:mysql://localhost:3306/gestor_citas";
String user = "root";
String password = "root123";🧩 Tecnologías UtilizadasTecnologíaUsoJava 17Lenguaje principalJava SwingInterfaz gráfica (GUI)MySQL 8.0Base de datosJDBCConexión Java -> MySQLDockerContenerizaciónDocker ComposeOrquestación App + DBNetBeansIDE de desarrolloGit / GitHubControl de versiones📸 ¿Cómo se ve?
Abre el sistema con admin / admin123Entra a Citas y crea una cita nuevaVe a Clientes y registra un clienteVe a Servicios y revisa el catálogoPróximamente: capturas de pantalla del sistema aquí.👨‍💻 Autor
Yasep de Jesus Briñez Perez
GitHub: https://github.com/yasepdejesusb-dotcomInstitución: Instituto Tecnológico San AgustínProyecto: Trabajo de Fin de Semestre - Conexiones con Java📄 Licencia
Proyecto académico - Uso educativo.
© 2026 NEXYRA STUDIO. Todos los derechos reservados.
