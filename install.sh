#!/bin/bash
echo "Instalando NEXYRA STUDIO..."
if ! command -v docker &> /dev/null; then
  echo "Docker no encontrado, instalando..."
  sudo apt update
  sudo apt install -y docker.io docker-compose
  sudo systemctl enable docker
  sudo systemctl start docker
  sudo usermod -aG docker $USER
  echo "Reinicia la PC y vuelve a correr ./install.sh"
  exit 1
fi
docker compose up --build -d
echo ""
echo "=========================================="
echo " LISTO! NEXYRA STUDIO instalado"
echo " Usuario: admin  Clave: admin123"
echo "=========================================="
