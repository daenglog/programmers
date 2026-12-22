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
        int C = Integer.parseInt(tmp[1]);

        int[] X = new int[N];
        for (int i = 0 ; i < N ; i++) {
            X[i] = Integer.parseInt(br.readLine());
        }

        Arrays.sort(X);
        
        int left = 1;
        int right = X[N - 1] - X[0];

        int answer = 0;
        while (left <= right) {
            int mid = (left + right) / 2;

            if (check(X, C, mid)) {
                answer = Math.max(answer, mid);
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        System.out.println(answer);
    }

    boolean check(int[] X, int C, int mid) {
        int tmp = X[0];
        int count = 1;
        
        for (int i = 1 ; i < X.length ; i++) {
            if (X[i] < tmp + mid) continue;

            count++;
            tmp = X[i];
        }

        return count >= C;
    }
}