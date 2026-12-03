def part_one(input: str):
    return __process(input)

def part_two(input: str):
    return __process(input, reverse=False)

def __process(input: str, reverse: bool = True):
    numbers = list(map(lambda l: int(l) , input.splitlines()))
    counts = list(map(lambda n: (n, numbers.count(n)) ,set(numbers)))
    counts.sort(key=lambda k: k[1], reverse=reverse)
    return counts[0][0] * counts[1][0] * counts[2][0]


if __name__ == "__main__":
    f = open("day_01.txt", "r")
    contents = f.read()

    result = part_one(contents)
    print("Day One Part One:", result)

    result2 = part_two(contents)
    print("Day One Part Two:", result2)