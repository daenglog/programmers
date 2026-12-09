import java.util.*;

class Solution {
    public String solution(int[] numbers) {
        StringBuilder sb = new StringBuilder();
        
        PriorityQueue<String> pq = new PriorityQueue<>((a, b) -> {
            int aFirst = Integer.parseInt(a+b);
            int bFirst = Integer.parseInt(b+a);
            if (aFirst > bFirst)
                return -1;
            else if (aFirst < bFirst)
                return 1;
            else
                return 0;
        });
        
        for (int num : numbers) {
            pq.offer(num+"");
        }
        
        while (!pq.isEmpty()) {
            sb.append(pq.poll());
        }
        
        String answer = sb.toString();
        
        boolean flag = false;
        for(char a : answer.toCharArray()) {
            if (a != '0') {
                flag = true;
            }
        }
        
        return flag ? answer : "0";
    }
}