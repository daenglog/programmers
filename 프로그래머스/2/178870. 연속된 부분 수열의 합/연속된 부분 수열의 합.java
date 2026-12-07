class Solution {
    public int[] solution(int[] sequence, int k) {
        int[] answer = {-1, 1000000};
        
        int first = 0; int second = 0;
        
        int tmp = 0; int len = answer[1] - answer[0];
        while (first < sequence.length && second < sequence.length) {
            if (first == second) {
                tmp = sequence[first];
            } else {
                tmp += sequence[second];
            }
            
            if (tmp < k) {
                second++;
            } else if (tmp > k) { 
                tmp -= sequence[first];
                tmp -= sequence[second];
                first++;
            } else {
                if (answer[1] - answer[0] > second - first) {
                    answer[0] = first;
                    answer[1] = second;
                }
                tmp -= sequence[first];
                tmp -= sequence[second];
                first++;
            }
        }
        
        return answer;
    }
}