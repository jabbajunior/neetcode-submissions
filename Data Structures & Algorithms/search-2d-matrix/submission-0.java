class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        // log (m * n) time

        // Each row is in non-decreasing order (means they can have duplicates)
        // first int of every row > last int of previous row so ascending

        // True if target is in matrix, false otehrwise

        // Weird variation, but we know 1 rule first int of every row > last in of previous row
        // So could look at the first in in middle row and if less then look at first in in first or last instead


        int rows = matrix.length;
        int cols = matrix[0].length;

        int top = 0;
        int bottom = rows - 1;

        // Binary search for the correct row
        while (top <= bottom) {
            int row = top + (bottom - top) / 2;

            if (target < matrix[row][0]) {
                bottom = row - 1;
            } else if (target > matrix[row][cols - 1]) {
                top = row + 1;
            } else {
                // Binary search within the candidate row
                int left = 0;
                int right = cols - 1;

                while (left <= right) {
                    int mid = left + (right - left) / 2;

                    if (matrix[row][mid] == target) {
                        return true;
                    } else if (matrix[row][mid] < target) {
                        left = mid + 1;
                    } else {
                        right = mid - 1;
                    }
                }

                return false;
            }
        }

        return false;
    }

    }
