import day_01

test_input = """57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76"""


def test_part_one():
    assert day_01.part_one(test_input) == 186276

def test_part_tow():
    assert day_01.part_two(test_input) == 193050