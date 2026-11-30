import java.util.*;
class Solution {
    public int solution(int[] A, int[] B) {
        int answer = 0;
        
        Arrays.sort(A);
        Arrays.sort(B);
        
        int a = 0;
        for(int b = 0 ; b < A.length ; b++) {
            if (A[a] < B[b]) {
                answer++;
                a++;
            }
        }
        return answer;
    }
}