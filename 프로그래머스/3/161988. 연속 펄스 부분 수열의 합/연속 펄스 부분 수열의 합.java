class Solution {
    public long solution(int[] sequence) {
        long answer = 0;
        
        int L = sequence.length;
        
        long plusFirstSum = 0L;
        long minusFirstSum = 0L;
        
        for (int i = 0 ; i < L ; i++) {
            long now = (long) sequence[i] * (i % 2 == 0 ? 1 : -1);
            
            if (plusFirstSum < 0) {
                plusFirstSum = now;
            } else {
                plusFirstSum += now;
            }
            
            answer = Math.max(answer, plusFirstSum);
            
            now = now * -1L;
            
            if (minusFirstSum < 0) {
                minusFirstSum = now;
            } else {
                minusFirstSum += now;
            }
            
            answer = Math.max(answer, minusFirstSum);
        }
        
        return answer;
    }
}