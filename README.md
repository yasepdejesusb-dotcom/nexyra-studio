# NEXYRA STUDIO - Sistema Profesional de Gestion de Citas

Sistema completo para gestion de citas, clientes, empleados y servicios, en Java Swing + MySQL + Docker.

Desarrollado por: Yasep de Jesus Brinez Perez
Corporacion: instituto tecnologico san agustin
Proyecto: Trabajo de Fin de Semestre - conexiones con java

## Instalacion Rapida - 1 Clic

En Linux:
git clone https://github.com/yasepdejesusb-dotcom/nexyra-studio.git
cd nexyra-studio
./install.sh

En Windows:
Doble clic en install.bat

Usuario: admin
Clave: admin123

## Instalacion Manual
docker compose up --build -d
docker ps

## Estructura
src/gestor_citas/ - Codigo Java Swing
database/iniciar.sql - Base de datos completa
Dockerfile - Imagen Java
compose.yml - Docker (App + MySQL)
install.sh - Instalador Linux
install.bat - Instalador Windows

## Base de Datos
Archivo: database/iniciar.sql
Motor: MySQL 8.0
Base: gestor_citas

## Autor
Yasep de Jesus Brinez Perez
https://github.com/yasepdejesusb-dotcom
