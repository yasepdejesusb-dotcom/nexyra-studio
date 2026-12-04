## ✅ Requisitos Antes de Instalar

### Opción 1 - Instalación Automática (Recomendada)
Solo necesitas:
- Windows 10 / 11 (64 bits)
- 4 GB de RAM mínimo (8 GB recomendado)
- 2 GB de espacio libre en disco
- Conexión a internet la primera vez (para descargar Docker y MySQL)

**No necesitas instalar Java ni MySQL a mano, el instalador lo hace solo.**

### Opción 2 - Instalación Manual
Si ya eres desarrollador y ya tienes todo:
- Java JDK 17 o superior
- MySQL 8.0
- Docker Desktop (si usas Docker)
- NetBeans 17+ (solo si vas a modificar el código)

---

## 🚀 INSTALACIÓN PASO A PASO

### MÉTODO 1: Instalación en 1 Clic (Para Empresas / Clientes) - EL MÁS FÁCIL

Esta es la forma que le vas a entregar a la empresa que te compre el sistema.

**Paso 1:** Descarga el proyecto
```bash
git clone https://github.com/yasepdejesusb-dotcom/nexyra-studio.gitO descarga el ZIP desde GitHub y descomprímelo.
Paso 2: Entra a la carpetajavascriptAbre la carpeta nexyra-studioPaso 3: Doble clic en el instaladorjavascriptDoble clic en install.batTe va a salir una ventana negra que dice Instalando NEXYRA STUDIO...
Paso 4: Si no tienes Docker, te lo instala solo
Si te pide permiso, dale Sí / Yes. Si te dice que reinicies, reinicia la PC y vuelve a dar doble clic en install.bat.
Paso 5: Espera a que diga LISTOjavascript
 LISTO! NEXYRA STUDIO instalado
 Usuario: admin  Clave: admin123
Paso 6: Entra al sistema
Usuario: adminClave: admin123⚠️ IMPORTANTE: Al entrar por primera vez, ve a Configuración > Usuarios y cambia la clave de admin por una segura.MÉTODO 2: Instalación con Docker (Para Técnicos)
Paso 1: Clona el proyectobashgit clone https://github.com/yasepdejesusb-dotcom/nexyra-studio.git
cd nexyra-studioPaso 2: Levanta todo el sistemabashdocker compose up --build -dPaso 3: Verifica que esté corriendobashdocker psDebes ver 2 contenedores: nexyra_db y nexyra_app
Paso 4: Entra al sistema
Usuario: adminClave: admin123Para apagar el sistema:bashdocker compose downPara ver los errores si algo falla:bashdocker compose logs -fMÉTODO 3: Instalación sin Docker (Para Desarrolladores)
Si quieres correrlo desde NetBeans sin Docker:
Paso 1: Instala MySQL 8.0 y crea un usuario root con clave 1234
Paso 2: Abre HeidiSQL / MySQL Workbench y ejecuta el archivo:javascriptdatabase/init.sqlEso crea la base sistema_citas con todas las tablas.
Paso 3: Abre el proyecto en NetBeansjavascriptFile > Open Project > Selecciona la carpeta nexyra-studioPaso 4: Dale RunjavascriptClic derecho en el proyecto > Run
o presiona F6Paso 5: Entra con:
Usuario: adminClave: admin123🔐 Primeros Pasos Después de Instalar
Entra con admin / admin123Ve a Configuración y pon:Nombre real de tu negocioTeléfono y direcciónHorario de apertura y cierre (ej: 08:00 - 19:00)Tema que quieras: Oscuro Elegante, Claro o Dorado PremiumDale GUARDAR CONFIGURACIÓNVe a Servicios y crea tus servicios (ej: Corte $30.000, 30 min)Ve a Empleados y crea tus empleadosVe a Usuarios y crea los usuarios para tus empleados (Recepcionista / Empleado)Empieza a agendar en Citas💾 Copia de Seguridad (Backup)
El sistema tiene 2 formas de respaldo:
Desde el sistema: Ve a Configuración > COPIA DE SEGURIDAD, elige donde guardarlo y te genera un archivo .sql con toda la información.Desde Docker: La base se guarda sola en el volumen nexyra_data, aunque apagues la PC no se borra.Para restaurar: Abre el archivo .sql en HeidiSQL / phpMyAdmin y ejecútalo, o ve a Configuración > RESTAURAR.
❓ Solución de Problemas ComunesProblemaSoluciónDocker no encontradoInstala Docker Desktop desde https://www.docker.com y reinicia la PCPuerto 3306 en usoYa tienes otro MySQL corriendo. Apágalo o cambia el puerto en docker-compose.yml a 3307:3306No conecta a la baseRevisa que el contenedor nexyra_db esté corriendo con docker psError: Access denied for user rootLa clave en docker-compose.yml y en coneccion.java debe ser la misma: 1234El sistema abre pero en blancoEspera 10 segundos, MySQL tarda en iniciar la primera vez. Cierra y vuelve a abrirQuiero cambiar la clave de la baseCambia MYSQL_ROOT_PASSWORD y DB_PASS en docker-compose.yml por la misma clave nueva🧑‍💻 Para Desarrolladores que Quieran Modificar el Códigobash# Clonar
git clone https://github.com/yasepdejesusb-dotcom/nexyra-studio.git

# Abrir en NetBeans
# File > Open Project > nexyra-studio

# Compilar
Clean and Build (Shift + F11)

# El .jar queda en dist/gestor_citas.jarArchivo de conexión: src/gestor_citas/coneccion/coneccion.java
El sistema lee primero las variables de entorno de Docker (DB_HOST, DB_USER, DB_PASS). Si no las encuentra, usa localhost / root / 1234 para desarrollo local.
👨‍💻 Autor
Yasep de Jesus Briñez Perez
GitHub: https://github.com/yasepdejesusb-dotcomUbicación: Montería, Córdoba, ColombiaDesarrollador de Software - Instituto Tecnológico San Agustín📞 Soporte
Si eres una empresa y compraste el sistema y necesitas soporte, instalación personalizada, o cambios a medida (logo, colores, facturación electrónica, etc.), contacta al desarrollador del proyecto.
Desarrollado para: Empresas de belleza, barberías y consultorios en Montería, Córdoba, Colombia.
📄 Licencia
Este software es de uso comercial. Queda prohibida su redistribución, reventa o publicación sin autorización del autor.
© 2026 NEXYRA STUDIO - Yasep de Jesus Briñez Perez - Todos los derechos reservados.