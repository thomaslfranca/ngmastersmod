import os
import shutil

SOURCE_BASE = "textures_true"
DEST_BASE = "src/main/resources/assets/ngmastersmod/textures"

NAME_TO_SYMBOL = {
    "Aluminium": "Al", "Calcium": "Ca", "Sodium": "Na", "Potassium": "K", "Magnesium": "Mg",
    "Titanium": "Ti", "Manganese": "Mn", "Barium": "Ba", "Strontium": "Sr", "Zirconium": "Zr",
    "Vanadium": "V", "Chromium": "Cr", "Nickel": "Ni", "Zinc": "Zn", "Cobalt": "Co",
    "Lead": "Pb", "Gallium": "Ga", "Thallium": "Tl", "Bismuth": "Bi", "Indium": "In",
    "Tin": "Sn", "Cadmium": "Cd", "Antimony": "Sb", "Mercury": "Hg", "Silver": "Ag",
    "Palladium": "Pd", "Platinum": "Pt", "Rhodium": "Rh", "Ruthenium": "Ru",
    "Yttrium": "Y", "Lanthanum": "La", "Cerium": "Ce", "Praseodymium": "Pr", "Neodymium": "Nd",
    "Samarium": "Sm", "Europium": "Eu", "Gadolinium": "Gd", "Terbium": "Tb", "Dysprosium": "Dy",
    "Holmium": "Ho", "Erbium": "Er", "Thulium": "Tm", "Ytterbium": "Yb", "Lutetium": "Lu",
    "Scandium": "Sc", "Hafnium": "Hf", "Tantalum": "Ta", "Tungsten": "W", "Rhenium": "Re",
    "Osmium": "Os", "Iridium": "Ir", "Molybdenum": "Mo", "Niobium": "Nb", "Germanium": "Ge",
    "Arsenic": "As", "Rubidium": "Rb", "Cesium": "Cs", "Caesium": "Cs", "Radium": "Ra",
    "Thorium": "Th", "Protactinium": "Pa", "Uranium": "U",
}

TOOL_SUFFIXES = ("pickaxe", "shovel", "sword", "axe", "hoe")
SORTED_NAMES = sorted(NAME_TO_SYMBOL.keys(), key=len, reverse=True)


def ensure_dir(path):
    os.makedirs(path, exist_ok=True)


def copy_file(src, dest):
    print(f"Copying {src} -> {dest}")
    shutil.copy2(src, dest)


def is_deepslate_ore(filename_lower):
    if "no_deepslate" in filename_lower or "no-deepslate" in filename_lower:
        return False
    return filename_lower.startswith("deepslate_")


def match_symbol(filename_lower):
    if "laterite" in filename_lower or "dysprosium" in filename_lower:
        return "dy"
    if "iridium" in filename_lower:
        return "ir"
    if "rhodium" in filename_lower:
        return "rh"
    if "salt" in filename_lower or "sodium" in filename_lower:
        return "na"

    for name in SORTED_NAMES:
        if name.lower() in filename_lower:
            return NAME_TO_SYMBOL[name].lower()
    return None


def sync_ores():
    ore_dir = os.path.join(SOURCE_BASE, "ore")
    if not os.path.exists(ore_dir):
        return

    dest_block = os.path.join(DEST_BASE, "block")
    for filename in os.listdir(ore_dir):
        if filename.startswith("."):
            continue

        name_lower = filename.lower()
        symbol = match_symbol(name_lower)
        if not symbol:
            print(f"Warning: could not map ore '{filename}'")
            continue

        if is_deepslate_ore(name_lower):
            dest_name = f"deepslate_{symbol}_ore.png"
        else:
            dest_name = f"{symbol}_ore.png"

        copy_file(
            os.path.join(ore_dir, filename),
            os.path.join(dest_block, dest_name),
        )


def sync_raw_items():
    raw_dir = os.path.join(SOURCE_BASE, "raw")
    if not os.path.exists(raw_dir):
        return

    dest_item = os.path.join(DEST_BASE, "item")
    for filename in os.listdir(raw_dir):
        if filename.startswith("."):
            continue

        name_lower = filename.lower()
        symbol = match_symbol(name_lower)
        if not symbol:
            print(f"Warning: could not map raw item '{filename}'")
            continue

        copy_file(
            os.path.join(raw_dir, filename),
            os.path.join(dest_item, f"raw_{symbol}.png"),
        )


def sync_ingots():
    ingot_dir = os.path.join(SOURCE_BASE, "ingot")
    if not os.path.exists(ingot_dir):
        return

    dest_item = os.path.join(DEST_BASE, "item")
    for filename in os.listdir(ingot_dir):
        if filename.startswith("."):
            continue

        name_lower = filename.lower()
        symbol = match_symbol(name_lower)
        if not symbol:
            print(f"Warning: could not map ingot '{filename}'")
            continue

        copy_file(
            os.path.join(ingot_dir, filename),
            os.path.join(dest_item, f"{symbol}_ingot.png"),
        )


def sync_metal_blocks():
    block_dir = os.path.join(SOURCE_BASE, "block")
    if not os.path.exists(block_dir):
        return

    dest_block = os.path.join(DEST_BASE, "block")
    for filename in os.listdir(block_dir):
        if filename.startswith("."):
            continue

        name_lower = filename.lower()
        symbol = match_symbol(name_lower)
        if not symbol:
            print(f"Warning: could not map metal block '{filename}'")
            continue

        copy_file(
            os.path.join(block_dir, filename),
            os.path.join(dest_block, f"{symbol}_block.png"),
        )


def sync_raw_blocks():
    raw_block_dir = os.path.join(SOURCE_BASE, "raw_block")
    if not os.path.exists(raw_block_dir):
        return

    dest_block = os.path.join(DEST_BASE, "block")
    for filename in os.listdir(raw_block_dir):
        if filename.startswith("."):
            continue

        name_lower = filename.lower()
        symbol = match_symbol(name_lower)
        if not symbol:
            print(f"Warning: could not map raw block '{filename}'")
            continue

        copy_file(
            os.path.join(raw_block_dir, filename),
            os.path.join(dest_block, f"raw_{symbol}_block.png"),
        )


def sync_tools():
    tool_dir = os.path.join(SOURCE_BASE, "tool")
    if not os.path.exists(tool_dir):
        return

    dest_item = os.path.join(DEST_BASE, "item")
    for filename in os.listdir(tool_dir):
        if filename.startswith("."):
            continue

        name_lower = filename.lower()
        tool = next((suffix for suffix in TOOL_SUFFIXES if suffix in name_lower), None)
        if not tool:
            print(f"Warning: could not detect tool type in '{filename}'")
            continue

        symbol = match_symbol(name_lower)
        if not symbol:
            print(f"Warning: could not map tool '{filename}'")
            continue

        copy_file(
            os.path.join(tool_dir, filename),
            os.path.join(dest_item, f"{symbol}_{tool}.png"),
        )


def process_textures():
    print(f"Syncing textures from '{SOURCE_BASE}' to '{DEST_BASE}'...")

    if not os.path.exists(SOURCE_BASE):
        print(f"Error: Source directory '{SOURCE_BASE}' not found!")
        return

    ensure_dir(os.path.join(DEST_BASE, "block"))
    ensure_dir(os.path.join(DEST_BASE, "item"))

    sync_ores()
    sync_raw_items()
    sync_ingots()
    sync_metal_blocks()
    sync_raw_blocks()
    sync_tools()

    print("Sync complete.")


if __name__ == "__main__":
    process_textures()
