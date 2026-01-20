import os
import shutil

# Configuration
SOURCE_BASE = "/home/thomas/projects/textures"
DEST_BASE = "src/main/resources/assets/ngmastersmod/textures"

# Mapping: Source Name Part -> Target Symbol
# This assumes files are named like "aluminium_ore.png" or "raw_aluminium.png"
NAME_MAP = {
    "aluminium": "al",
    "calcium": "ca",
    "magnesium": "mg",
    "potassium": "k",
    "sodium": "na",
    "titanium": "ti",
    "Salt (raw_sodium)": "na" # Special case
}

def copy_file(src_path, dest_path):
    if os.path.exists(src_path):
        print(f"Copying {src_path} -> {dest_path}")
        shutil.copy(src_path, dest_path)
    else:
        print(f"Warning: Source not found: {src_path}")

# 1. Process Ores
src_ore_dir = os.path.join(SOURCE_BASE, "ore")
dest_block_dir = os.path.join(DEST_BASE, "block")

if os.path.exists(src_ore_dir):
    for filename in os.listdir(src_ore_dir):
        # Determine target symbol
        target_symbol = None
        for name, symbol in NAME_MAP.items():
            if name in filename.lower():
                target_symbol = symbol
                break
        
        if target_symbol:
            # Construct target filename
            # e.g. deepslate_aluminium_ore.png -> deepslate_al_ore.png
            # e.g. aluminium_ore.png -> al_ore.png
            
            # Simple replace logic might be risky, but let's try strict pattern matching first
            new_filename = filename.lower().replace(name, target_symbol)
            
            # Special case for "Salt" if it appeared here (unlikely for ore)
            
            dest_path = os.path.join(dest_block_dir, new_filename)
            src_path = os.path.join(src_ore_dir, filename)
            copy_file(src_path, dest_path)

# 2. Process Raw Items
src_raw_dir = os.path.join(SOURCE_BASE, "raw")
dest_item_dir = os.path.join(DEST_BASE, "item")

if os.path.exists(src_raw_dir):
    for filename in os.listdir(src_raw_dir):
        # Special Case: Salt
        if "Salt (raw_sodium)" in filename:
            dest_path = os.path.join(dest_item_dir, "raw_na.png")
            src_path = os.path.join(src_raw_dir, filename)
            copy_file(src_path, dest_path)
            continue

        # Normal cases
        target_symbol = None
        for name, symbol in NAME_MAP.items():
            if name == "Salt (raw_sodium)": continue
            if name in filename.lower():
                target_symbol = symbol
                break
        
        if target_symbol:
            # e.g. raw_aluminium.png -> raw_al.png
            # e.g. raw_calcium_ore.png -> raw_ca.png (we want to remove _ore if it exists in raw items usually, but let's check standard naming)
            # Standard raw item name: raw_{symbol}.png
            
            new_filename = f"raw_{target_symbol}.png"
            dest_path = os.path.join(dest_item_dir, new_filename)
            src_path = os.path.join(src_raw_dir, filename)
            copy_file(src_path, dest_path)

print("External texture copy complete.")
