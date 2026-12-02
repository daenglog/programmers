import java.util.*;
class Solution {
    public int solution(String[][] book_time) {
        int answer = 0;
        
        Arrays.sort(book_time, (a, b) -> {
           return a[0].compareTo(b[0]); 
        });
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            return Integer.compare(a[1], b[1]);
        });
        
        for(String[] book : book_time) {
            String[] strStart = book[0].split(":");
            String[] strEnd = book[1].split(":");
            
            int startTm = Integer.parseInt(strStart[0])*60+Integer.parseInt(strStart[1]);
            int endTm = Integer.parseInt(strEnd[0])*60+Integer.parseInt(strEnd[1]);
            
            if (!pq.isEmpty()){
                int[] check = pq.poll();

                if (check[1] > startTm) {
                    pq.offer(check);

                }
            }
            
            pq.offer(new int[]{startTm, endTm+10});
        }
        
        return pq.size();
    }
}