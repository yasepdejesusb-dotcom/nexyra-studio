@echo off
title NEXYRA STUDIO - Instalador 
echo Instalando NEXYRA STUDIO...
where docker >nul 2>&1
if errorlevel 1 (
  echo Descargando Docker Desktop...
  winget install --id Docker.DockerDesktop -e --accept-source-agreements --accept-package-agreements
  echo Reinicia tu PC y vuelve a dar doble clic en install.bat
  pause
  exit
)
docker compose up --build -d
echo.
echo ==========================================
echo  LISTO! NEXYRA STUDIO instalado
echo  Usuario: admin  Clave: admin123
echo ==========================================
pause
