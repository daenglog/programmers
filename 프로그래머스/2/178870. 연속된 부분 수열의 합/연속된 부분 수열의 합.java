class Solution {
    public int[] solution(int[] sequence, int k) {
        int[] answer = {-1, 1000000};
        
        int left = 0; 
        int sum = 0;
    
        for (int right = 0 ; right < sequence.length && left < sequence.length ; right++) {
            sum += sequence[right];
            
            while (sum > k && left < right) {
                sum -= sequence[left];
                left++;
            }
            
            if (sum == k) {
                if (answer[1] - answer[0] > right - left) {
                    answer[0] = left;
                    answer[1] = right;
                }
            }
        }
        
        return answer;
    }
}