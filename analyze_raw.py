from PIL import Image

def analyze(path):
    print(f"\n--- Analyzing: {path} ---")
    img = Image.open(path).convert("RGBA")
    colors = img.getcolors(maxcolors=10000)
    if not colors:
        print("Too many colors to list.")
        return
    
    unique_colors = [c[1] for c in colors if c[1][3] > 0]
    print(f"Unique colors (non-transparent): {len(unique_colors)}")
    
    # Sort by luminance
    def get_lum(c): return 0.299*c[0] + 0.587*c[1] + 0.114*c[2]
    unique_colors.sort(key=get_lum, reverse=True)
    
    for i, c in enumerate(unique_colors[:10]): # Show first 10
        print(f"Color {i+1}: {c}")
    if len(unique_colors) > 10:
        print("...")

analyze("/home/thomas/Pictures/raw.png")

