import re
import os
import shutil
from PIL import Image
import colorsys
import random
import sys

# --only-missing: só escreve texturas que estão faltando ou corrompidas (não sobrescreve as boas)
ONLY_MISSING = "--only-missing" in sys.argv

# Configurações
JAVA_FILE = "src/main/java/com/ngmasters/ngmastersmod/element/PeriodicTable.java"
TEMPLATE_PATH = "scripts/templates/raw_ore_clean.png"
OUTPUT_DIR_ITEM = "src/main/resources/assets/ngmastersmod/textures/item"
OUTPUT_DIR_BLOCK = "src/main/resources/assets/ngmastersmod/textures/block"

MANUAL_DIR_RAW = "textures_true/raw"
MANUAL_DIR_ORE = "textures_true/ore"
MANUAL_DIR_INGOT = "textures_true/ingot"
MANUAL_DIR_BLOCK = "textures_true/block"
MANUAL_DIR_RAW_BLOCK = "textures_true/raw_block"
MANUAL_DIR_TOOL = "textures_true/tool"

NO_DEEPSLATE_ORE = {"ir"}

# Mapeamento de nomes manuais para símbolos (ajuste conforme necessário)
# Ex: calcium_ore.png -> ca
NAME_TO_SYMBOL = {
    "aluminium_ore": "al",
    "calcium_ore": "ca",
    "magnesium_ore": "mg",
    "potassium_ore": "k",
    "sodium_ore": "na",
    "titanium_ore": "ti"
}

def hex_to_rgb(hex_str):
    hex_val = int(hex_str, 16)
    return ((hex_val >> 16) & 0xFF, (hex_val >> 8) & 0xFF, hex_val & 0xFF)

def adjust_brightness(rgb, factor):
    r, g, b = rgb
    h, l, s = colorsys.rgb_to_hls(r/255.0, g/255.0, b/255.0)
    l = max(0.0, min(1.0, l * factor))
    r, g, b = colorsys.hls_to_rgb(h, l, s)
    return (int(r*255), int(g*255), int(b*255), 255)

def analyze_template(path):
    if not os.path.exists(path): return None, None, None, None
    img = Image.open(path).convert("RGBA")
    width, height = img.size
    pixels = img.load()
    unique_colors = set()
    for y in range(height):
        for x in range(width):
            r, g, b, a = pixels[x, y]
            if a > 0: unique_colors.add((r, g, b, a))
    sorted_colors = sorted(list(unique_colors), key=lambda c: 0.299*c[0] + 0.587*c[1] + 0.114*c[2], reverse=True)
    color_to_index = {c: i for i, c in enumerate(sorted_colors)}
    return img, pixels, sorted_colors, color_to_index

def generate_background(width, height, color_rgb, noise_amount=10):
    img = Image.new("RGBA", (width, height), (0,0,0,255))
    pixels = img.load()
    import random
    for y in range(height):
        for x in range(width):
            noise = random.randint(-noise_amount, noise_amount)
            r = max(0, min(255, color_rgb[0] + noise))
            g = max(0, min(255, color_rgb[1] + noise))
            b = max(0, min(255, color_rgb[2] + noise))
            pixels[x, y] = (r, g, b, 255)
    return img

# 1. Analisar Templates
# Use cleaned template for everything now
img_template, pixels_template, sorted_colors, color_map = analyze_template(TEMPLATE_PATH)

# 2. Ler Elementos
elements = []
with open(JAVA_FILE, "r") as f:
    content = f.read()
    # Encontrar: registerElement("Name", "Symbol", ...)
    matches = re.findall(r'registerElement\("([^"]+)",\s*"([^"]+)",\s*\d+,\s*[\d.]+,[^,]+,\s*(0x[0-9A-Fa-f]+)\s*[,)]', content)
    for name, symbol, hex_color in matches:
        elements.append({
            "name": name.lower(),
            "symbol": symbol.lower(),
            "rgb": hex_to_rgb(hex_color)
        })

# 3. Gerar/Copiar Texturas
if not os.path.exists(OUTPUT_DIR_ITEM): os.makedirs(OUTPUT_DIR_ITEM)
if not os.path.exists(OUTPUT_DIR_BLOCK): os.makedirs(OUTPUT_DIR_BLOCK)

def find_manual_texture(base_dir, names_to_check):
    if not os.path.exists(base_dir): return None
    for manual_file in os.listdir(base_dir):
        fname = manual_file.lower()
        if fname in names_to_check:
            return os.path.join(base_dir, manual_file)
    return None

def generate_recolored_overlay(base_rgb, sorted_colors, color_map, pixels_template, width, height):
    img = Image.new("RGBA", (width, height), (0,0,0,0))
    pixels = img.load()
    num_levels = len(sorted_colors)
    
    # Generate shades
    shades = []
    h, s, v = colorsys.rgb_to_hsv(base_rgb[0]/255.0, base_rgb[1]/255.0, base_rgb[2]/255.0)
    for i in range(num_levels):
        val_factor = 1.0 - (i * 0.6 / num_levels)
        r, g, b = colorsys.hsv_to_rgb(h, s, v * val_factor)
        shades.append((int(r*255), int(g*255), int(b*255), 255))
    
    for y in range(height):
        for x in range(width):
            c = pixels_template[x, y]
            if c[3] == 0: continue
            if c in color_map:
                idx = color_map[c]
                if idx < len(shades):
                    pixels[x, y] = shades[idx]
                else:
                    pixels[x, y] = c
            else:
                pixels[x, y] = c
    return img

def is_valid_png(path):
    try:
        with Image.open(path) as im:
            im.load()
        return True
    except Exception:
        return False


def should_write(path):
    return not ONLY_MISSING or not is_valid_png(path)


def _shade(rgb, factor):
    return tuple(max(0, min(255, int(c * factor))) for c in rgb[:3]) + (255,)


def generate_metal_block(base_rgb, rng):
    """Bloco de metal: cor base com ruído leve, borda escura e brilho no canto superior esquerdo."""
    img = Image.new("RGBA", (16, 16))
    px = img.load()
    for y in range(16):
        for x in range(16):
            f = 1.0 + rng.uniform(-0.04, 0.04)
            if x == 0 or y == 0:
                f = 1.15
            elif x == 15 or y == 15:
                f = 0.65
            elif x == 1 or y == 1:
                f = 1.07
            elif x == 14 or y == 14:
                f = 0.8
            px[x, y] = _shade(base_rgb, f)
    return img


def generate_raw_block(base_rgb, rng):
    """Bloco de minério bruto: pedaços irregulares em tons claros e escuros da cor base."""
    img = Image.new("RGBA", (16, 16))
    px = img.load()
    for y in range(16):
        for x in range(16):
            px[x, y] = _shade(base_rgb, 0.55 + rng.uniform(-0.05, 0.05))
    for _ in range(14):
        cx, cy, r = rng.randint(0, 15), rng.randint(0, 15), rng.randint(1, 3)
        f = rng.uniform(0.75, 1.1)
        for y in range(max(0, cy - r), min(16, cy + r + 1)):
            for x in range(max(0, cx - r), min(16, cx + r + 1)):
                if (x - cx) ** 2 + (y - cy) ** 2 <= r * r:
                    top = 0.12 if y < cy else 0.0
                    px[x, y] = _shade(base_rgb, f + top + rng.uniform(-0.03, 0.03))
    return img


def generate_dust(base_rgb, rng):
    """Pó: montinho em fundo transparente, mais claro em cima e mais escuro embaixo."""
    img = Image.new("RGBA", (16, 16), (0, 0, 0, 0))
    px = img.load()
    for y in range(6, 14):
        half = int((y - 5) * 0.85) + 1
        for x in range(8 - half, 8 + half):
            if 0 <= x < 16:
                f = 1.15 - (y - 6) * 0.06 + rng.uniform(-0.1, 0.1)
                px[x, y] = _shade(base_rgb, f)
    for _ in range(4):  # grãos soltos
        px[rng.randint(2, 13), rng.randint(11, 14)] = _shade(base_rgb, 0.8)
    return img


def generate_extra_textures(el):
    """Bloco de metal, bloco bruto e pó. As versões manuais de textures_true/ são copiadas
    pelo sync_textures.py; aqui só preenchemos o que falta ou está corrompido."""
    symbol, base_rgb = el["symbol"], el["rgb"]
    rng = random.Random(symbol)  # determinístico: o mesmo elemento sempre gera a mesma textura
    outputs = [
        (os.path.join(OUTPUT_DIR_BLOCK, f"{symbol}_block.png"), generate_metal_block),
        (os.path.join(OUTPUT_DIR_BLOCK, f"raw_{symbol}_block.png"), generate_raw_block),
        (os.path.join(OUTPUT_DIR_ITEM, f"{symbol}_dust.png"), generate_dust),
    ]
    for path, gen in outputs:
        if should_write(path):
            print(f"[EXTRA][AUTO] Generating {os.path.basename(path)}")
            gen(base_rgb, rng).save(path)


def process_element(el):
    symbol = el["symbol"]
    name = el["name"]
    base_rgb = el["rgb"]
    
    # --- RAW ITEM (raw_{symbol}.png) ---
    raw_output_path = os.path.join(OUTPUT_DIR_ITEM, f"raw_{symbol}.png")
    raw_checks = [
        f"raw_{symbol}.png", f"raw_{name}.png", 
        f"raw_{symbol}_ore.png", f"raw_{name}_ore.png"
    ]
    for k, v in NAME_TO_SYMBOL.items():
        if v == symbol:
            raw_checks.append(f"raw_{k}.png")
            if k.endswith("_ore"): raw_checks.append(f"raw_{k}")
            raw_checks.append(f"{k}.png")

    manual_raw = find_manual_texture(MANUAL_DIR_RAW, raw_checks)
    
    if manual_raw:
        shutil.copy(manual_raw, raw_output_path)
        print(f"[RAW][MANUAL] Copied {manual_raw} -> raw_{symbol}.png")
    else:
        # Generate Raw Item
        if img_template:
            print(f"[RAW][AUTO] Generating raw_{symbol}.png")
            # Just save the overlay
            overlay = generate_recolored_overlay(base_rgb, sorted_colors, color_map, pixels_template, img_template.width, img_template.height)
            overlay.save(raw_output_path)
        else:
            print(f"[RAW][SKIP] Template missing for raw_{symbol}.png")

    # --- STONE ORE BLOCK ({symbol}_ore.png) ---
    ore_output_path = os.path.join(OUTPUT_DIR_BLOCK, f"{symbol}_ore.png")
    ore_checks = [
        f"{symbol}_ore.png", f"{name}_ore.png",
        f"{symbol}.png", f"{name}.png"
    ]
    for k, v in NAME_TO_SYMBOL.items():
        if v == symbol:
            ore_checks.append(f"{k}.png")
            ore_checks.append(f"{k}")

    manual_ore = find_manual_texture(MANUAL_DIR_ORE, ore_checks)
    
    if manual_ore:
        shutil.copy(manual_ore, ore_output_path)
        print(f"[ORE][MANUAL] Copied {manual_ore} -> {symbol}_ore.png")
    else:
        if img_template:
            print(f"[ORE][AUTO] Generating {symbol}_ore.png")
            bg = generate_background(16, 16, (128, 128, 128)) # Stone
            overlay = generate_recolored_overlay(base_rgb, sorted_colors, color_map, pixels_template, 16, 16)
            bg.alpha_composite(overlay)
            bg.save(ore_output_path)

    # --- DEEPSLATE ORE BLOCK (deepslate_{symbol}_ore.png) ---
    if symbol not in NO_DEEPSLATE_ORE:
        deepslate_output_path = os.path.join(OUTPUT_DIR_BLOCK, f"deepslate_{symbol}_ore.png")
        deepslate_checks = [
            f"deepslate_{symbol}_ore.png", f"deepslate_{name}_ore.png",
        ]
        manual_deepslate = find_manual_texture(MANUAL_DIR_ORE, deepslate_checks)

        if manual_deepslate:
            shutil.copy(manual_deepslate, deepslate_output_path)
            print(f"[DEEPSLATE][MANUAL] Copied {manual_deepslate} -> deepslate_{symbol}_ore.png")
        else:
            if img_template:
                print(f"[DEEPSLATE][AUTO] Generating deepslate_{symbol}_ore.png")
                bg = generate_background(16, 16, (60, 60, 60))
                overlay = generate_recolored_overlay(base_rgb, sorted_colors, color_map, pixels_template, 16, 16)
                bg.alpha_composite(overlay)
                bg.save(deepslate_output_path)
            elif manual_ore:
                shutil.copy(manual_ore, deepslate_output_path)
                print(f"[DEEPSLATE][COPY] Copied {manual_ore} -> deepslate_{symbol}_ore.png")

    # --- INGOT ITEM ({symbol}_ingot.png) ---
    ingot_output_path = os.path.join(OUTPUT_DIR_ITEM, f"{symbol}_ingot.png")
    ingot_checks = [
        f"{symbol}_ingot.png", f"{name}_ingot.png",
        f"{symbol}.png", f"{name}.png" # risky if just 'name.png', but prioritized by folder
    ]
    for k, v in NAME_TO_SYMBOL.items():
        if v == symbol:
             if "_ore" in k:
                 ingot_checks.append(f"{k.replace('_ore', '_ingot')}.png")
                 ingot_checks.append(f"{k.replace('_ore', '')}.png")
             else:
                 ingot_checks.append(f"{k}.png")

    manual_ingot = find_manual_texture(MANUAL_DIR_INGOT, ingot_checks)
    
    if manual_ingot:
        shutil.copy(manual_ingot, ingot_output_path)
        print(f"[INGOT][MANUAL] Copied {manual_ingot} -> {symbol}_ingot.png")
    else:
        # Generate Ingot Item (Placeholder using overlay)
        if img_template:
             print(f"[INGOT][AUTO] Generating {symbol}_ingot.png")
             overlay = generate_recolored_overlay(base_rgb, sorted_colors, color_map, pixels_template, img_template.width, img_template.height)
             overlay.save(ingot_output_path)
        else:
             print(f"[INGOT][SKIP] Template missing for {symbol}_ingot.png")



print(f"{len(elements)} elementos encontrados em {JAVA_FILE}")
for el in elements:
    if not ONLY_MISSING:
        process_element(el)
    generate_extra_textures(el)

print("Processo concluído!")
