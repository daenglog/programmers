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

        boolean[][] check = make();

        int[][] cnt = make2(check);

        String[] tmp = br.readLine().split(" ");
        int N = Integer.parseInt(tmp[0]);
        int K = Integer.parseInt(tmp[1]);
        int P = Integer.parseInt(tmp[2]);
        int X = Integer.parseInt(tmp[3]);

        int[] XX = new int[K];
        for (int i = 0 ; i < K ; i++) {
            XX[K-1-i] = X % 10;
            X = X/10;
        }

        int result = 0;
        for (int i = 1 ; i <= N ; i++) {
            int[] t = new int[K];
            int n = i;
            for (int j = 0 ; j < K ; j++) {
                t[K-1-j] = n % 10;
                n = n/10;
            }

            int res = 0;
            for (int j = 0 ; j < K ; j++) {
                res += cnt[t[j]][XX[j]];
            }
            
            if (res <= P && res > 0) 
                result++;
        }

        System.out.println(result);
    }

    boolean[][] make() {
        boolean[][] check = new boolean[10][7];

        check[0] = new boolean[]{true, true, true, true, true, true, false};
        check[1] = new boolean[]{false, false, true, true, false, false, false};
        check[2] = new boolean[]{false, true, true, false, true, true, true};
        check[3] = new boolean[]{false, true, true, true, true, false, true};
        check[4] = new boolean[]{true, false, true, true, false, false, true};
        check[5] = new boolean[]{true, true, false, true, true, false, true};
        check[6] = new boolean[]{true, true, false, true, true, true, true};
        check[7] = new boolean[]{false, true, true, true, false, false, false};
        check[8] = new boolean[]{true, true, true, true, true, true, true};
        check[9] = new boolean[]{true, true, true, true, true, false, true};

        return check;
    }

    int[][] make2(boolean[][] check) {
        int[][] cnt = new int[10][10];

        for (int i = 0 ; i < 10 ; i++) {
            for (int j = 0 ; j < 10 ; j++) {
                cnt[i][j] = (check[i][0] == check[j][0] ? 0 : 1) + 
                    (check[i][1] == check[j][1] ? 0 : 1) + 
                    (check[i][2] == check[j][2] ? 0 : 1) + 
                    (check[i][3] == check[j][3] ? 0 : 1) + 
                    (check[i][4] == check[j][4] ? 0 : 1) + 
                    (check[i][5] == check[j][5] ? 0 : 1) + 
                    (check[i][6] == check[j][6] ? 0 : 1);
            }
        }

        return cnt;
    }
    
}