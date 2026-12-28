import java.util.*;
class Solution {
    public int[] solution(int n, int s) {
        int[] answer = new int[n];
        
        while (n > 0 && s > 0) {
            if (s/n < 1)
                return new int[]{-1};
            
            answer[n-1] = s / n;
            s = s - (s/n);
            n--;
        }
        
        Arrays.sort(answer);
       
        return answer;
    }
}