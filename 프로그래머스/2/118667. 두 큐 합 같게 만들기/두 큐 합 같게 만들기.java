import java.util.*;
class Solution {
    public int solution(int[] queue1, int[] queue2) {
        int answer = 0;
        
        Deque<Integer> q1 = new ArrayDeque<>();
        Deque<Integer> q2 = new ArrayDeque<>();
        
        long sum1 = 0; long sum2 = 0;
        for (int i = 0 ; i < queue1.length ; i++) {
            q1.offerLast(queue1[i]);
            q2.offerLast(queue2[i]);
            
            sum1 += queue1[i];
            sum2 += queue2[i];
        }
        
        int limit = queue1.length * 3;

        while (sum1 != sum2 && answer < limit) {
            if (sum1 > sum2) {
                int t = q1.pollFirst();
                q2.offerLast(t);
                sum1 -= t;
                sum2 += t;
            } else if (sum1 < sum2) {
                int t = q2.pollFirst();
                q1.offerLast(t);
                sum1 += t;
                sum2 -= t;
            } else {
                break;
            }
            answer++;
        }

        return sum1 == sum2 ? answer : -1;
    }
}