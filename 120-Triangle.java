import java.util.List;

class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        int n = triangle.size();
        int[] dp = new int[n];

        List<Integer> lastRow = triangle.get(n - 1);
        for (int c = 0; c < n; c++) {
            dp[c] = lastRow.get(c);
        }

        for (int r = n - 2; r >= 0; r--) {
            List<Integer> row = triangle.get(r);
            for (int c = 0; c <= r; c++) {
                dp[c] = row.get(c) + Math.min(dp[c], dp[c + 1]);
            }
        }

        return dp[0];
    }
}