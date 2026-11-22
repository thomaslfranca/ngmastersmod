from PIL import Image

def remove_background(path, output_path):
    img = Image.open(path).convert("RGBA")
    datas = img.getdata()
    
    # Get background color from top-left
    bg_color = img.getpixel((0, 0))
    
    new_data = []
    threshold = 10 # Tolerance
    
    for item in datas:
        # Check if close to bg_color
        if abs(item[0] - bg_color[0]) < threshold and \
           abs(item[1] - bg_color[1]) < threshold and \
           abs(item[2] - bg_color[2]) < threshold:
            new_data.append((255, 255, 255, 0)) # Transparent
        else:
            new_data.append(item)
            
    img.putdata(new_data)
    img.save(output_path)
    print(f"Saved cleaned image to {output_path}")

remove_background("scripts/templates/raw_ore.png", "scripts/templates/raw_ore_clean.png")
