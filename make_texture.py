from PIL import Image
P = {'.':(0,0,0,0),'K':(43,28,18,255),'D':(78,50,30,255),'B':(112,74,43,255),
     'L':(143,100,60,255),'S':(184,154,108,255),'M':(150,150,145,255)}
G = ["................",
     "......KKKK......",
     ".....K....K.....",
     "...KKKKKKKKKK...",
     "..KLLLLLLLLLLK..",
     "..KLBBBBBBBBDK..",
     "..KBSBSBMBSBDK..",
     "..KDDDDMKMDDDK..",
     "..KBBBBBMBBBDK..",
     ".KKBKKKKKKKKDKK.",
     ".KDBKLLLLLBKDDK.",
     ".KDBKBSBSBDKDDK.",
     ".KDBKBBBBBDKDDK.",
     "..KBKDDDDDDKDK..",
     "..KKKKKKKKKKKK..",
     "................"]
assert len(G) == 16 and all(len(r) == 16 for r in G)
im = Image.new('RGBA', (16, 16))
for y, row in enumerate(G):
    for x, c in enumerate(row):
        im.putpixel((x, y), P[c])
im.save('src/main/resources/assets/survivalpack/textures/item/backpack.png')
im.resize((256, 256), Image.NEAREST).save('/tmp/preview.png')
