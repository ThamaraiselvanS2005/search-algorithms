import java.util.Arrays;

// Each row and column must be sorted in ascending order.
public class StaircaseSearch {
    static int[] find(int[][] matrix, int target) {
        int row = 0;
        int col = matrix.length == 0 ? -1 : matrix[0].length - 1;
        while (row < matrix.length && col >= 0) {
            int current = matrix[row][col];
            if (current == target) return new int[]{row, col};
            // Eliminate the largest remaining column or the smallest row.
            if (current > target) col--;
            else row++;
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[][] grid = {{1, 4, 7}, {2, 5, 8}};
        for (int key : new int[]{2, 7, 6}) {
            System.out.println(Arrays.toString(find(grid, key)));
        }
    }
}
