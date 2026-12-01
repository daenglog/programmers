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

        String[] NM = br.readLine().split(" ");
        int N = Integer.parseInt(NM[0]);
        int M = Integer.parseInt(NM[1]);

        int[] map = new int[101];

        for(int i = 0 ; i < N ; i++) {
            String[] tmp = br.readLine().split(" ");
            int now = Integer.parseInt(tmp[0]);
            int next = Integer.parseInt(tmp[1]);
            map[now] = next;
        }
        
        for(int i = 0 ; i < M ; i++) {
            String[] tmp = br.readLine().split(" ");
            int now = Integer.parseInt(tmp[0]);
            int next = Integer.parseInt(tmp[1]);
            map[now] = next;
        }
        
        // dist[i]: i번 칸까지 주사위를 굴린 최소 횟수
        int[] dist = new int[101];
        Arrays.fill(dist, -1);

        Deque<Integer> queue = new ArrayDeque<>();
        queue.offerLast(1);
        dist[1] = 0;

        while (!queue.isEmpty()) {
            int now = queue.pollFirst();
            if (now == 100) break;

            for (int dice = 1; dice <= 6; dice++) {
                int next = now + dice;
                if (next > 100) continue;

                // 뱀·사다리 이동에는 추가 주사위 횟수가 들지 않음
                if (map[next] != 0) {
                    next = map[next];
                }

                if (dist[next] != -1) continue;

                dist[next] = dist[now] + 1;
                queue.offerLast(next);
            }
        }

        System.out.println(dist[100]);
    }
}