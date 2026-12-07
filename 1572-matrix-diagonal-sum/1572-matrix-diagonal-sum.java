class Solution {
    public int diagonalSum(int[][] mat) {
        int Sum = 0;
        int n = mat.length;
        for (int i = 0; i < n; i++) {
            Sum += mat[i][i];
            if (i != n - i - 1) {
                Sum += mat[i][n - i - 1];
            }
        }
        return Sum;
    }
}