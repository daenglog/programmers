import java.util.*;
class Solution {
    HashMap<Integer, ArrayList<int[]>> map = new HashMap<>();
    
    public int solution(int n, int s, int a, int b, int[][] fares) {
        int answer = Integer.MAX_VALUE;
        
        for (int[] fare : fares) {
            int aa = fare[0];
            int bb = fare[1];
            int cost = fare[2];
            
            ArrayList<int[]> aList = map.getOrDefault(aa, new ArrayList<>());
            ArrayList<int[]> bList = map.getOrDefault(bb, new ArrayList<>());
            
            aList.add(new int[]{bb, cost});
            bList.add(new int[]{aa, cost});
            
            map.put(aa, aList);
            map.put(bb, bList);
        }
        
        int[] sStart = dijkstra(s, n);
        int[] aStart = dijkstra(a, n);
        int[] bStart = dijkstra(b, n);
        
        int idx = 1;
        for (int i = 2; i <= n ; i++) {
            if (i == s) continue;
            if (sStart[idx] > sStart[i])
                idx = i;
        }
        
        for (int i = 1 ; i <= n ; i++) {
            answer = Math.min(answer, sStart[i] + aStart[i] + bStart[i]);
        }
        
        return Math.min(answer, aStart[s] + bStart[s]);
    }
    
    int[] dijkstra(int start, int n) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            return Integer.compare(a[1], b[1]);
        });
        
        int[] dist = new int[n+1];
        
        Arrays.fill(dist, Integer.MAX_VALUE);
        
        dist[start] = 0;
        
        pq.offer(new int[]{start, 0});
        
        while (!pq.isEmpty()) {
            int[] now = pq.poll();
            int node = now[0];
            int cost = now[1];
            
            if (dist[node] < cost) continue;
            
            for (int[] next : map.get(node)) {
                int nextNode = next[0];
                int nextCost = next[1];
                
                if (dist[nextNode] > cost + nextCost) {
                    dist[nextNode] = cost + nextCost;
                    pq.offer(new int[]{nextNode, dist[nextNode]});
                }
            }
        }
        
        return dist;
    }
}