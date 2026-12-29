import java.io.*;
import java.util.*;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        int[] dist = new int[100001];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[N] = 0;

        // {위치, 도착 시간}: 시간이 작은 순서
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[1], b[1])
        );
        pq.offer(new int[]{N, 0});

        while (!pq.isEmpty()) {
            int[] now = pq.poll();
            int position = now[0];
            int time = now[1];

            if (time > dist[position]) continue;
            if (position == K) break;

            int[] nextPositions = {
                position - 1,
                position + 1,
                position * 2
            };
            int[] moveTimes = {1, 1, 0};

            for (int i = 0; i < 3; i++) {
                int next = nextPositions[i];
                if (next < 0 || next > 100000) continue;

                int nextTime = time + moveTimes[i];

                if (nextTime < dist[next]) {
                    dist[next] = nextTime;
                    pq.offer(new int[]{next, nextTime});
                }
            }
        }

        System.out.println(dist[K]);
    }
}