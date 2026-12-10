import java.util.*;
class Solution {
    public int solution(int[] queue1, int[] queue2) {
        Deque<Integer> dq1 = new ArrayDeque<>();
        Deque<Integer> dq2 = new ArrayDeque<>();
        
        long sum1 = 0; long sum2 = 0;
        
        for (int q1 : queue1) {
            dq1.offerLast(q1);
            sum1 += q1;
        }
        
        for (int q2 : queue2) {
            dq2.offerLast(q2);
            sum2 += q2;
        }
        
        int answer = 0;
        while (!dq1.isEmpty() && !dq2.isEmpty() && answer < queue1.length * 3) {  
            if (sum1 < sum2) {
                int tmp = dq2.pollFirst();
                dq1.offerLast(tmp);
                sum2 -= tmp;
                sum1 += tmp;
                answer++;
            } else if (sum1 > sum2) {
                int tmp = dq1.pollFirst();
                dq2.offerLast(tmp);
                sum1 -= tmp;
                sum2 += tmp;
                answer++;
            } else {
                break;
            }
        }
            
        return sum1 != sum2 ? -1 : answer;
    }
}