#!/bin/bash
set -e
echo "=========================================="
echo " NEXYRA STUDIO - Instalador 1 Clic"
echo "=========================================="
# Si el profe tiene MySQL prendido, lo apagamos para que no pelee por el puerto
sudo systemctl stop mysql mariadb 2>/dev/null || true
sudo fuser -k 3306/tcp 2>/dev/null || true
sudo fuser -k 3307/tcp 2>/dev/null || true
xhost +local:docker 2>/dev/null || true
docker compose down -v 2>/dev/null || true
docker compose up --build -d
echo ""
echo "Esperando que MySQL esté listo..."
sleep 5
docker ps
echo ""
echo "=========================================="
echo " LISTO! NEXYRA STUDIO instalado"
echo " Usuario: admin  Clave: admin123"
echo " Funciona en cualquier PC con Docker"
echo "=========================================="
docker logs nexyra-app --tail 20
