#!/bin/bash
echo "=========================================="
echo " NEXYRA STUDIO - Instalador 1 Clic"
echo "=========================================="

# 1. Instalar Docker si no existe
if ! command -v docker &> /dev/null; then
  echo "Docker no encontrado, instalando..."
  sudo apt update
  sudo apt install -y docker.io
  sudo systemctl start docker
  sudo usermod -aG docker $USER
  echo "Docker instalado. Por favor cierra y vuelve a abrir la terminal y corre ./install.sh de nuevo"
  exit 0
fi

# 2. Instalar docker-compose si no existe
if ! command -v docker-compose &> /dev/null && ! docker compose version &> /dev/null; then
  echo "docker-compose no encontrado, instalando..."
  sudo apt update
  sudo apt install -y docker-compose
fi

# 3. Elegir cual compose usar
if command -v docker-compose &> /dev/null; then
  COMPOSE="docker-compose"
else
  COMPOSE="docker compose"
fi

echo "Usando: $COMPOSE"
$COMPOSE down -v
$COMPOSE up --build -d
$COMPOSE ps

echo ""
echo "=========================================="
echo " LISTO! NEXYRA STUDIO instalado"
echo " Usuario: admin  Clave: admin123"
echo "=========================================="
