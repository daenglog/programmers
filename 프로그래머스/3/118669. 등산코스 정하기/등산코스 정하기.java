import java.util.*;
class Solution {
    HashMap<Integer, ArrayList<int[]>> map = new HashMap<>();
    public int[] solution(int n, int[][] paths, int[] gates, int[] summits) {
        int[] answer = {n+1, 10000001};
        
        for (int[] path : paths) {
            int i = path[0]; int j = path[1]; int w = path[2];
            
            ArrayList<int[]> iList = map.getOrDefault(i, new ArrayList<>());
            ArrayList<int[]> jList = map.getOrDefault(j, new ArrayList<>());
            
            iList.add(new int[]{j, w});
            jList.add(new int[]{i, w});
            
            map.put(i, iList);
            map.put(j, jList);
        }
        
        HashSet<Integer> set = new HashSet<>();
        for (int summit : summits)
            set.add(summit);
        
        int[] res = dijkstra(gates, n, set);
        
        for (int summit : summits) {
            if (answer[1] > res[summit]) {
                answer[0] = summit;
                answer[1] = res[summit];
            } else if (answer[1] == res[summit]) {
                answer[0] = Math.min(answer[0], summit);
            }
        }
        
        return answer;
    }
    
    int[] dijkstra(int[] gates, int n, HashSet<Integer> set) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            return Integer.compare(a[1], b[1]);
        });
        
        int[] dist = new int[n+1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[0] = 0;
        
        for (int gate : gates) {
            pq.offer(new int[]{gate, 0});
            dist[gate] = 0;
        }
        
        while (!pq.isEmpty()) {
            int[] now = pq.poll();
            int node = now[0];
            int cost = now[1];
            
            if (dist[node] < cost) continue;
            
            if (set.contains(node)) continue;
            
            for (int[] next : map.get(node)) {
                int nextNode = next[0];
                int nextCost = next[1];
                
                if (dist[nextNode] > Math.max(cost, nextCost)) {
                    dist[nextNode] = Math.max(cost, nextCost);
                    pq.offer(new int[]{nextNode, dist[nextNode]});
                }
            }
        }
        
        return dist;
    }
}