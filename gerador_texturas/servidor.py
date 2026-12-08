"""Servidor local do gerador de texturas.

Serve as páginas desta pasta; GET /buscar (fotos livres: Wikipédia + Wikimedia Commons) e
GET /imagem (baixa uma foto da internet para a página ler os pixels); POST /salvar grava a textura escolhida em
fontes_extra/ e roda o extrair.py de novo (ela passa a ser um exemplo para o gerador); POST /salvar_molde
grava por cima de uma das suas texturas (ex.: textures_true/raw/raw_barium.png) depois de guardar uma cópia
da versão antiga em backup/.

Uso:  python3 servidor.py      e abra  http://localhost:8765/criar.html
Só escuta em 127.0.0.1 (o próprio computador).
"""
import base64
import io
import shutil
import http.server
import ipaddress
import json
import os
import re
import socket
import urllib.parse
import urllib.error
import urllib.request
import time

import extrair

AQUI = os.path.dirname(os.path.abspath(__file__))
PORTA = 8765
AGENTE = "GeradorTexturas/1.0 (ferramenta local de pixel art)"


_cache = {}  # endereço -> (bytes, tipo): não baixa a mesma imagem duas vezes


def _baixar(endereco, limite):
    """GET de um endereço público da internet (recusa a rede local). Devolve (bytes, tipo)."""
    if endereco in _cache:
        return _cache[endereco]
    partes = urllib.parse.urlsplit(endereco)
    if partes.scheme not in ("http", "https") or not partes.hostname:
        raise ValueError("endereço inválido")
    for info in socket.getaddrinfo(partes.hostname, None):
        ip = ipaddress.ip_address(info[4][0])
        if not ip.is_global:
            raise ValueError("endereço da rede local não é permitido")
    pedido = urllib.request.Request(endereco, headers={"User-Agent": AGENTE})
    for tentativa in range(3):
        try:
            with urllib.request.urlopen(pedido, timeout=20) as r:
                corpo = r.read(limite + 1)
                if len(corpo) > limite:
                    raise ValueError("arquivo grande demais")
                tipo = r.headers.get_content_type()
            break
        except urllib.error.HTTPError as e:
            if e.code != 429 or tentativa == 2:  # 429 = "calma, muitos pedidos": espera e tenta de novo
                raise
            time.sleep(1.5 * (tentativa + 1))
    if len(_cache) > 300:
        _cache.clear()
    _cache[endereco] = (corpo, tipo)
    return corpo, tipo


class Handler(http.server.SimpleHTTPRequestHandler):
    def __init__(self, *a, **kw):
        super().__init__(*a, directory=AQUI, **kw)

    def end_headers(self):
        self.send_header("Cache-Control", "no-store")  # moldes.js muda quando salva
        super().end_headers()

    def _json(self, codigo, dados):
        corpo = json.dumps(dados).encode()
        self.send_response(codigo)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(corpo)))
        self.end_headers()
        self.wfile.write(corpo)

    def do_GET(self):
        url = urllib.parse.urlsplit(self.path)
        q = urllib.parse.parse_qs(url.query)
        if url.path == "/buscar":
            return self._buscar(q.get("q", [""])[0], q.get("elemento", [""])[0])
        if url.path == "/imagem":
            return self._imagem(q.get("url", [""])[0])
        return super().do_GET()

    def _buscar(self, termo, elemento=""):
        """Procura fotos livres: primeiro a foto principal do artigo do elemento na Wikipédia
        (quase sempre uma amostra real), depois o que o Wikimedia Commons achar com o termo."""
        if not termo.strip():
            return self._json(400, {"ok": False, "erro": "escreva o que buscar"})
        fotos = []
        if elemento.strip():
            params = urllib.parse.urlencode({
                "action": "query", "format": "json", "titles": elemento, "redirects": 1,
                "prop": "pageimages", "piprop": "thumbnail|name", "pithumbsize": 500,
            })
            try:
                dados = json.loads(_baixar("https://en.wikipedia.org/w/api.php?" + params, 1_000_000)[0])
                for p in dados.get("query", {}).get("pages", {}).values():
                    if p.get("thumbnail"):
                        fotos.append({"titulo": "Wikipédia: " + p.get("pageimage", elemento),
                                      "url": p["thumbnail"]["source"], "pagina": ""})
            except Exception:
                pass  # sem a Wikipédia, segue só com o Commons
        params = urllib.parse.urlencode({
            "action": "query", "format": "json", "generator": "search",
            "gsrsearch": termo + " filetype:bitmap", "gsrnamespace": 6, "gsrlimit": 30,
            "prop": "imageinfo", "iiprop": "url|mime", "iiurlwidth": 500,
        })
        try:
            dados = json.loads(_baixar("https://commons.wikimedia.org/w/api.php?" + params, 2_000_000)[0])
        except Exception as e:
            return self._json(502, {"ok": False, "erro": f"não consegui buscar: {e}"})
        paginas = sorted(dados.get("query", {}).get("pages", {}).values(), key=lambda p: p.get("index", 0))
        for p in paginas:
            info = (p.get("imageinfo") or [{}])[0]
            if info.get("mime") in ("image/jpeg", "image/png", "image/webp") and info.get("thumburl"):
                fotos.append({"titulo": p["title"].removeprefix("File:"), "url": info["thumburl"],
                              "pagina": info.get("descriptionurl", "")})
        return self._json(200, {"ok": True, "fotos": fotos})

    def _imagem(self, endereco):
        """Baixa uma imagem da internet para a página poder ler os pixels dela."""
        try:
            corpo, tipo = _baixar(endereco, 8_000_000)
        except Exception as e:
            return self._json(400, {"ok": False, "erro": f"não consegui baixar a imagem: {e}"})
        if not tipo.startswith("image/"):
            return self._json(400, {"ok": False, "erro": "o link não é de uma imagem"})
        self.send_response(200)
        self.send_header("Content-Type", tipo)
        self.send_header("Content-Length", str(len(corpo)))
        self.end_headers()
        self.wfile.write(corpo)

    def do_POST(self):
        if self.path not in ("/salvar", "/salvar_molde"):
            return self._json(404, {"ok": False, "erro": "caminho desconhecido"})
        try:
            tam = int(self.headers.get("Content-Length", 0))
            if tam > 200_000:
                return self._json(413, {"ok": False, "erro": "grande demais"})
            dados = json.loads(self.rfile.read(tam))
            if self.path == "/salvar_molde":
                return self._salvar_molde(dados)
            nome = re.sub(r"[^a-z0-9_]", "_", str(dados["nome"]).lower())[:80] or "textura"
            prefixo = "data:image/png;base64,"
            if not dados["png"].startswith(prefixo):
                return self._json(400, {"ok": False, "erro": "não é PNG"})
            png = base64.b64decode(dados["png"][len(prefixo):])
            if not png.startswith(b"\x89PNG"):
                return self._json(400, {"ok": False, "erro": "não é PNG"})
            arquivo = nome + ".png"
            with open(os.path.join(AQUI, "fontes_extra", arquivo), "wb") as f:
                f.write(png)
            extrair.main()
            return self._json(200, {"ok": True, "arquivo": arquivo})
        except Exception as e:  # responde o erro para a página mostrar
            return self._json(500, {"ok": False, "erro": str(e)})

    def _salvar_molde(self, dados):
        """Grava por cima de uma textura que já existe nas pastas de moldes (só essas), guardando
        antes uma cópia da versão antiga em backup/."""
        from PIL import Image
        nome = str(dados.get("nome", ""))
        alvo = None
        for _tipo, pasta in extrair.FONTES:
            caminho = os.path.join(pasta, nome + ".png")
            if os.path.basename(caminho) == nome + ".png" and os.path.isfile(caminho):
                alvo = caminho
                break
        if not alvo:
            return self._json(404, {"ok": False, "erro": f"não achei a textura {nome}"})
        prefixo = "data:image/png;base64,"
        if not str(dados.get("png", "")).startswith(prefixo):
            return self._json(400, {"ok": False, "erro": "não é PNG"})
        png = base64.b64decode(dados["png"][len(prefixo):])
        img = Image.open(io.BytesIO(png))
        if img.format != "PNG" or img.size != (16, 16):
            return self._json(400, {"ok": False, "erro": "precisa ser um PNG 16×16"})
        pasta_backup = os.path.join(AQUI, "backup")
        os.makedirs(pasta_backup, exist_ok=True)
        copia = os.path.join(pasta_backup, f"{nome}_{time.strftime('%Y%m%d-%H%M%S')}.png")
        shutil.copy2(alvo, copia)
        with open(alvo, "wb") as f:
            f.write(png)
        extrair.main()
        return self._json(200, {"ok": True, "arquivo": os.path.relpath(alvo, extrair.PROJ),
                                "backup": os.path.relpath(copia, extrair.PROJ)})


if __name__ == "__main__":
    try:
        servidor = http.server.ThreadingHTTPServer(("127.0.0.1", PORTA), Handler)
    except OSError as e:
        if e.errno == 98:  # porta ocupada: quase sempre é o próprio servidor já ligado
            print(f"O servidor já está ligado. É só abrir http://localhost:{PORTA}/criar.html")
            raise SystemExit(0)
        raise
    print(f"Abra http://localhost:{PORTA}/criar.html")
    servidor.serve_forever()
