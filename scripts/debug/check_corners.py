from PIL import Image

def check_corners(path):
    try:
        img = Image.open(path).convert("RGBA")
        width, height = img.size
        corners = [
            (0, 0), (width-1, 0), (0, height-1), (width-1, height-1)
        ]
        print(f"\n--- {path} ---")
        for x, y in corners:
            pixel = img.getpixel((x, y))
            print(f"Pixel at ({x}, {y}): {pixel}")
    except Exception as e:
        print(f"Error reading {path}: {e}")

check_corners("textures_true/ore/calcium_ore.png")
check_corners("scripts/templates/raw_ore.png")

