@echo off
title NEXYRA STUDIO - Instalador 1 Clic
echo ==========================================
echo  NEXYRA STUDIO - Instalador 1 Clic
echo ==========================================
docker --version >nul 2>&1
if %errorlevel% neq 0 (
  echo Instalando Docker automaticamente, no cierres la ventana...
  winget install -e --id Docker.DockerDesktop --accept-package-agreements --accept-source-agreements
  echo Docker instalado. REINICIA TU PC y vuelve a dar doble clic en install.bat
  pause
  exit
)
docker info >nul 2>&1
if %errorlevel% neq 0 (
  echo Abre Docker Desktop y espera a que diga "Engine running" y vuelve a dar doble clic aqui.
  pause
  exit
)
docker compose down -v
docker compose up --build -d
docker ps
echo.
echo ==========================================
echo  LISTO! NEXYRA STUDIO instalado
echo  Usuario: admin  Clave: admin123
echo ==========================================
pause
