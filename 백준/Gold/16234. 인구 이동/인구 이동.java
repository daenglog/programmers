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

        String[] tmp = br.readLine().split(" ");
        int N = Integer.parseInt(tmp[0]);
        int L = Integer.parseInt(tmp[1]);
        int R = Integer.parseInt(tmp[2]);

        int[][] A = new int[N][N];

        for (int i = 0 ; i < N ; i++) {
            String[] t = br.readLine().split(" ");

            for (int j = 0 ; j < N ; j++) {
                A[i][j] = Integer.parseInt(t[j]);
            }
        }

        int result = 0;
        while (true) {
            boolean[][] visited = new boolean[N][N];

            boolean flag = false;
            for (int i = 0 ; i < N ; i++) {
                for (int j = 0 ; j < N ; j++) {
                    if (visited[i][j]) continue;
                    if (check(A, N, L, R, visited, i, j))
                        flag = true;
                }
            }

            if (!flag) break;
            result++;
        }

        System.out.println(result);
    }

    boolean check(int[][] A, int N, int L, int R, boolean[][] visited, int i, int j) {
        Deque<int[]> deque = new ArrayDeque<>();
        Deque<int[]> queue = new ArrayDeque<>();
        
        visited[i][j] = true;
        deque.offerLast(new int[]{i, j, A[i][j]});
        queue.offerLast(new int[]{i, j});

        int resSum = A[i][j];

        int[] dr = {0, 0, -1, 1};
        int[] dc = {-1, 1, 0, 0};
        
        while (!deque.isEmpty()) {
            int[] now = deque.pollFirst();
            int r = now[0]; int c= now[1]; int sum = now[2];


            for (int idx = 0 ; idx < 4 ; idx++) {
                int x = r + dr[idx];
                int y = c + dc[idx];

                if (x >= 0 && x < N && y >= 0 && y < N && 
                    Math.abs(A[r][c] - A[x][y]) >= L && 
                    Math.abs(A[r][c] - A[x][y]) <= R &&
                    !visited[x][y]
                   ) {
                    deque.offerLast(new int[]{x, y, sum+A[x][y]});
                    queue.offerLast(new int[]{x, y});
                    resSum += A[x][y];
                    visited[x][y] = true;  
                }
            }
        }

        boolean flag = queue.size() > 1 ? true : false;
        if (!flag) return false;

        resSum = resSum / queue.size();
        while (!queue.isEmpty()) {
            int[] now = queue.pollFirst();
            A[now[0]][now[1]] = resSum;
        }

        return flag;
    }
}