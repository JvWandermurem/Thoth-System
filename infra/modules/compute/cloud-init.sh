#!/bin/bash
set -e  # para imediatamente se qualquer comando falhar

# 1. Atualizar pacotes
apt-get update -y
apt-get upgrade -y

# 2. Instalar Docker
curl -fsSL https://get.docker.com | sh

# 3. Adicionar usuário ubuntu ao grupo docker
usermod -aG docker ubuntu

# 4. Habilitar Docker pra iniciar com o sistema
systemctl enable docker
systemctl start docker

# 5. Instalar Docker Compose plugin
apt-get install -y docker-compose-plugin

# 6. Criar diretório da aplicação
mkdir -p /opt/thoth
chown ubuntu:ubuntu /opt/thoth