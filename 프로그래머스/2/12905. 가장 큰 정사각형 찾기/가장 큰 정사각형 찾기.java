class Solution {
    public int solution(int [][]board) {
        int answer = 0;
        
        int N = board.length; int M = board[0].length;
        
        int[][] dp = new int[N][M];
        
        for (int i = 0 ; i < N ; i++) {
            dp[i][0] = board[i][0];
        }
        
        for (int j = 0 ; j < M ; j++) {
            dp[0][j] = board[0][j];
        }
        
        for (int i = 1 ; i < N ; i++) {
            for (int j = 1 ; j < M ; j++) {
                if (board[i][j] == 0) continue;
                int tmp = Math.min(dp[i-1][j], dp[i][j-1]);
                tmp = Math.min(tmp, dp[i-1][j-1]);
                
                dp[i][j] = tmp+1;
            }
        }
        
        for (int i = 0 ; i < N ; i++) {
            for (int j = 0 ; j < M ; j++) {
                answer = Math.max(answer, dp[i][j]);
            }
        }


        return answer * answer;
    }
}