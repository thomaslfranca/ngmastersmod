from PIL import Image

img_path = "/home/thomas/Pictures/raw2.png"
img = Image.open(img_path).convert("RGBA")

# Pega cores unicas
colors = img.getcolors(maxcolors=256)

# Ordena por brilho (luminância) para tentar adivinhar o que é sombra e o que é luz
# Formula de luminância: 0.299R + 0.587G + 0.114B
def get_luminance(c):
    return 0.299*c[0] + 0.587*c[1] + 0.114*c[2]

# Remove pixels totalmente transparentes da contagem
unique_colors = [c[1] for c in colors if c[1][3] > 0]
unique_colors.sort(key=get_luminance, reverse=True) # Do mais claro pro mais escuro

print(f"Found {len(unique_colors)} unique colors (excluding transparency).")
print("Palette (Brightest to Darkest):")
for i, c in enumerate(unique_colors):
    print(f"Level {i+1}: {c}")
