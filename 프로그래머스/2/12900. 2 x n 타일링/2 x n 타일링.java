class Solution {
    public int solution(int n) {
        if (n == 1) return 1;
        if (n == 2) return 2;
        
        int[] answer = new int[n+1];
        answer[1] = 1;
        answer[2] = 2;
        
        /*
        1 -> 1
        2 -> 2
        3 -> 3
        4 -> 5
        5 -> 7
        */
        
        for (int i = 3 ; i <= n ; i++) {
            answer[i] = (answer[i-2] + answer[i-1]) % 1000000007;
        }
        
        return answer[n];
    }
}