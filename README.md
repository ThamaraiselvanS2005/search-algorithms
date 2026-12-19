# Search algorithms in Java

College exercises exploring how the arrangement of data affects a search. Indexes start at zero.

## Choose a search

Run any example from the repository root with JDK 21, for instance `java LinearSearch.java`. Enter `718` to find index 3.

| Data | Example | Behavior |
| --- | --- | --- |
| Unsorted values | [LinearSearch](LinearSearch.java) | Visit one element at a time. |
| Part of an array | [SearchInRange](SearchInRange.java) | Search indexes 1 through 5 inclusive. Try 56 and then 78. |
| Sorted values | [BinarySearch](BinarySearch.java) | Halve the search interval on each step. |
| Either sort direction | [OrderAgnosticBinarySearch](OrderAgnosticBinarySearch.java) | Read the direction from the endpoints. |
| Sorted values with repeats | [FindFirstandLast](FindFirstandLast.java) | Locate both ends of a run. The demo prints `[2, 5]`. |
| Mountain array | [Peak search](Lc852MountainSearch.java) | Locate the peak at index 4. |
| Sorted rows and columns | [StaircaseSearch](StaircaseSearch.java) | Move left or down from the top right, taking at most rows + columns steps. |

The new staircase example replaces a blank exercise. It reports a row and column, or `[-1, -1]` for a miss. The duplicate copies in the old Programs folder were consolidated. Earlier revisions remain in Git history.

## Automated checks

Run `python3 check.py` with Python 3.9+ and JDK 21 on your PATH. The script compiles all Java sources in a temporary directory and compares selected console runs with expected results. GitHub Actions runs the same checks on pushes and pull requests.

The later revisions, documentation and checks were prepared with AI assistance.
