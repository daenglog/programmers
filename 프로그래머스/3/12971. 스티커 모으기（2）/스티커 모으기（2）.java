import java.util.*;
class Solution {
    public int solution(int sticker[]) {
        int L = sticker.length;
        
        if (L == 1) return sticker[0];
        
        int answer = 0;

        int[] dp = new int[L];
        dp[0] = sticker[0];
        dp[1] = sticker[0];
        
        for (int i=2 ; i < L-1 ; i++) {
            dp[i] = Math.max(dp[i-2] + sticker[i], dp[i-1]);
        }
        answer = dp[L-2];
        
        Arrays.fill(dp, 0);
        dp[1] = sticker[1];
        for (int i=2 ; i < L ; i++) {
            dp[i] = Math.max(dp[i-2] + sticker[i], dp[i-1]);
        } 

        return Math.max(answer, dp[L-1]);
    }
}