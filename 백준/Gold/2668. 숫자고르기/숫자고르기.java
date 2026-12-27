import java.io.*;
import java.util.*;

class Main {
    static int[] arr;
    static boolean[] visited;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );

        int N = Integer.parseInt(br.readLine());
        arr = new int[N + 1];

        for (int i = 1; i <= N; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        List<Integer> answer = new ArrayList<>();

        for (int start = 1; start <= N; start++) {
            // 출발점마다 방문 기록을 새로 사용
            visited = new boolean[N + 1];

            if (dfs(start, start)) {
                answer.add(start);
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append(answer.size()).append('\n');

        for (int num : answer) {
            sb.append(num).append('\n');
        }

        System.out.print(sb);
    }

    static boolean dfs(int now, int start) {
        visited[now] = true;

        int next = arr[now];

        // 연결을 따라가다가 출발점으로 돌아옴
        if (next == start) {
            return true;
        }

        // 출발점이 아닌, 이미 방문한 숫자로 돌아옴
        if (visited[next]) {
            return false;
        }

        return dfs(next, start);
    }
}