import java.util.*;
class Solution {
    
    HashMap<Integer, ArrayList<int[]>> map = new HashMap<>();
    
    public int solution(int n, int s, int a, int b, int[][] fares) {
        int answer = Integer.MAX_VALUE;
        
        for (int[] fare : fares) {
            int to = fare[0]; int from = fare[1]; int cost = fare[2];
            ArrayList<int[]> toList = map.getOrDefault(to, new ArrayList<>());
            ArrayList<int[]> fromList = map.getOrDefault(from, new ArrayList<>());
            toList.add(new int[]{from, cost});
            fromList.add(new int[]{to, cost});
            map.put(to, toList);
            map.put(from, fromList);
        }
        
        
        
        int[] distS = bfs(s, n);
        int[] distA = bfs(a, n);
        int[] distB = bfs(b, n);
        
        for (int i = 1 ; i <= n ; i++) {
            if (distS[i] == Integer.MAX_VALUE) continue;
            
            answer = Math.min(answer, distS[i]+distA[i]+distB[i]);
        }
        
        return answer;
    }
    
    int[] bfs(int start, int n) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((ob1, ob2) -> {
            return Integer.compare(ob1[1], ob2[1]);
        });
        
        pq.offer(new int[]{start, 0});
        
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        
        dist[start] = 0;
        
        while (!pq.isEmpty()) {
            int[] now = pq.poll();
            
            if (dist[now[0]] < now[1]) continue;
            
            for(int[] next : map.get(now[0])) {
                if (dist[next[0]] > now[1] + next[1]) {
                    dist[next[0]] = now[1] + next[1];
                    pq.offer(new int[]{next[0], dist[next[0]]});
                }
            }
        }
        return dist;
    }
}