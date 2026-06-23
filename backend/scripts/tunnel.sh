#!/usr/bin/env bash
# Mantém o adb reverse tcp:8080 ativo enquanto o device estiver conectado
DEVICE="5LYPFQE6QKVWFAT4"
echo "Monitorando túnel adb para $DEVICE..."
while true; do
  if adb devices | grep -q "$DEVICE"; then
    if ! adb -s "$DEVICE" reverse --list 2>/dev/null | grep -q "tcp:8080"; then
      adb -s "$DEVICE" reverse tcp:8080 tcp:8080 2>/dev/null && echo "[$(date +%T)] Túnel re-estabelecido"
    fi
  fi
  sleep 3
done
