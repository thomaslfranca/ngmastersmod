from PIL import Image
import os

input_path = "/home/thomas/Pictures/raw2.png"
output_path = "/home/thomas/Pictures/raw2.png"

try:
    img = Image.open(input_path)
    # Resize using Nearest Neighbor to preserve pixel art look if it's pixel art, 
    # or just to get a clean 16x16 without blurring if it's a larger image.
    # The user said "like raw_ore.png" which I know is 16x16.
    resized_img = img.resize((16, 16), Image.NEAREST)
    resized_img.save(output_path)
    print(f"Successfully resized {input_path} to 16x16 at {output_path}")
except Exception as e:
    print(f"Error resizing image: {e}")
