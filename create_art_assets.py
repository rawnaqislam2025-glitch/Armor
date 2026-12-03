from PIL import Image, ImageDraw, ImageFilter
from pathlib import Path
import random, math

ROOT = Path(__file__).parent / 'src/main/resources/assets'
ARMOR_DIR = ROOT / 'minecraft/textures/models/armor'
ITEM_DIR = ROOT / 'infinityarmor/textures/item'
ARMOR_DIR.mkdir(parents=True, exist_ok=True)
ITEM_DIR.mkdir(parents=True, exist_ok=True)

NAVY = (5, 8, 28, 255)
DEEP = (10, 15, 48, 255)
INDIGO = (31, 28, 91, 255)
VIOLET = (89, 44, 139, 255)
CYAN = (55, 236, 255, 255)
ICE = (180, 250, 255, 255)
MAGENTA = (255, 68, 211, 255)
GOLD = (255, 211, 105, 255)
SILVER = (191, 219, 255, 255)


def draw_uv_panel(img, box, seed, accent=CYAN, alt=MAGENTA):
    x0, y0, x1, y1 = box
    d = ImageDraw.Draw(img)
    w, h = x1-x0, y1-y0
    d.rectangle((x0, y0, x1-1, y1-1), fill=NAVY)
    # Layered, beveled frame.
    d.rectangle((x0, y0, x1-1, y1-1), outline=GOLD, width=1)
    if w > 5 and h > 5:
        d.rectangle((x0+1, y0+1, x1-2, y1-2), outline=accent, width=1)
    # Midnight-to-indigo stepped plating.
    for y in range(y0+2, y1-2):
        c = (DEEP[0], DEEP[1], min(255, 35 + (y-y0)*6), 255)
        d.line((x0+2, y, x1-3, y), fill=c)
    # Central nebula shards / facets.
    midx, midy = (x0+x1)//2, (y0+y1)//2
    d.polygon([(x0+3,y0+3),(midx, y0+2),(x1-3,midy),(midx+1,y1-3),(x0+2,midy)], fill=INDIGO)
    d.line((x0+3,y1-3,x1-4,y0+3), fill=alt, width=1)
    d.line((x0+3,midy,x1-4,midy), fill=accent, width=1)
    # Tiny stars and controlled pixel sparks.
    rng = random.Random(seed)
    for _ in range(max(3, w*h//15)):
        x = rng.randrange(x0+2, x1-2)
        y = rng.randrange(y0+2, y1-2)
        color = rng.choice([ICE, accent, alt, SILVER])
        d.point((x,y), fill=color)
    # Gold corner inlays.
    for x, y in [(x0+2,y0+2),(x1-3,y0+2),(x0+2,y1-3),(x1-3,y1-3)]:
        d.point((x,y), fill=GOLD)


def draw_layer1():
    img = Image.new('RGBA', (64,32), (0,0,0,0))
    # Main custom model texture zones.
    panels = [
        ((0,0,16,16), 11, CYAN, MAGENTA),
        ((16,0,32,16), 12, MAGENTA, CYAN),
        ((32,0,48,16), 13, CYAN, GOLD),
        ((48,0,64,16), 18, MAGENTA, CYAN),
        ((0,16,16,32), 14, MAGENTA, CYAN),
        ((16,16,40,32), 15, CYAN, MAGENTA),
        ((40,16,56,32), 16, GOLD, CYAN),
        ((56,16,64,32), 17, MAGENTA, GOLD),
    ]
    for box, seed, ac, al in panels:
        draw_uv_panel(img, box, seed, ac, al)
    d = ImageDraw.Draw(img)
    # Crystal veins and constellation lines on the principal chest region.
    d.line((18,28,25,19,31,28,38,19), fill=ICE, width=1)
    d.line((20,30,28,22,36,30), fill=MAGENTA, width=1)
    d.rectangle((27,22,29,24), fill=GOLD)
    d.rectangle((27,22,28,23), fill=ICE)
    # Feather-edge highlights across the wing atlas.
    for i in range(5):
        x = 49 + i*2
        d.line((x,2,x+1,12), fill=CYAN if i%2==0 else MAGENTA, width=1)
        d.point((x,1), fill=GOLD)
    return img


def draw_layer2():
    img = Image.new('RGBA', (64,32), (0,0,0,0))
    panels = [
        ((0,0,16,16), 31, MAGENTA, CYAN),
        ((16,0,32,16), 32, CYAN, GOLD),
        ((0,16,16,32), 33, CYAN, MAGENTA),
        ((16,16,40,32), 34, MAGENTA, CYAN),
    ]
    for box, seed, ac, al in panels:
        draw_uv_panel(img, box, seed, ac, al)
    d = ImageDraw.Draw(img)
    # Two luminous vertical leg channels and knee diamonds.
    for x in (4, 11):
        d.line((x,17,x,30), fill=CYAN, width=1)
        d.line((x+1,18,x+1,29), fill=GOLD, width=1)
    for x in (5, 11):
        d.polygon([(x,21),(x+2,23),(x,25),(x-2,23)], fill=MAGENTA)
        d.point((x,23), fill=ICE)
    d.line((18,19,37,30), fill=CYAN, width=1)
    d.line((18,30,37,19), fill=MAGENTA, width=1)
    return img


draw_layer1().save(ARMOR_DIR / 'infinity_layer_1.png')
draw_layer2().save(ARMOR_DIR / 'infinity_layer_2.png')

# High-resolution pixel-art inventory icons.
def star(d, x, y, r, color):
    d.line((x-r,y,x+r,y), fill=color, width=1)
    d.line((x,y-r,x,y+r), fill=color, width=1)
    d.point((x,y), fill=(255,255,255,255))


def make_icon(kind):
    S = 64
    img = Image.new('RGBA', (S,S), (0,0,0,0))
    glow = Image.new('RGBA', (S,S), (0,0,0,0))
    gd = ImageDraw.Draw(glow)
    # A large, subtle cosmic halo behind each item.
    gd.ellipse((5,5,59,59), outline=(45,190,255,55), width=4)
    gd.ellipse((10,10,54,54), outline=(208,55,238,50), width=2)
    glow = glow.filter(ImageFilter.GaussianBlur(5))
    img.alpha_composite(glow)
    d = ImageDraw.Draw(img)
    # Faceted background shard.
    d.polygon([(32,3),(57,17),(60,44),(32,61),(4,44),(7,17)], fill=(7,12,39,210), outline=(78,104,211,255))
    d.polygon([(32,7),(53,19),(55,42),(32,56),(9,42),(11,19)], outline=(45,213,255,180))
    random.seed({'helmet':7,'chestplate':8,'leggings':9,'boots':10}[kind])
    for _ in range(22):
        star(d, random.randint(8,56), random.randint(8,56), random.choice([1,1,2]), random.choice([CYAN,MAGENTA,ICE,GOLD]))

    if kind == 'chestplate':
        # Wide wing silhouette first, then the cuirass.
        d.polygon([(28,23),(19,14),(7,13),(12,23),(5,31),(17,29),(23,37)], fill=(23,49,111,255), outline=GOLD)
        d.polygon([(36,23),(45,14),(57,13),(52,23),(59,31),(47,29),(41,37)], fill=(23,49,111,255), outline=GOLD)
        for side in (-1,1):
            cx = 17 if side<0 else 47
            for i in range(4):
                x = cx + side*i*2
                y = 19+i*3
                d.line((x,y,x+side*3,y+8), fill=CYAN if i%2==0 else MAGENTA, width=2)
                d.line((x+side*3,y+8,x+side*1,y+13), fill=GOLD, width=1)
        d.polygon([(20,19),(44,19),(49,35),(42,49),(32,55),(22,49),(15,35)], fill=(13,24,68,255), outline=ICE)
        d.polygon([(21,22),(43,22),(45,35),(39,46),(32,51),(25,46),(19,35)], fill=(42,44,130,255), outline=CYAN)
        d.line((23,27,32,35,41,27), fill=GOLD, width=2)
        d.polygon([(32,28),(38,36),(32,44),(26,36)], fill=(255,74,218,255), outline=ICE)
        d.polygon([(32,31),(35,36),(32,41),(29,36)], fill=(125,250,255,255))
        d.line((22,44,32,49,42,44), fill=GOLD, width=2)
    elif kind == 'helmet':
        d.polygon([(14,24),(19,12),(32,7),(45,12),(50,24),(46,45),(32,54),(18,45)], fill=(13,22,66,255), outline=GOLD)
        d.polygon([(18,24),(22,15),(32,11),(42,15),(46,24),(42,42),(32,49),(22,42)], fill=(40,51,131,255), outline=CYAN)
        d.polygon([(22,26),(32,19),(42,26),(41,31),(32,33),(23,31)], fill=(8,14,43,255), outline=MAGENTA)
        d.line((23,28,30,30), fill=ICE, width=2); d.line((34,30,41,28), fill=ICE, width=2)
        d.polygon([(28,14),(32,4),(36,14),(32,20)], fill=GOLD, outline=ICE)
        d.polygon([(18,20),(8,12),(13,28),(19,31)], fill=(23,74,141,255), outline=CYAN)
        d.polygon([(46,20),(56,12),(51,28),(45,31)], fill=(23,74,141,255), outline=CYAN)
    elif kind == 'leggings':
        d.polygon([(18,12),(46,12),(49,27),(42,33),(40,54),(34,58),(31,37),(28,58),(22,54),(20,33),(15,27)], fill=(17,27,75,255), outline=GOLD)
        d.polygon([(20,15),(31,15),(30,32),(23,34),(20,28)], fill=(47,61,146,255), outline=CYAN)
        d.polygon([(33,15),(44,15),(44,28),(41,34),(34,32)], fill=(47,61,146,255), outline=CYAN)
        d.line((21,34,25,51,29,53), fill=MAGENTA, width=2)
        d.line((43,34,39,51,35,53), fill=MAGENTA, width=2)
        d.polygon([(32,19),(37,25),(32,31),(27,25)], fill=(255,211,105,255), outline=ICE)
    else:  # boots
        d.polygon([(16,12),(29,12),(30,38),(34,43),(49,45),(53,54),(48,59),(13,59),(9,54),(14,47),(20,42)], fill=(16,26,72,255), outline=GOLD)
        d.polygon([(18,15),(27,15),(27,39),(33,47),(46,49),(47,54),(16,54),(17,48),(22,41)], fill=(49,62,144,255), outline=CYAN)
        d.line((20,22,27,22), fill=MAGENTA, width=2)
        d.line((23,30,28,30), fill=GOLD, width=2)
        d.polygon([(32,44),(37,49),(32,53),(27,49)], fill=(67,245,255,255), outline=ICE)
        d.line((14,57,49,57), fill=GOLD, width=2)

    # Small bright glints over the metal.
    star(d, 32, 8, 2, ICE)
    d.point((13,38), fill=MAGENTA); d.point((50,38), fill=CYAN)
    return img

for name in ('helmet','chestplate','leggings','boots'):
    make_icon(name).save(ITEM_DIR / f'infinity_{name}.png')

print('Generated 64x32 armor atlases and four 64x64 Infinity Armor item icons.')
