class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int top = 0, bot = matrix.length;

        while (top < bot) {
            int mid = top + (bot - top) / 2;
            int[] row = matrix[mid];

            if (row[0] > target) {
                bot = mid;
            } else if (row[row.length - 1] < target) {
                top = mid + 1;
            } else {
                return searchRow(row, target);
            }
        }
        return false;
    }

    private boolean searchRow(int[] row, int target) {
        int l = 0, r = row.length;

        while (l < r) {
            int mid = l + (r - l) / 2;
            if (row[mid] == target) return true;
            if (row[mid] > target) r = mid;
            else l = mid + 1;
        }
        return false;
    }
}
