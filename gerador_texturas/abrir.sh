#!/usr/bin/env bash
# Abre o gerador de texturas: liga o servidor (se ainda não estiver ligado) e abre o navegador.
# Uso:  ./gerador_texturas/abrir.sh      (para desligar: Ctrl+C neste terminal)
cd "$(dirname "$0")"
URL=http://localhost:8765/criar.html
if curl -s -o /dev/null "$URL"; then
  echo "O servidor já estava ligado."
  xdg-open "$URL" >/dev/null 2>&1 || echo "Abra no navegador: $URL"
  exit 0
fi
python3 servidor.py &
sleep 1
xdg-open "$URL" >/dev/null 2>&1 || echo "Abra no navegador: $URL"
echo "Para desligar o servidor: Ctrl+C"
wait
