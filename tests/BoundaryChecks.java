import java.util.Arrays;

public class BoundaryChecks {
    public static void main(String[] args) {
        int[] repeated = {1, 4, 4, 4, 8};
        assert Arrays.equals(FindFirstandLast.searchRange(repeated, 4), new int[]{1, 3});
        assert Arrays.equals(FindFirstandLast.searchRange(repeated, 6), new int[]{-1, -1});
        assert OrderAgnosticBinarySearch.search(new int[]{8, 5, 3, 1}, 1) == 3;
        assert OrderAgnosticBinarySearch.search(new int[]{}, 1) == -1;
        assert SearchInRange.linear(repeated, 4, 3, 3) == 3;
        assert SearchInRange.linear(repeated, 4, 4, 4) == -1;
        assert Arrays.equals(StaircaseSearch.find(new int[0][0], 1), new int[]{-1, -1});
        System.out.println("Boundary checks passed.");
    }
}
