"""High-level watchface definition (auto-decompiled from .bin).

Edit coordinates, sources, bindings, or swap PNGs in assets/, then compile back to .bin.
"""

from cmf_watch_utils.wf_dsl import (
    AssetRef, Bind, Cond, Group, Hand, Image, Number, RawNode, Screen, Watchface,
)

watchface = Watchface(
    name='Pixel Esq v2',
    header_flags=0x00000001,
    main=Screen(
        preview='assets/000_preview_RGB565.png',
        preview_cf='RGB565',
        elements=[
            Group(
                frame=(-123, -110, 712, 652),
                elements=[
                    Number(x=175, y=153, source=2, fmt='2d', param=100000, cf='RGB565+A8', digits=['assets/001_digit_RGB565+A8.png', 'assets/002_digit_RGB565+A8.png', 'assets/003_digit_RGB565+A8.png', 'assets/004_digit_RGB565+A8.png', 'assets/005_digit_RGB565+A8.png', 'assets/006_digit_RGB565+A8.png', 'assets/007_digit_RGB565+A8.png', 'assets/008_digit_RGB565+A8.png', 'assets/009_digit_RGB565+A8.png', 'assets/010_digit_RGB565+A8.png']),
                    Number(x=302, y=153, source=3, fmt='2d', param=100000, cf='RGB565+A8', digits=['assets/001_digit_RGB565+A8.png', 'assets/002_digit_RGB565+A8.png', 'assets/003_digit_RGB565+A8.png', 'assets/004_digit_RGB565+A8.png', 'assets/005_digit_RGB565+A8.png', 'assets/006_digit_RGB565+A8.png', 'assets/007_digit_RGB565+A8.png', 'assets/008_digit_RGB565+A8.png', 'assets/009_digit_RGB565+A8.png', 'assets/010_digit_RGB565+A8.png']),
                    Number(x=175, y=310, source=12, fmt='2d', param=100000, cf='RGB565+A8', digits=['assets/011_digit_RGB565+A8.png', 'assets/012_digit_RGB565+A8.png', 'assets/013_digit_RGB565+A8.png', 'assets/014_digit_RGB565+A8.png', 'assets/015_digit_RGB565+A8.png', 'assets/016_digit_RGB565+A8.png', 'assets/017_digit_RGB565+A8.png', 'assets/018_digit_RGB565+A8.png', 'assets/019_digit_RGB565+A8.png', 'assets/020_digit_RGB565+A8.png']),
                    Number(x=309, y=312, source=13, fmt='2d', param=100000, cf='RGB565+A8', digits=['assets/021_digit_RGB565+A8.png', 'assets/022_digit_RGB565+A8.png', 'assets/023_digit_RGB565+A8.png', 'assets/024_digit_RGB565+A8.png', 'assets/025_digit_RGB565+A8.png', 'assets/026_digit_RGB565+A8.png', 'assets/027_digit_RGB565+A8.png', 'assets/028_digit_RGB565+A8.png', 'assets/029_digit_RGB565+A8.png', 'assets/030_digit_RGB565+A8.png']),
                ],
            ),
            Image(x=318, y=318, src='assets/031_sec_circle_RGB565+A8.png', cf='RGB565+A8'),
            Number(x=335, y=341, source=17, fmt='02d', param=100000, flags=1, align=4, cf='RGB565+A8', digits=['assets/032_sec_digit_RGB565+A8.png', 'assets/033_sec_digit_RGB565+A8.png', 'assets/034_sec_digit_RGB565+A8.png', 'assets/035_sec_digit_RGB565+A8.png', 'assets/036_sec_digit_RGB565+A8.png', 'assets/037_sec_digit_RGB565+A8.png', 'assets/038_sec_digit_RGB565+A8.png', 'assets/039_sec_digit_RGB565+A8.png', 'assets/040_sec_digit_RGB565+A8.png', 'assets/041_sec_digit_RGB565+A8.png']),
            Number(x=24, y=198, source=23, fmt='02d', param=100000, flags=1, align=4, cf='RGB565+A8', digits=['assets/042_date_digit_RGB565+A8.png', 'assets/043_date_digit_RGB565+A8.png', 'assets/044_date_digit_RGB565+A8.png', 'assets/045_date_digit_RGB565+A8.png', 'assets/046_date_digit_RGB565+A8.png', 'assets/047_date_digit_RGB565+A8.png', 'assets/048_date_digit_RGB565+A8.png', 'assets/049_date_digit_RGB565+A8.png', 'assets/050_date_digit_RGB565+A8.png', 'assets/051_date_digit_RGB565+A8.png']),
            Number(x=10, y=232, source=24, fmt='01d', param=100000, flags=1, align=4, cf='RGB565+A8', digits=['assets/052_day_SUN_RGB565+A8.png', 'assets/053_day_MON_RGB565+A8.png', 'assets/054_day_TUE_RGB565+A8.png', 'assets/055_day_WED_RGB565+A8.png', 'assets/056_day_THU_RGB565+A8.png', 'assets/057_day_FRI_RGB565+A8.png', 'assets/058_day_SAT_RGB565+A8.png']),
        ],
    ),
)
