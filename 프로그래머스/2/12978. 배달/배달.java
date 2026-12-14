import java.util.*;
class Solution {
    public int solution(int N, int[][] road, int K) {
        int answer = 0;

        HashMap<Integer, ArrayList<int[]>> maps = new HashMap<>();
        
        for(int[] r : road) {
            int a = r[0]; int b = r[1]; int c = r[2];
            
            ArrayList<int[]> aList = maps.getOrDefault(a, new ArrayList<>());
            ArrayList<int[]> bList = maps.getOrDefault(b, new ArrayList<>());
            
            aList.add(new int[]{b, c});
            bList.add(new int[]{a, c});
            
            maps.put(a, aList);
            maps.put(b, bList);
        }
        
        int[] dist = new int[N+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[1] = 0;
        
        Deque<int[]> queue = new ArrayDeque<>();
        queue.offerLast(new int[]{1, 0});
        
        while(!queue.isEmpty()) {
            int[] now = queue.pollFirst();
            
            for(int[] tmp : maps.get(now[0])) {
                if(dist[tmp[0]] > now[1] + tmp[1]) {
                    dist[tmp[0]] = now[1] + tmp[1];
                    queue.offerLast(new int[]{tmp[0], dist[tmp[0]]});
                }
            }
        }
        
        for (int i = 1 ; i <= N ; i++) {
            if(dist[i] <= K) answer++;
        }

        return answer;
    }
}