#!/usr/bin/env python3
# Test icon sets for nomac-icon-check.yml: three colours, every slot build.sh fills.   testicons.py <out dir>
import json, os, sys
from PIL import Image, ImageDraw
slots = [("iphone", 20, (2, 3)), ("iphone", 29, (2, 3)), ("iphone", 40, (2, 3)), ("iphone", 60, (2, 3)),
         ("ipad", 20, (1, 2)), ("ipad", 29, (1, 2)), ("ipad", 40, (1, 2)), ("ipad", 76, (1, 2)), ("ipad", 83.5, (2,)), ("ios-marketing", 1024, (1,))]
for name, colour in (("orange", (255, 140, 0)), ("purple", (128, 40, 200)), ("green", (20, 160, 60))):
    im = Image.new("RGB", (1024, 1024), colour); dr = ImageDraw.Draw(im)
    dr.ellipse((262, 262, 762, 762), fill="white"); dr.rectangle((452, 150, 572, 874), fill=colour)
    cat = os.path.join(sys.argv[1], name, "AppIcon.appiconset"); os.makedirs(cat, exist_ok=True); images = []
    for idiom, pt, scales in slots:
        for s in scales:
            f = f"icon-{idiom}-{pt}@{s}x.png"; im.resize((round(pt * s),) * 2, Image.LANCZOS).save(os.path.join(cat, f))
            images.append({"idiom": idiom, "size": f"{pt:g}x{pt:g}", "scale": f"{s}x", "filename": f})
    json.dump({"images": images, "info": {"version": 1, "author": "xcode"}}, open(os.path.join(cat, "Contents.json"), "w"))
