import java.util.*;
import java.lang.*;
import java.io.*;

// The main method must be in a class named "Main".
class Main {
    public static void main(String[] args) throws IOException {
        Solution sol = new Solution();
        sol.solution();
    }
}
class Solution {
    void solution() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int c = 1;
        while (true) {
            int N = Integer.parseInt(br.readLine());
            if (N == 0) break;

            int[][] map = new int[N][N];
            for (int i = 0 ; i < N ; i++) {
                String[] tmp = br.readLine().split(" ");
                for (int j = 0 ; j < N ; j++) {
                    map[i][j] = Integer.parseInt(tmp[j]);
                }
            }
            check(map, c++, N);
        }
    }

    void check(int[][] map, int cs, int N) {
        int result = 0;

        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, -1, 1};

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            return Integer.compare(a[2], b[2]);
        });
        
        pq.offer(new int[]{0, 0, map[0][0]});

        int[][] dist = new int[N][N];
        for (int i = 0 ; i < N ; i++)
            Arrays.fill(dist[i], Integer.MAX_VALUE);

        while (!pq.isEmpty()) {
            int[] now = pq.poll();
            int r = now[0]; int c = now[1]; int cost = now[2];

            if (dist[r][c] < cost) continue;
            
            for (int i = 0 ; i < 4; i++) {
                int x = now[0] + dr[i];
                int y = now[1] + dc[i];

                if (x>=0 && x<N && y>=0 && y<N && dist[x][y] > cost + map[x][y]) {
                    dist[x][y] = cost + map[x][y];
                    pq.offer(new int[]{x, y, dist[x][y]});
                }
            }
        }
        
        System.out.println("Problem "+cs+": " + dist[N-1][N-1]);
    }
}