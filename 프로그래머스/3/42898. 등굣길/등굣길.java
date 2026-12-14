import java.util.*;
class Solution {
    public int solution(int m, int n, int[][] puddles) {
        
        int[][] dp = new int[m][n];
        boolean[][] check = new boolean[m][n];
        
        for (int i = 0 ; i < m ; i++) {
            Arrays.fill(check[i], true);
        }
        
        for(int[] puddle : puddles) {
            check[puddle[0]-1][puddle[1]-1] = false;
        }
        
        dp[0][0] = 1;
        for(int j = 1 ; j < n ; j++) {
            if(!check[0][j]) continue;
            dp[0][j] = dp[0][j-1];
        }
        
        for(int i = 1 ; i < m ; i++) {
            if(!check[i][0]) continue;
            dp[i][0] = dp[i-1][0];
        }
        
        for (int i = 1 ; i < m ; i++) {
            for (int j = 1 ; j < n ; j++) {
                if (!check[i][j]) continue;
                dp[i][j] = (dp[i-1][j] + dp[i][j-1]) % 1_000_000_007;
            }
        }
        
        return dp[m-1][n-1];
    }
}