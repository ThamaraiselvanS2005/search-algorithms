"""Compile the examples and check their console output using only standard tools."""
from pathlib import Path
from subprocess import run
from tempfile import TemporaryDirectory

# Main class, standard input, expected output
CASES = [('BinarySearch', '', 'Found at index 0'),
 ('FindFirstandLast', '', '[2, 5]'),
 ('Lc852MountainSearch', '', '4'),
 ('StaircaseSearch', '', '[1, 0]\n[0, 2]\n[-1, -1]'),
 ('LinearSearch',
  '718',
  'Enter the element you want to search :\nElement found at the index :3'),
 ('SearchInRange',
  '56',
  'Enter the element you want to search :\nElement found at the index :1'),
 ('SearchInRange',
  '78',
  'Enter the element you want to search :\nElement not found in this array')]

with TemporaryDirectory() as out:
    sources = sorted(str(p) for p in Path(__file__).parent.rglob("*.java"))
    run(["javac", "-d", out, *sources], check=True, timeout=60)
    run(["java", "-ea", "-cp", out, "BoundaryChecks"], check=True, timeout=8)
    for main, data, expected in CASES:
        result = run(["java", "-cp", out, main], input=data, text=True,
                     capture_output=True, timeout=8, check=True)
        lines = [line.rstrip() for line in result.stdout.splitlines()]
        actual = "\n".join(lines)
        if actual != expected:
            raise AssertionError(f"{main} input {data!r}: expected {expected!r}, got {actual!r}")
    print(f"Compiled {len(sources)} files. Passed {len(CASES)} console checks.")
