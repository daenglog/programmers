class Solution {
    public int solution(int m, int n, int[][] puddles) {
        int[][] dp = new int[n][m];
        boolean[][] check = new boolean[n][m];
        
        for (int[] puddle : puddles) {
            check[puddle[1]-1][puddle[0]-1] = true;
        }
        
        dp[0][0] = 1;
        
        for (int i = 1 ; i < n ; i++) {
            if (check[i][0]) continue;
            dp[i][0] = dp[i-1][0] % 1000000007;
        }
        
        for (int j = 1 ; j < m ; j++) {
            if (check[0][j]) continue;
            dp[0][j] = dp[0][j-1] % 1000000007;
        }
        
        for(int i = 1 ; i < n ; i++) {
            for(int j = 1; j < m ; j++) {
                if(check[i][j]) continue;
                
                dp[i][j] = (dp[i-1][j] + dp[i][j-1]) % 1000000007;
            }
        }
        
        return dp[n-1][m-1];
    }
}