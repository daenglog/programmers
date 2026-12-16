import java.util.*;

class Solution {
    public long solution(int[] sequence) {
        int L = sequence.length;
        
        long[] plusStart = new long[L];
        long[] minusStart = new long[L];
        
        for (int i = 0 ; i < L ; i++) {
            plusStart[i] = sequence[i] * (i % 2 == 0? 1 : -1);
            minusStart[i] = sequence[i] * (i % 2 == 0 ? -1 : 1);
        }
        
        long[] plusSum = new long[L];
        long[] minusSum = new long[L];
        
        plusSum[0] = plusStart[0];
        minusSum[0] = minusStart[0];
        
        for (int i = 1 ; i < L ; i++) {
            plusSum[i] = plusSum[i-1] + plusStart[i];
            minusSum[i] = minusSum[i-1] + minusStart[i];
        }
        
        return Math.max(maxVal(plusSum, L), maxVal(minusSum, L));
    }
    
    long maxVal(long[] arr, int L) {
        long result = Long.MIN_VALUE;
        long tmpMin = 0;
        
        for (int i = 0 ; i < L ; i++) {
            result = Math.max(result, arr[i] - tmpMin);
            tmpMin = Math.min(tmpMin, arr[i]);
        }
        
        return result;
    }
}