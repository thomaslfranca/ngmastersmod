from PIL import Image
import os

files = [
    "textures_true/raw/raw_calcium_ore.png",
    "textures_true/ore/calcium_ore.png",
    "src/main/resources/assets/ngmastersmod/textures/item/raw_ca.png",
    "src/main/resources/assets/ngmastersmod/textures/block/ca_ore.png"
]

for f in files:
    if os.path.exists(f):
        img = Image.open(f)
        print(f"\nFile: {f}")
        print(f"Mode: {img.mode}")
        if img.mode == 'RGBA':
            extrema = img.getextrema()
            alpha_extrema = extrema[3]
            print(f"Alpha range: {alpha_extrema}")
            if alpha_extrema[0] == 255:
                print("WARNING: Fully opaque (no transparency detected in alpha channel)!")
            else:
                print("Contains transparency.")
        elif img.mode == 'RGB':
            print("WARNING: RGB mode (no alpha channel)!")
        else:
            print(f"Mode {img.mode}")

