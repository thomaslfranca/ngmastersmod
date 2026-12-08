"""Extrai "moldes" das texturas feitas à mão, para o gerador recolorir.

Cada molde guarda, para cada cor da textura original:
  - a cor em OKLab (espaço de cor em que "clarear/escurecer" fica natural ao olho);
  - a qual MATERIAL ela pertence (ex.: no manganês, o vermelho e o azul são materiais
    diferentes; no minério, a pedra é um material e o mineral é outro).
O gerador troca a cor de cada material e mantém todo o sombreamento do desenho.

Fontes (todas desenhadas à mão ou aprovadas):
  ../textures_true/raw, ../textures_true/ingot, ../textures_true/ore  e  fontes_extra/
Saída: moldes.js (carregado pelo gerador.html).

Rode de dentro desta pasta:  python3 extrair.py
"""
import glob
import json
import math
import os
import re

from PIL import Image

AQUI = os.path.dirname(os.path.abspath(__file__))
PROJ = os.path.dirname(AQUI)
FONTES = [
    ("bruto", os.path.join(PROJ, "textures_true/raw")),
    ("lingote", os.path.join(PROJ, "textures_true/ingot")),
    ("minerio", os.path.join(PROJ, "textures_true/ore")),
    ("extra", os.path.join(AQUI, "fontes_extra")),
]
TABELA = os.path.join(PROJ, "src/main/java/com/ngmasters/ngmastersmod/element/PeriodicTable.java")

CROMA_MIN = 0.035   # abaixo disso a cor conta como "cinza" (sem matiz definido)
MATIZ_MAX = 35.0    # graus: cores com matiz mais distante que isso viram materiais diferentes
ESCURO_MAX = 0.40   # cinzas mais escuros que isso (OKLab L) são contorno/sombra do vizinho


# ---------------------------------------------------------------- cor
def srgb_para_oklab(r, g, b):
    def lin(c):
        c /= 255
        return c / 12.92 if c <= 0.04045 else ((c + 0.055) / 1.055) ** 2.4
    r, g, b = lin(r), lin(g), lin(b)
    l = 0.4122214708 * r + 0.5363325363 * g + 0.0514459929 * b
    m = 0.2119034982 * r + 0.6806995451 * g + 0.1073969566 * b
    s = 0.0883024619 * r + 0.2817188376 * g + 0.6299787005 * b
    l, m, s = (math.copysign(abs(v) ** (1 / 3), v) for v in (l, m, s))
    return (0.2104542553 * l + 0.7936177850 * m - 0.0040720468 * s,
            1.9779984951 * l - 2.4285922050 * m + 0.4505937099 * s,
            0.0259040371 * l + 0.7827717662 * m - 0.8086757660 * s)


def croma_matiz(lab):
    _, a, b = lab
    return math.hypot(a, b), math.degrees(math.atan2(b, a)) % 360


def dist_matiz(h1, h2):
    d = abs(h1 - h2) % 360
    return min(d, 360 - d)


# ---------------------------------------------------------------- materiais
def separar_materiais(img):
    """Agrupa as cores em materiais: primeiro pelo matiz (cores com cor de verdade),
    depois cada cor acinzentada vai para o material dos pixels vizinhos."""
    w, h = img.size
    px = img.load()
    cores = {}
    for y in range(h):
        for x in range(w):
            p = px[x, y]
            if p[3] > 0:
                cores.setdefault(p[:3], 0)
                cores[p[:3]] += 1
    lab = {c: srgb_para_oklab(*c) for c in cores}

    # 1) cores com croma: agrupamento por matiz (média ponderada pelo número de pixels)
    grupos = []  # [matiz_médio, peso, [cores]]
    cromaticas = sorted((c for c in cores if croma_matiz(lab[c])[0] >= CROMA_MIN),
                        key=lambda c: -cores[c])
    for c in cromaticas:
        hc = croma_matiz(lab[c])[1]
        melhor = min(grupos, key=lambda g: dist_matiz(g[0], hc), default=None)
        if melhor and dist_matiz(melhor[0], hc) <= MATIZ_MAX:
            # média circular aproximada
            w0, w1 = melhor[1], cores[c]
            d = ((hc - melhor[0] + 180) % 360) - 180
            melhor[0] = (melhor[0] + d * w1 / (w0 + w1)) % 360
            melhor[1] += w1
            melhor[2].append(c)
        else:
            grupos.append([hc, cores[c], [c]])
    mat = {}
    for i, g in enumerate(sorted(grupos, key=lambda g: -g[1])):
        for c in g[2]:
            mat[c] = i

    # 2) cinzas claros (ex.: a pedra do minério) formam um material próprio, se houver
    #    também material colorido; cinzas escuros (contorno, sombra) vão para o
    #    material mais comum entre os vizinhos
    if mat:
        claros = [c for c in cores if c not in mat and lab[c][0] >= ESCURO_MAX]
        novo = max(mat.values()) + 1
        for c in claros:
            mat[c] = novo
    cinzas = [c for c in cores if c not in mat]
    for _ in range(4):
        pendentes = [c for c in cinzas if c not in mat]
        if not pendentes:
            break
        votos = {c: {} for c in pendentes}
        for y in range(h):
            for x in range(w):
                c = px[x, y][:3]
                if px[x, y][3] == 0 or c not in votos:
                    continue
                for dx, dy in ((1, 0), (-1, 0), (0, 1), (0, -1)):
                    if 0 <= x + dx < w and 0 <= y + dy < h and px[x + dx, y + dy][3]:
                        v = mat.get(px[x + dx, y + dy][:3])
                        if v is not None:
                            votos[c][v] = votos[c].get(v, 0) + 1
        for c, v in votos.items():
            if v:
                mat[c] = max(v, key=v.get)
    # o que sobrar (textura toda cinza, ou ilha cinza) vira um material cinza próprio
    sobra = [c for c in cores if c not in mat]
    if sobra:
        novo = max(mat.values(), default=-1) + 1
        for c in sobra:
            mat[c] = novo
    return cores, lab, mat


def molde(caminho, tipo):
    img = Image.open(caminho).convert("RGBA")
    if img.size != (16, 16):
        return None
    cores, lab, mat = separar_materiais(img)
    lista = sorted(cores, key=lambda c: lab[c][0])          # do escuro para o claro
    idx = {c: i for i, c in enumerate(lista)}
    px = img.load()
    mapa = []
    for y in range(16):
        mapa.append([idx[px[x, y][:3]] if px[x, y][3] else -1 for x in range(16)])
    nome = os.path.splitext(os.path.basename(caminho))[0]
    return {
        "nome": nome,
        "tipo": tipo,
        "mapa": mapa,                                     # índice da cor em cada pixel (-1 = vazio)
        "cores": ["#%02x%02x%02x" % c for c in lista],   # cores originais
        "lab": [[round(v, 5) for v in lab[c]] for c in lista],
        "material": [mat[c] for c in lista],
        "pixels": [cores[c] for c in lista],
    }


def elementos():
    """Lê nome, símbolo e cor de cada elemento do mod (PeriodicTable.java)."""
    padrao = re.compile(r'registerElement\("([^"]+)",\s*"([^"]+)",\s*\d+,\s*[\d.]+,\s*(true|false),\s*0x([0-9A-Fa-f]{6})')
    with open(TABELA, encoding="utf-8") as f:
        return [{"nome": n, "simbolo": s, "metal": m == "true", "cor": "#" + c.lower()}
                for n, s, m, c in padrao.findall(f.read())]


def main():
    moldes = []
    for tipo, pasta in FONTES:
        for caminho in sorted(glob.glob(os.path.join(pasta, "*.png"))):
            m = molde(caminho, tipo)
            if m:
                if tipo == "extra":   # extras dizem o tipo pelo nome do arquivo
                    m["tipo"] = "lingote" if "ingot" in m["nome"] else "minerio" if "ore" in m["nome"] else "bruto"
                moldes.append(m)
    els = elementos()
    with open(os.path.join(AQUI, "moldes.js"), "w", encoding="utf-8") as f:
        f.write("// Gerado por extrair.py — não edite à mão.\n")
        f.write("window.MOLDES = " + json.dumps(moldes, ensure_ascii=False) + ";\n")
        f.write("window.ELEMENTOS = " + json.dumps(els, ensure_ascii=False) + ";\n")
    for m in moldes:
        n_mat = len(set(m["material"]))
        print(f"{m['tipo']:8} {m['nome']:32} {len(m['cores']):2} cores, {n_mat} material(is)")
    print(f"{len(moldes)} moldes, {len(els)} elementos -> moldes.js")


if __name__ == "__main__":
    main()
