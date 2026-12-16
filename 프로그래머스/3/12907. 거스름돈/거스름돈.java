import java.util.*;
class Solution {
    public int solution(int n, int[] money) {
        Arrays.sort(money);
        
        int[] dp = new int[n+1];
        dp[0] = 1;
        
        for (int m : money) {
            for (int i = m ; i <= n ; i++) {
                if (m == 1) {
                    dp[i]++;
                } else {
                    dp[i] = (dp[i] + dp[i-m]) % 1000000007;
                }
            }
        }
        
        return dp[n];
    }
}