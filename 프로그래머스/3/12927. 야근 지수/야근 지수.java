import java.util.*;
class Solution {
    public long solution(int n, int[] works) {
        long answer = 0;
        
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> {
            return Integer.compare(b, a);
        });
        
        for (int work : works) {
            pq.offer(work);
        }
        
        while(n > 0) {
            int work = pq.poll();
            work--;
            n--;
            pq.offer(work);
        }
        
        while(!pq.isEmpty()) {
            int work = pq.poll();
            if(work <= 0) continue;
            answer+= work*work;
        }
        
        return answer;
    }
}