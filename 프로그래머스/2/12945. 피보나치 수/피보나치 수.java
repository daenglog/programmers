class Solution {
    public int solution(int n) {
        if (n == 1 || n == 2) return 1;
    
        int[] answer = new int[n+1];
        answer[1] = 1;
        
        for(int i = 2; i <= n ; i++) {
            answer[i] = (answer[i-1] + answer[i-2]) % 1234567;
        }
        
        return answer[n];
    }
}