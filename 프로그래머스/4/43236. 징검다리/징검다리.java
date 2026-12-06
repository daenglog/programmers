import java.util.*;

class Solution {
    public int solution(int distance, int[] rocks, int n) {
        Arrays.sort(rocks);
        
        int answer = 0;
        int left = 0; int right = distance;
        
        while (left <= right) {
            int mid = (left+right)/2;
            
            if (check(distance, rocks, n, mid)) {
                answer = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        
        return answer;
    }
    
    boolean check(int distance, int[] rocks, int n, int mid) {
        int removed = 0;
        
        int prev = 0;
        for (int i = 0 ; i < rocks.length ; i++) {
            if (rocks[i] - prev < mid) {
                removed++;
            } else {
                prev = rocks[i];
            }
        }
        
        if (distance - prev < mid) {
            removed++;
        }
        
        if (removed <= n)
            return true;
        else
            return false;
    }
}