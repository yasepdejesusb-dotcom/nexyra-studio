#!/bin/bash
echo "=========================================="
echo " NEXYRA STUDIO - Instalador 1 Clic"
echo "=========================================="

# 1. Si no hay Docker, lo instala solo
if ! command -v docker &> /dev/null; then
  echo "Instalando Docker, espera un momento..."
  sudo apt update
  sudo apt install -y docker.io docker-compose
  sudo systemctl start docker
  sudo usermod -aG docker $USER
  echo "Docker instalado. Cierra esta terminal, abre otra y corre ./install.sh de nuevo"
  exit 0
fi

# 2. Si Docker no esta corriendo, lo prende
sudo systemctl start docker 2>/dev/null || true

# 3. Permiso para X11 (para que la ventana de Java se vea)
xhost +local:docker 2>/dev/null || true

# 4. Levantar todo - Docker mismo compila el .jar adentro, tu no haces nada
if command -v docker-compose &> /dev/null; then COMPOSE="docker-compose"; else COMPOSE="docker compose"; fi
$COMPOSE down -v
$COMPOSE up --build -d
sleep 3
$COMPOSE ps

echo ""
echo "=========================================="
echo " LISTO! NEXYRA STUDIO instalado"
echo " Usuario: admin  Clave: admin123"
echo "=========================================="
