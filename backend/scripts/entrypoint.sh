#!/bin/sh
set -e

DB_PORT="${DB_PORT:-5432}"

echo "Aguardando banco de dados em ${DB_HOST}:${DB_PORT}..."
until pg_isready -h "$DB_HOST" -p "$DB_PORT" -U "$DB_USER" -d "$DB_NAME" -q; do
  echo "  banco não disponível, aguardando 2s..."
  sleep 2
done
echo "Banco disponível."

echo "Rodando migrations..."
migrate \
  -path ./migrations \
  -database "postgresql://${DB_USER}:${DB_PASSWORD}@${DB_HOST}:${DB_PORT}/${DB_NAME}?sslmode=disable" \
  up

echo "Iniciando API..."
exec ./thoth-api
