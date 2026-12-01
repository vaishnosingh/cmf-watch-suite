"""High-level watchface definition (auto-decompiled from .bin).

Edit coordinates, sources, bindings, or swap PNGs in assets/, then compile back to .bin.
"""

from cmf_watch_utils.wf_dsl import (
    AssetRef, Bind, Cond, Group, Hand, Image, Number, RawNode, Screen, Watchface,
)

watchface = Watchface(
    name='Pixel Dig',
    header_flags=0x00000001,
    main=Screen(
        preview='assets/000_preview_RGB565.png',
        preview_cf='RGB565',
        elements=[
            Image(x=-100, y=-25, src='assets/001_image_RGB565+A8.png', cf='RGB565+A8'),
            Group(
                frame=(-26, 6, 466, 466),
                elements=[
                    Image(x=166, y=211, src='assets/002_image_RGB565+A8.png', flags=1, align=4, cf='RGB565+A8'),
                    Number(x=184, y=196, source='day', fmt='02d', flags=1, align=4, cf='RGB565+A8', digits=['assets/003_digit_RGB565+A8.png', 'assets/004_digit_RGB565+A8.png', 'assets/005_digit_RGB565+A8.png', 'assets/006_digit_RGB565+A8.png', 'assets/007_digit_RGB565+A8.png', 'assets/008_digit_RGB565+A8.png', 'assets/009_digit_RGB565+A8.png', 'assets/010_digit_RGB565+A8.png', 'assets/011_digit_RGB565+A8.png', 'assets/012_digit_RGB565+A8.png']),
                    Number(x=52, y=196, source='month', fmt='02d', param=12, flags=1, align=4, cf='RGB565+A8', digits=['assets/013_digit_RGB565+A8.png', 'assets/014_digit_RGB565+A8.png', 'assets/015_digit_RGB565+A8.png', 'assets/016_digit_RGB565+A8.png', 'assets/017_digit_RGB565+A8.png', 'assets/018_digit_RGB565+A8.png', 'assets/019_digit_RGB565+A8.png', 'assets/020_digit_RGB565+A8.png', 'assets/021_digit_RGB565+A8.png', 'assets/022_digit_RGB565+A8.png']),
                ],
            ),
            Group(
                frame=(51, -8, 466, 466),
                elements=[
                    Number(x=69, y=337, source='weather_temp', fmt='02d', param=100000, flags=1, align=4, cf='RGB565+A8', digits=['assets/023_digit_RGB565+A8.png', 'assets/024_digit_RGB565+A8.png', 'assets/025_digit_RGB565+A8.png', 'assets/026_digit_RGB565+A8.png', 'assets/027_digit_RGB565+A8.png', 'assets/028_digit_RGB565+A8.png', 'assets/029_digit_RGB565+A8.png', 'assets/030_digit_RGB565+A8.png', 'assets/031_digit_RGB565+A8.png', 'assets/032_digit_RGB565+A8.png']),
                ],
            ),
            Group(
                frame=(-4, 3, 466, 466),
                elements=[
                    Number(x=131, y=118, source='battery', fmt='02d', param=100000, flags=1, align=4, cf='RGB565+A8', digits=['assets/033_digit_RGB565+A8.png', 'assets/034_digit_RGB565+A8.png', 'assets/035_digit_RGB565+A8.png', 'assets/036_digit_RGB565+A8.png', 'assets/037_digit_RGB565+A8.png', 'assets/038_digit_RGB565+A8.png', 'assets/039_digit_RGB565+A8.png', 'assets/040_digit_RGB565+A8.png', 'assets/041_digit_RGB565+A8.png', 'assets/042_digit_RGB565+A8.png']),
                    Number(x=120, y=93, source='weekday', fmt='01d', param=100000, flags=1, align=4, cf='RGB565+A8', digits=['assets/043_digit_RGB565+A8.png', 'assets/044_digit_RGB565+A8.png', 'assets/045_digit_RGB565+A8.png', 'assets/046_digit_RGB565+A8.png', 'assets/047_digit_RGB565+A8.png', 'assets/048_digit_RGB565+A8.png', 'assets/049_digit_RGB565+A8.png']),
                ],
            ),
            Group(
                frame=(-99, -44, 554, 554),
                elements=[
                    Image(x=407, y=203, src='assets/050_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('steps', '<', 999), Cond('steps', '>=', 0))),
                    Image(x=407, y=203, src='assets/051_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('steps', '<', 1999), Cond('steps', '>=', 1000))),
                    Image(x=407, y=203, src='assets/052_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('steps', '<', 2999), Cond('steps', '>=', 2000))),
                    Image(x=407, y=203, src='assets/053_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('steps', '<', 3999), Cond('steps', '>=', 3000))),
                    Image(x=407, y=203, src='assets/054_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('steps', '<', 4999), Cond('steps', '>=', 4000))),
                    Image(x=407, y=203, src='assets/055_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('steps', '<', 5999), Cond('steps', '>=', 5000))),
                    Image(x=407, y=203, src='assets/056_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('steps', '<', 6999), Cond('steps', '>=', 6000))),
                    Image(x=407, y=203, src='assets/057_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('steps', '<', 7999), Cond('steps', '>=', 7000))),
                    Image(x=407, y=203, src='assets/058_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('steps', '<', 8999), Cond('steps', '>=', 8000))),
                    Image(x=407, y=203, src='assets/059_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('steps', '<', 9999), Cond('steps', '>=', 9000))),
                    Image(x=407, y=203, src='assets/060_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('steps', '>=', 10000))),
                    Number(x=432, y=270, source='steps', fmt='05d', param=100000, flags=1, align=4, cf='RGB565+A8', bind=Bind(Cond('steps', '>=', 0)), digits=['assets/061_digit_RGB565+A8.png', 'assets/062_digit_RGB565+A8.png', 'assets/063_digit_RGB565+A8.png', 'assets/064_digit_RGB565+A8.png', 'assets/065_digit_RGB565+A8.png', 'assets/066_digit_RGB565+A8.png', 'assets/067_digit_RGB565+A8.png', 'assets/068_digit_RGB565+A8.png', 'assets/069_digit_RGB565+A8.png', 'assets/070_digit_RGB565+A8.png']),
                    Image(x=458, y=304, src='assets/071_image_RGB565+A8.png', flags=1, align=4, cf='RGB565+A8'),
                    Image(x=449, y=247, src='assets/072_image_RGB565+A8.png', flags=1, align=4, cf='RGB565+A8'),
                ],
            ),
            Group(
                frame=(-26, -5, 495, 495),
                elements=[
                    Image(x=314, y=140, src='assets/073_image_RGB565+A8.png', flags=1, align=4, cf='RGB565+A8'),
                    Image(x=271, y=54, src='assets/074_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('distance', '>=', 100))),
                    Image(x=271, y=54, src='assets/075_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('distance', '<', 99), Cond('distance', '>=', 90))),
                    Image(x=271, y=54, src='assets/076_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('distance', '<', 89), Cond('distance', '>=', 80))),
                    Image(x=271, y=54, src='assets/077_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('distance', '<', 79), Cond('distance', '>=', 70))),
                    Image(x=271, y=54, src='assets/078_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('distance', '<', 69), Cond('distance', '>=', 60))),
                    Image(x=271, y=54, src='assets/079_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('distance', '<', 59), Cond('distance', '>=', 50))),
                    Image(x=271, y=54, src='assets/080_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('distance', '<', 49), Cond('distance', '>=', 40))),
                    Image(x=271, y=54, src='assets/081_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('distance', '<', 39), Cond('distance', '>=', 30))),
                    Image(x=271, y=54, src='assets/082_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('distance', '<', 29), Cond('distance', '>=', 20))),
                    Image(x=271, y=54, src='assets/083_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('distance', '<', 19), Cond('distance', '>=', 10))),
                    Image(x=271, y=54, src='assets/084_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('distance', '<', 9), Cond('distance', '>=', 0))),
                    Number(x=302, y=103, source='distance', fmt='3d', param=100000, flags=1, align=4, cf='RGB565+A8', digits=['assets/085_digit_RGB565+A8.png', 'assets/086_digit_RGB565+A8.png', 'assets/087_digit_RGB565+A8.png', 'assets/088_digit_RGB565+A8.png', 'assets/089_digit_RGB565+A8.png', 'assets/090_digit_RGB565+A8.png', 'assets/091_digit_RGB565+A8.png', 'assets/092_digit_RGB565+A8.png', 'assets/093_digit_RGB565+A8.png', 'assets/094_digit_RGB565+A8.png']),
                    Image(x=343, y=104, src='assets/095_image_RGB565+A8.png', flags=1, align=4, cf='RGB565+A8', bind=Bind(Cond('distance', '!=', 100))),
                ],
            ),
            Group(
                frame=(-28, -42, 499, 499),
                elements=[
                    Image(x=273, y=330, src='assets/096_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('calories', '<', 65), Cond('calories', '>=', 62))),
                    Image(x=273, y=330, src='assets/097_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('calories', '<', 69), Cond('calories', '>=', 66))),
                    Image(x=273, y=330, src='assets/098_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('calories', '<', 73), Cond('calories', '>=', 70))),
                    Image(x=273, y=330, src='assets/099_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('calories', '<', 77), Cond('calories', '>=', 74))),
                    Image(x=274, y=331, src='assets/100_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('calories', '<', 81), Cond('calories', '>=', 78))),
                    Image(x=274, y=330, src='assets/101_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('calories', '<', 85), Cond('calories', '>=', 82))),
                    Image(x=273, y=330, src='assets/102_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('calories', '<', 89), Cond('calories', '>=', 86))),
                    Image(x=273, y=330, src='assets/103_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('calories', '<', 93), Cond('calories', '>=', 90))),
                    Image(x=273, y=330, src='assets/104_image_RGB565+A8.png', flags=1, cf='RGB565+A8', bind=Bind(Cond('calories', '<', 100), Cond('calories', '>=', 94))),
                    Image(x=274, y=330, src='assets/105_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('calories', '<', 150), Cond('calories', '>=', 101))),
                    Image(x=321, y=425, src='assets/106_image_RGB565+A8.png', flags=1, align=4, cf='RGB565+A8'),
                    Image(x=274, y=330, src='assets/107_image_RGB565+A8.png', cf='RGB565+A8', bind=Bind(Cond('calories', '<', 61), Cond('calories', '>=', 0))),
                    Number(x=305, y=380, source='calories', fmt='03d', param=100000, flags=1, align=4, cf='RGB565+A8', digits=['assets/108_digit_RGB565+A8.png', 'assets/109_digit_RGB565+A8.png', 'assets/110_digit_RGB565+A8.png', 'assets/111_digit_RGB565+A8.png', 'assets/112_digit_RGB565+A8.png', 'assets/113_digit_RGB565+A8.png', 'assets/114_digit_RGB565+A8.png', 'assets/115_digit_RGB565+A8.png', 'assets/116_digit_RGB565+A8.png', 'assets/117_digit_RGB565+A8.png']),
                ],
            ),
        ],
    ),
    aod=Screen(
        preview='assets/118_preview_RGB565.png',
        preview_cf='RGB565',
        elements=[
            Group(
                frame=(-26, 6, 466, 466),
                elements=[
                    Image(x=166, y=209, src='assets/119_image_RGB565+A8.png', flags=1, align=4, cf='RGB565+A8'),
                    Number(x=183, y=194, source='day', fmt='02d', flags=1, align=4, cf='RGB565+A8', digits=['assets/120_digit_RGB565+A8.png', 'assets/121_digit_RGB565+A8.png', 'assets/122_digit_RGB565+A8.png', 'assets/123_digit_RGB565+A8.png', 'assets/124_digit_RGB565+A8.png', 'assets/125_digit_RGB565+A8.png', 'assets/126_digit_RGB565+A8.png', 'assets/127_digit_RGB565+A8.png', 'assets/128_digit_RGB565+A8.png', 'assets/129_digit_RGB565+A8.png']),
                    Number(x=52, y=194, source='month', fmt='02d', param=12, flags=1, align=4, cf='RGB565+A8', digits=['assets/130_digit_RGB565+A8.png', 'assets/131_digit_RGB565+A8.png', 'assets/132_digit_RGB565+A8.png', 'assets/133_digit_RGB565+A8.png', 'assets/134_digit_RGB565+A8.png', 'assets/135_digit_RGB565+A8.png', 'assets/136_digit_RGB565+A8.png', 'assets/137_digit_RGB565+A8.png', 'assets/138_digit_RGB565+A8.png', 'assets/139_digit_RGB565+A8.png']),
                ],
            ),
            Group(
                frame=(-2, -5, 466, 466),
                elements=[
                    Number(x=128, y=118, source='battery', fmt='02d', param=100000, flags=1, align=4, cf='RGB565+A8', digits=['assets/140_digit_RGB565+A8.png', 'assets/141_digit_RGB565+A8.png', 'assets/142_digit_RGB565+A8.png', 'assets/143_digit_RGB565+A8.png', 'assets/144_digit_RGB565+A8.png', 'assets/145_digit_RGB565+A8.png', 'assets/146_digit_RGB565+A8.png', 'assets/147_digit_RGB565+A8.png', 'assets/148_digit_RGB565+A8.png', 'assets/149_digit_RGB565+A8.png']),
                    Number(x=123, y=95, source='weekday', fmt='01d', param=100000, flags=1, align=4, cf='RGB565+A8', digits=['assets/150_digit_RGB565+A8.png', 'assets/151_digit_RGB565+A8.png', 'assets/152_digit_RGB565+A8.png', 'assets/153_digit_RGB565+A8.png', 'assets/154_digit_RGB565+A8.png', 'assets/155_digit_RGB565+A8.png', 'assets/156_digit_RGB565+A8.png']),
                ],
            ),
        ],
    ),
)
