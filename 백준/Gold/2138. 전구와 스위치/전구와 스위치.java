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

        int N = Integer.parseInt(br.readLine());
        String[] now = br.readLine().split("");
        String[] wanted = br.readLine().split("");

        boolean[] asis = new boolean[N];
        boolean[] tobe = new boolean[N];

        for (int i = 0 ; i < N ; i++) {
            asis[i] = now[i].equals("1");
            tobe[i] = wanted[i].equals("1");
        }

        boolean[] tmp = asis.clone();
        int cnt = 0;
        for (int i = 1 ; i < N ; i++) {
            if(tmp[i-1] != tobe[i-1]) {
                cnt++;
                tmp[i] = !tmp[i];
                tmp[i-1] = !tmp[i-1];
                if (i < N-1) {
                    tmp[i+1] = !tmp[i+1];
                }
            }
        }
        
        boolean[] tmp2 = asis.clone();
        tmp2[0] = !tmp2[0];
        tmp2[1] = !tmp2[1];
        int cnt2 = 1;
        for (int i = 1 ; i < N ; i++) {
            if(tmp2[i-1] != tobe[i-1]) {
                cnt2++;
                tmp2[i] = !tmp2[i];
                tmp2[i-1] = !tmp2[i-1];
                if (i < N-1) {
                    tmp2[i+1] = !tmp2[i+1];
                }
            }
        }

        int result = Integer.MAX_VALUE;
        if (tmp[N-1] == tobe[N-1])
            result = Math.min(result, cnt);

        if (tmp2[N-1] == tobe[N-1])
            result = Math.min(result, cnt2);

        System.out.println(result == Integer.MAX_VALUE ? -1 : result);
    }
}