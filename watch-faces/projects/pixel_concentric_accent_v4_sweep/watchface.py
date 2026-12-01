"""High-level watchface definition (auto-decompiled from .bin).

Edit coordinates, sources, bindings, or swap PNGs in assets/, then compile back to .bin.
"""

from cmf_watch_utils.wf_dsl import (
    AssetRef, Bind, Cond, Group, Hand, Image, Number, RawNode, Screen, Watchface,
)

watchface = Watchface(
    name='pixel_concentric_accent',
    header_flags=0x00000001,
    main=Screen(
        preview='assets/000_preview_RGB565+A8.png',
        preview_cf='RGB565+A8',
        elements=[
            Number(x=171, y=187, source='hour', fmt='02d', param=12, flags=1, cf='RGB565+A8', digits=['assets/001_digit_RGB565+A8.png', 'assets/002_digit_RGB565+A8.png', 'assets/003_digit_RGB565+A8.png', 'assets/004_digit_RGB565+A8.png', 'assets/005_digit_RGB565+A8.png', 'assets/006_digit_RGB565+A8.png', 'assets/007_digit_RGB565+A8.png', 'assets/008_digit_RGB565+A8.png', 'assets/009_digit_RGB565+A8.png', 'assets/010_digit_RGB565+A8.png']),
            Hand(x=0, y=0, source='hand_second', pivot=(233, 233), src='assets/011_hand_RGB565+A8.png', cf='RGB565+A8'),
            Hand(x=76, y=81, source='hand_minute', pivot=(157, 152), src='assets/012_hand_RGB565+A8.png', align=0, cf='RGB565+A8'),
            Image(x=309, y=193, src='assets/013_image_RGB565+A8.png', source='hour', flags=1, cf='RGB565+A8'),
            Image(x=309, y=193, src='assets/014_image_RGB565+A8.png', align=4, cf='RGB565+A8'),
            Number(x=324, y=215, source='day', fmt='02d', cf='RGB565+A8', digits=['assets/015_digit_RGB565+A8.png', 'assets/016_digit_RGB565+A8.png', 'assets/017_digit_RGB565+A8.png', 'assets/018_digit_RGB565+A8.png', 'assets/019_digit_RGB565+A8.png', 'assets/020_digit_RGB565+A8.png', 'assets/021_digit_RGB565+A8.png', 'assets/022_digit_RGB565+A8.png', 'assets/023_digit_RGB565+A8.png', 'assets/024_digit_RGB565+A8.png']),
        ],
    ),
    aod=Screen(
        preview='assets/025_preview_RGB565.png',
        preview_cf='RGB565',
        elements=[
            Number(x=171, y=187, source='hour', fmt='02d', param=12, flags=1, cf='RGB565+A8', digits=['assets/001_digit_RGB565+A8.png', 'assets/002_digit_RGB565+A8.png', 'assets/003_digit_RGB565+A8.png', 'assets/004_digit_RGB565+A8.png', 'assets/005_digit_RGB565+A8.png', 'assets/006_digit_RGB565+A8.png', 'assets/007_digit_RGB565+A8.png', 'assets/008_digit_RGB565+A8.png', 'assets/009_digit_RGB565+A8.png', 'assets/010_digit_RGB565+A8.png']),
            Hand(x=76, y=81, source='hand_minute', pivot=(157, 152), src='assets/012_hand_RGB565+A8.png', align=0, cf='RGB565+A8'),
            Image(x=309, y=193, src='assets/013_image_RGB565+A8.png', flags=1, cf='RGB565+A8'),
            Image(x=309, y=193, src='assets/014_image_RGB565+A8.png', flags=1, cf='RGB565+A8'),
            Number(x=324, y=215, source='day', fmt='02d', cf='RGB565+A8', digits=['assets/015_digit_RGB565+A8.png', 'assets/016_digit_RGB565+A8.png', 'assets/017_digit_RGB565+A8.png', 'assets/018_digit_RGB565+A8.png', 'assets/019_digit_RGB565+A8.png', 'assets/020_digit_RGB565+A8.png', 'assets/021_digit_RGB565+A8.png', 'assets/022_digit_RGB565+A8.png', 'assets/023_digit_RGB565+A8.png', 'assets/024_digit_RGB565+A8.png']),
        ],
    ),
)
