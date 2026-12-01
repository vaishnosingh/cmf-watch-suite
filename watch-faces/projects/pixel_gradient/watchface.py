"""High-level watchface definition for Pixel Gradient (Navy Blue -> Sky Blue)."""

from cmf_watch_utils.wf_dsl import (
    AssetRef, Bind, Cond, Group, Hand, Image, Number, RawNode, Screen, Watchface,
)

watchface = Watchface(
    name='Pixel Gradient',
    header_flags=0x00000001,
    main=Screen(
        preview='assets/000_preview_RGB565.png',
        preview_cf='RGB565',
        elements=[
            Group(
                frame=(-123, -110, 712, 652),
                elements=[
                    Number(x=175, y=153, source=2, fmt='2d', param=100000, cf='RGB565+A8', digits=[f'assets/{1 + i:03d}_digit_RGB565+A8.png' for i in range(10)]),
                    Number(x=302, y=153, source=3, fmt='2d', param=100000, cf='RGB565+A8', digits=[f'assets/{1 + i:03d}_digit_RGB565+A8.png' for i in range(10)]),
                    Number(x=175, y=310, source=12, fmt='2d', param=100000, cf='RGB565+A8', digits=[f'assets/{11 + i:03d}_digit_RGB565+A8.png' for i in range(10)]),
                    Number(x=309, y=312, source=13, fmt='2d', param=100000, cf='RGB565+A8', digits=[f'assets/{21 + i:03d}_digit_RGB565+A8.png' for i in range(10)]),
                ],
            ),
            # Bottom-right seconds inside navy-to-sky gradient circle
            Image(x=316, y=316, src='assets/031_sec_circle_RGB565+A8.png', cf='RGB565+A8'),
            Number(
                x=333, y=340, source=17, fmt='02d', param=100000, flags=1, align=4, cf='RGB565+A8',
                digits=[f'assets/{32 + i:03d}_sec_digit_RGB565+A8.png' for i in range(10)],
            ),
            # Centre-left sharp date and 3-letter day right below it
            Number(
                x=22, y=196, source=23, fmt='02d', param=100000, flags=1, align=4, cf='RGB565+A8',
                digits=[f'assets/{42 + i:03d}_date_digit_RGB565+A8.png' for i in range(10)],
            ),
            Number(
                x=3, y=232, source=24, fmt='01d', param=100000, flags=1, align=4, cf='RGB565+A8',
                digits=[
                    f'assets/{52 + i:03d}_day_{d}_RGB565+A8.png'
                    for i, d in enumerate(['SUN', 'MON', 'TUE', 'WED', 'THU', 'FRI', 'SAT'])
                ],
            ),
        ],
    ),
    aod=Screen(
        preview='assets/059_aod_preview_RGB565.png',
        preview_cf='RGB565',
        elements=[
            Group(
                frame=(-123, -110, 712, 652),
                elements=[
                    Number(x=175, y=153, source=2, fmt='2d', param=100000, cf='RGB565+A8', digits=[f'assets/{60 + i:03d}_aod_digit_RGB565+A8.png' for i in range(10)]),
                    Number(x=302, y=153, source=3, fmt='2d', param=100000, cf='RGB565+A8', digits=[f'assets/{60 + i:03d}_aod_digit_RGB565+A8.png' for i in range(10)]),
                    Number(x=175, y=310, source=12, fmt='2d', param=100000, cf='RGB565+A8', digits=[f'assets/{60 + i:03d}_aod_digit_RGB565+A8.png' for i in range(10)]),
                    Number(x=309, y=312, source=13, fmt='2d', param=100000, cf='RGB565+A8', digits=[f'assets/{60 + i:03d}_aod_digit_RGB565+A8.png' for i in range(10)]),
                ],
            ),
        ],
    ),
)
