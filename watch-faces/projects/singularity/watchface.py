"""High-level watchface definition (auto-decompiled from .bin).

Edit coordinates, sources, bindings, or swap PNGs in assets/, then compile back to .bin.
"""

from cmf_watch_utils.wf_dsl import (
    AssetRef, Bind, Cond, Group, Hand, Image, Number, RawNode, Screen, Watchface,
)

watchface = Watchface(
    name='Singularity',
    header_flags=0x00000001,
    main=Screen(
        preview='assets/000_preview_RGB565.png',
        preview_cf='RGB565',
        elements=[
            Image(x=0, y=0, w=466, h=466, src='assets/001_image_RGB565.png', cf='RGB565'),
            Image(x=0, y=14, src='assets/002_image_RGB565+A8.png', flags=1, align=4, cf='RGB565+A8'),
            Image(x=0, y=84, src='assets/003_image_RGB565+A8.png', cf='RGB565+A8'),
            Number(x=148, y=164, source='hour', fmt='02d', param=12, cf='RGB565+A8', bind=Bind(Cond('is_24h', '==', 0)), digits=['assets/004_digit_RGB565+A8.png', 'assets/005_digit_RGB565+A8.png', 'assets/006_digit_RGB565+A8.png', 'assets/007_digit_RGB565+A8.png', 'assets/008_digit_RGB565+A8.png', 'assets/009_digit_RGB565+A8.png', 'assets/010_digit_RGB565+A8.png', 'assets/011_digit_RGB565+A8.png', 'assets/012_digit_RGB565+A8.png', 'assets/013_digit_RGB565+A8.png']),
            Number(x=148, y=164, source='minute', fmt='02d', param=24, cf='RGB565+A8', bind=Bind(Cond('is_24h', '==', 1)), digits=['assets/004_digit_RGB565+A8.png', 'assets/005_digit_RGB565+A8.png', 'assets/006_digit_RGB565+A8.png', 'assets/007_digit_RGB565+A8.png', 'assets/008_digit_RGB565+A8.png', 'assets/009_digit_RGB565+A8.png', 'assets/010_digit_RGB565+A8.png', 'assets/011_digit_RGB565+A8.png', 'assets/012_digit_RGB565+A8.png', 'assets/013_digit_RGB565+A8.png']),
            Image(x=226, y=164, src='assets/014_image_RGB565+A8.png', cf='RGB565+A8'),
            Number(x=240, y=164, source='day', fmt='02d', cf='RGB565+A8', digits=['assets/004_digit_RGB565+A8.png', 'assets/005_digit_RGB565+A8.png', 'assets/006_digit_RGB565+A8.png', 'assets/007_digit_RGB565+A8.png', 'assets/008_digit_RGB565+A8.png', 'assets/009_digit_RGB565+A8.png', 'assets/010_digit_RGB565+A8.png', 'assets/011_digit_RGB565+A8.png', 'assets/012_digit_RGB565+A8.png', 'assets/013_digit_RGB565+A8.png']),
            Image(x=177, y=274, src=['assets/015_image_RGB565+A8.png', 'assets/016_image_RGB565+A8.png', 'assets/017_image_RGB565+A8.png', 'assets/018_image_RGB565+A8.png', 'assets/019_image_RGB565+A8.png', 'assets/020_image_RGB565+A8.png', 'assets/021_image_RGB565+A8.png'], source='weekday', param=60, flags=1, align=4, cf='RGB565+A8'),
            Number(x=248, y=274, source='battery', fmt='02d', flags=1, align=4, cf='RGB565+A8', digits=['assets/022_digit_RGB565+A8.png', 'assets/023_digit_RGB565+A8.png', 'assets/024_digit_RGB565+A8.png', 'assets/025_digit_RGB565+A8.png', 'assets/026_digit_RGB565+A8.png', 'assets/027_digit_RGB565+A8.png', 'assets/028_digit_RGB565+A8.png', 'assets/029_digit_RGB565+A8.png', 'assets/030_digit_RGB565+A8.png', 'assets/031_digit_RGB565+A8.png']),
            Hand(x=115, y=114, source='hand_second', pivot=(118, 119), src='assets/032_hand_RGB565+A8.png', cf='RGB565+A8'),
            Hand(x=220, y=108, source='hand_second', pivot=(13, 125), src='assets/033_hand_RGB565+A8.png', flags=0, align=0, cf='RGB565+A8'),
        ],
    ),
    aod=Screen(
        preview='assets/034_preview_RGB565.png',
        preview_cf='RGB565',
        elements=[
            Image(x=0, y=0, w=466, h=466, src='assets/035_image_RGB565.png', cf='RGB565'),
            Number(x=148, y=164, source='hour', fmt='02d', param=12, cf='RGB565+A8', bind=Bind(Cond('is_24h', '==', 0)), digits=['assets/036_digit_RGB565+A8.png', 'assets/037_digit_RGB565+A8.png', 'assets/038_digit_RGB565+A8.png', 'assets/039_digit_RGB565+A8.png', 'assets/040_digit_RGB565+A8.png', 'assets/041_digit_RGB565+A8.png', 'assets/042_digit_RGB565+A8.png', 'assets/043_digit_RGB565+A8.png', 'assets/044_digit_RGB565+A8.png', 'assets/045_digit_RGB565+A8.png']),
            Number(x=148, y=164, source='minute', fmt='02d', param=24, cf='RGB565+A8', bind=Bind(Cond('is_24h', '==', 1)), digits=['assets/036_digit_RGB565+A8.png', 'assets/037_digit_RGB565+A8.png', 'assets/038_digit_RGB565+A8.png', 'assets/039_digit_RGB565+A8.png', 'assets/040_digit_RGB565+A8.png', 'assets/041_digit_RGB565+A8.png', 'assets/042_digit_RGB565+A8.png', 'assets/043_digit_RGB565+A8.png', 'assets/044_digit_RGB565+A8.png', 'assets/045_digit_RGB565+A8.png']),
            Image(x=226, y=164, src='assets/046_image_RGB565+A8.png', cf='RGB565+A8'),
            Number(x=240, y=164, source='day', fmt='02d', cf='RGB565+A8', digits=['assets/036_digit_RGB565+A8.png', 'assets/037_digit_RGB565+A8.png', 'assets/038_digit_RGB565+A8.png', 'assets/039_digit_RGB565+A8.png', 'assets/040_digit_RGB565+A8.png', 'assets/041_digit_RGB565+A8.png', 'assets/042_digit_RGB565+A8.png', 'assets/043_digit_RGB565+A8.png', 'assets/044_digit_RGB565+A8.png', 'assets/045_digit_RGB565+A8.png']),
        ],
    ),
)
