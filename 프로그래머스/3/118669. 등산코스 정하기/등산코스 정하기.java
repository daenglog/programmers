import java.util.*;
class Solution {
    HashMap<Integer, ArrayList<int[]>> map = new HashMap<>();
    
    public int[] solution(int n, int[][] paths, int[] gates, int[] summits) {
        int[] answer = {50001, 10000001};
        
        for(int[] path : paths) {
            int i = path[0]; int j = path[1]; int w = path[2];
            
            ArrayList<int[]> iList = map.getOrDefault(i, new ArrayList<>());
            ArrayList<int[]> jList = map.getOrDefault(j, new ArrayList<>());
            
            iList.add(new int[]{j, w});
            jList.add(new int[]{i, w});
            
            map.put(i, iList);
            map.put(j, jList);
        }
        
        int[] res = dijkstra(n, gates, summits);
        
        for (int i : summits) {
            if (res[i] < answer[1]) {
                answer[0] = i;
                answer[1] = res[i];
            } else if (res[i] == answer[1]) {
                answer[0] = Math.min(answer[0], i);
            }
        }
        
        return answer;
    }
    
    int[] dijkstra(int n, int[] gates, int[] summits) {
        boolean[] checkSummits = new boolean[n+1];
        
        for (int summit : summits) {
            checkSummits[summit] = true;
        }
        
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            return Integer.compare(a[1], b[1]);
        });
        
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        
        dist[0] = 0;
        for (int gate : gates) {
            dist[gate] = 0;
            pq.offer(new int[]{gate, 0});
        }
        
        while (!pq.isEmpty()) {
            int[] now = pq.poll();
            int node = now[0]; int cost = now[1];
            
            if (dist[node] < cost) continue;
            if (checkSummits[node]) continue;
            
            for (int[] next : map.get(node)) {
                int newNode = next[0];
                int newCost = next[1];
                
                if (dist[newNode] > Math.max(newCost, cost)) {
                    dist[newNode] = Math.max(newCost, cost);
                    pq.offer(new int[]{newNode, dist[newNode]});
                }
            }
        }
        
        return dist;
    }
}