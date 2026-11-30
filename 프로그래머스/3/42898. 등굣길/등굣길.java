import java.util.*;
class Solution {
    public int solution(int m, int n, int[][] puddles) {
        int[][] dp = new int[n][m];
        boolean[][] blocked = new boolean[n][m];

        for (int[] puddle : puddles) {
            blocked[puddle[1] - 1][puddle[0] - 1] = true;
        }
        
        dp[0][0] = 1;
        for(int r = 0 ; r < n ; r++) {
            for(int c = 0 ; c < m ; c++) {
                if (blocked[r][c]) continue;
                if (r == 0 && c == 0) continue;

                if (r > 0) dp[r][c] += dp[r-1][c];
                if (c > 0) dp[r][c] += dp[r][c-1];

                dp[r][c] %= 1_000_000_007;
            }
        }
            
        
        return dp[n-1][m-1];
    }
}